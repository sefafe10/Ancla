package com.ancla.safespace.data.places

import android.net.Uri
import kotlinx.coroutines.delay
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap

data class GeoPoint(val latitude: Double, val longitude: Double, val label: String)

data class SupportPlace(
    val id: String,
    val name: String,
    val category: String,
    val address: String,
    val phone: String,
    val email: String,
    val website: String,
    val openingHours: String,
    val latitude: Double,
    val longitude: Double,
    val distanceMeters: Float,
)

/** Directorio a petición del usuario. No mantiene seguimiento ni consulta de fondo. */
object SupportPlacesRepository {
    private const val USER_AGENT = "AnclaAndroid/0.3.0 (https://github.com/sefafe10/Ancla)"
    private const val PHOTON_URL = "https://photon.komoot.io/api/"
    private const val CACHE_TTL_MILLIS = 6 * 60 * 60 * 1_000L
    private val photonMutex = Mutex()
    private var lastPhotonAt = 0L
    private val geocodeCache = ConcurrentHashMap<String, CachedValue<GeoPoint>>()
    private val placesCache = ConcurrentHashMap<String, CachedValue<List<SupportPlace>>>()

    suspend fun geocode(address: String): GeoPoint = withContext(Dispatchers.IO) {
        val normalized = address.trim().take(160)
        require(normalized.isNotBlank()) { "Escribe una localidad o dirección." }
        val key = normalized.lowercase(Locale.ROOT)
        geocodeCache[key]?.takeIf { it.isFresh() }?.let { return@withContext it.value }
        val geocodeUrl = Uri.parse(PHOTON_URL).buildUpon()
            .appendQueryParameter("q", normalized)
            .appendQueryParameter("limit", "1")
            .build().toString()
        val response = photonMutex.withLock {
            val remainingWait = 1_000L - (System.currentTimeMillis() - lastPhotonAt)
            if (remainingWait > 0) delay(remainingWait)
            request(geocodeUrl).also { lastPhotonAt = System.currentTimeMillis() }
        }
        val feature = JSONObject(response).optJSONArray("features")?.optJSONObject(0)
            ?: error("No se encontró esa ubicación. Prueba con una ciudad o código postal.")
        val coordinates = feature.optJSONObject("geometry")?.optJSONArray("coordinates")
            ?: error("No se pudo determinar el centro de esa ubicación.")
        if (coordinates.length() < 2) error("No se pudo determinar el centro de esa ubicación.")
        val properties = feature.optJSONObject("properties") ?: JSONObject()
        val point = GeoPoint(
            latitude = coordinates.optDouble(1, Double.NaN),
            longitude = coordinates.optDouble(0, Double.NaN),
            label = properties.optString("city").ifBlank {
                properties.optString("name").ifBlank { normalized }
            },
        )
        if (!point.latitude.isFinite() || !point.longitude.isFinite()) error("No se pudo determinar el centro de esa ubicación.")
        cache(geocodeCache, key, point)
        point
    }

    suspend fun findNearby(point: GeoPoint, radiusMeters: Int): List<SupportPlace> = withContext(Dispatchers.IO) {
        require(radiusMeters in 1_000..20_000) { "El radio debe estar entre 1 y 20 km." }
        val lat = String.format(Locale.US, "%.4f", point.latitude)
        val lon = String.format(Locale.US, "%.4f", point.longitude)
        val key = "$lat,$lon:${radiusMeters / 1_000}"
        placesCache[key]?.takeIf { it.isFresh() }?.let { return@withContext it.value }

        // Photon caps reverse searches at 50 results. A single query mixing
        // every support category can therefore fill up with nearby places and
        // hide relevant results farther away even when the requested radius is
        // much larger. Query broad categories separately, then merge and dedupe.
        val features = org.json.JSONArray()
        buildPhotonReverseUrls(lat, lon, radiusMeters).forEach { url ->
            val response = photonMutex.withLock {
                val remainingWait = 1_000L - (System.currentTimeMillis() - lastPhotonAt)
                if (remainingWait > 0) delay(remainingWait)
                request(url).also { lastPhotonAt = System.currentTimeMillis() }
            }
            JSONObject(response).optJSONArray("features")?.let { results ->
                for (index in 0 until results.length()) results.optJSONObject(index)?.let(features::put)
            }
        }
        val places = parsePhoton(features, point, radiusMeters)
        cache(placesCache, key, places)
        places
    }

    private data class CachedValue<T>(val value: T, val createdAt: Long = System.currentTimeMillis()) {
        fun isFresh() = System.currentTimeMillis() - createdAt < CACHE_TTL_MILLIS
    }

    private fun <T> cache(target: ConcurrentHashMap<String, CachedValue<T>>, key: String, value: T) {
        if (target.size >= 48) target.clear()
        target[key] = CachedValue(value)
    }

