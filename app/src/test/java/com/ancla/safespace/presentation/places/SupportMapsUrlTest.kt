package com.ancla.safespace.presentation.places

import java.net.URLDecoder
import java.nio.charset.StandardCharsets
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SupportMapsUrlTest {
    @Test
    fun usesDocumentedMapsSearchRouteAndIncludesLocalityAndRadius() {
        val url = buildSupportMapsSearchUrl("  Madrid  ", 7)

        assertTrue(url.startsWith("https://www.google.com/maps/search/?api=1&query="))
        val encodedQuery = url.substringAfter("&query=")
        val query = URLDecoder.decode(encodedQuery, StandardCharsets.UTF_8.name())
        assertTrue(query.contains("Madrid"))
        assertTrue(query.contains("radio de 7 km"))
    }

    @Test
    fun clampsRadiusAndSupportsNearbySearchWithoutManualLocality() {
        val belowMinimum = buildSupportMapsSearchUrl("", 0)
        val aboveMaximum = buildSupportMapsSearchUrl("", 100)
        val decodedBelow = URLDecoder.decode(belowMinimum.substringAfter("&query="), StandardCharsets.UTF_8.name())
        val decodedAbove = URLDecoder.decode(aboveMaximum.substringAfter("&query="), StandardCharsets.UTF_8.name())

        assertTrue(decodedBelow.contains("cerca de mí"))
        assertTrue(decodedBelow.contains("radio de 1 km"))
        assertTrue(decodedAbove.contains("radio de 20 km"))
    }
}