    private fun parsePhoton(features: org.json.JSONArray?, point: GeoPoint, radiusMeters: Int): List<SupportPlace> {
        if (features == null) return emptyList()
        return buildList {
            for (index in 0 until features.length()) {
                val feature = features.optJSONObject(index) ?: continue
                val properties = feature.optJSONObject("properties") ?: JSONObject()
                val coordinates = feature.optJSONObject("geometry")?.optJSONArray("coordinates") ?: continue
                if (coordinates.length() < 2) continue
                val tags = JSONObject()
                val key = properties.optString("osm_key")
                if (key.isNotBlank()) tags.put(key, properties.optString("osm_value"))
                properties.optJSONObject("extra")?.let { extra ->
                    extra.keys().forEach { extraKey -> tags.put(extraKey, extra.optString(extraKey)) }
                }
                listOf("healthcare:speciality", "social_facility:for", "phone", "contact:phone", "email", "website", "opening_hours").forEach { tag ->
                    if (properties.has(tag)) tags.put(tag, properties.optString(tag))
                }
                val latitude = coordinates.optDouble(1, Double.NaN)
                val longitude = coordinates.optDouble(0, Double.NaN)
                val osmType = properties.optString("osm_type")
                val osmId = properties.optString("osm_id")
                val id = if (osmType.isNotBlank() && osmId.isNotBlank()) "$osmType-$osmId" else "photon-$latitude-$longitude"
                val name = properties.optString("name")
                val address = listOf(
                    properties.optString("street"), properties.optString("housenumber"),
                    properties.optString("district"), properties.optString("city"), properties.optString("postcode"),
                )
                placeFrom(tags, latitude, longitude, point, id, name, address)
                    ?.takeIf { it.distanceMeters <= radiusMeters }
                    ?.let(::add)
            }
        }.distinctBy { it.id }.sortedBy { it.distanceMeters }
    }

    private fun placeFrom(
        tags: JSONObject,
        latitude: Double,
        longitude: Double,
        point: GeoPoint,
        id: String,
        name: String = "",
        addressParts: List<String> = listOf(
            tags.optString("addr:street"), tags.optString("addr:housenumber"), tags.optString("addr:suburb"),
            tags.optString("addr:city"), tags.optString("addr:postcode"),
        ),
    ): SupportPlace? {
        val category = classify(tags) ?: return null
        if (!latitude.isFinite() || !longitude.isFinite()) return null
        val distance = FloatArray(1)
        android.location.Location.distanceBetween(point.latitude, point.longitude, latitude, longitude, distance)
        return SupportPlace(
            id = id,
            name = name.ifBlank { tags.optString("name").ifBlank { category } },
            category = category,
            address = addressParts.filter(String::isNotBlank).joinToString(", "),
            phone = tags.optString("phone").ifBlank { tags.optString("contact:phone") },
            email = tags.optString("email").ifBlank { tags.optString("contact:email") },
            website = tags.optString("website").ifBlank { tags.optString("contact:website") },
            openingHours = tags.optString("opening_hours"),
            latitude = latitude,
            longitude = longitude,
            distanceMeters = distance[0],
        )
    }

    private fun classify(tags: JSONObject): String? {
        val healthcare = tags.optString("healthcare").lowercase(Locale.ROOT)
        val speciality = tags.optString("healthcare:speciality").lowercase(Locale.ROOT)
        val facility = tags.optString("social_facility").lowercase(Locale.ROOT)
        val amenity = tags.optString("amenity").lowercase(Locale.ROOT)
        return when {
            healthcare in setOf("psychotherapist", "psychiatrist", "psychologist", "counselling", "counseling", "mental_health") ||
                speciality.contains("psychiatry") || speciality.contains("psychology") || speciality.contains("mental_health") -> "Profesional de salud mental"
            healthcare in setOf("clinic", "doctor", "centre", "center") || amenity in setOf("clinic", "doctors") -> "Centro de salud"
            facility in setOf("outreach", "shelter", "group_home", "food_bank") ||
                amenity in setOf("social_facility", "community_centre") ||
                Regex("mental_health|homeless|social", RegexOption.IGNORE_CASE).containsMatchIn(tags.optString("social_facility:for")) -> "Apoyo comunitario"
            amenity == "hospital" || healthcare == "hospital" -> "Hospital / urgencias"
            else -> null
        }
    }

    private fun request(url: String): String {
        val connection = URL(url).openConnection() as HttpURLConnection
        connection.connectTimeout = 8_000
        connection.readTimeout = 18_000
        connection.setRequestProperty("User-Agent", USER_AGENT)
        connection.setRequestProperty("Accept", "application/json")
        connection.setRequestProperty("Accept-Language", "es,en;q=0.8")
        return try {
            val status = connection.responseCode
            val stream = if (status in 200..299) connection.inputStream else connection.errorStream
            val payload = stream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }.orEmpty()
            if (status !in 200..299) error("El directorio de lugares no está disponible ahora (HTTP $status).")
            if (!connection.contentType.orEmpty().contains("json", ignoreCase = true)) error("El directorio no devolvió datos JSON válidos.")
            payload
        } finally {
            connection.disconnect()
        }
    }
}

private const val PHOTON_REVERSE_URL = "https://photon.komoot.io/reverse"

internal fun buildPhotonReverseUrls(latitude: String, longitude: String, radiusMeters: Int): List<String> {
    require(radiusMeters in 1_000..20_000)
    val categories = listOf(
        listOf("healthcare"),
        listOf("amenity:clinic", "amenity:hospital", "amenity:doctors"),
        listOf("amenity:community_centre", "social_facility"),
    )
    return categories.map { categoryTags ->
        val parameters = buildList {
            add("lat=${URLEncoder.encode(latitude, Charsets.UTF_8.name())}")
            add("lon=${URLEncoder.encode(longitude, Charsets.UTF_8.name())}")
            add("radius=${String.format(Locale.US, "%.1f", radiusMeters / 1_000f)}")
            add("limit=50")
            categoryTags.forEach { add("osm_tag=${URLEncoder.encode(it, Charsets.UTF_8.name())}") }
        }
        "$PHOTON_REVERSE_URL?${parameters.joinToString("&")}"
    }
}
