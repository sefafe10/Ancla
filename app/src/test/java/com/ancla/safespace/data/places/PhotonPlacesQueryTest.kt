package com.ancla.safespace.data.places

import java.net.URLDecoder
import java.nio.charset.StandardCharsets
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PhotonPlacesQueryTest {
    @Test
    fun nearbyUrlsSplitCategoriesToAvoidPhotonsPerRequestResultCap() {
        val urls = buildPhotonReverseUrls("40.4168", "-3.7038", 7_000)
        assertEquals(3, urls.size)
        val parameters = urls.map { it.substringAfter('?').split('&') }
        val decodedTags = parameters.flatten().filter { it.startsWith("osm_tag=") }.map {
            URLDecoder.decode(it.substringAfter('='), StandardCharsets.UTF_8.name())
        }

        assertTrue(urls.all { it.startsWith("https://photon.komoot.io/reverse?") })
        assertTrue(parameters.all { it.contains("lat=40.4168") })
        assertTrue(parameters.all { it.contains("lon=-3.7038") })
        assertTrue(parameters.all { it.contains("radius=7.0") })
        assertTrue(parameters.all { it.contains("limit=50") })
        assertEquals(6, decodedTags.size)
        assertTrue(decodedTags.containsAll(listOf("healthcare", "amenity:clinic", "amenity:hospital", "amenity:doctors", "amenity:community_centre", "social_facility")))
    }

    @Test
    fun nearbyUrlRejectsRadiusOutsideTheVisibleSliderRange() {
        assertFalse(runCatching { buildPhotonReverseUrls("40.4", "-3.7", 0) }.isSuccess)
        assertFalse(runCatching { buildPhotonReverseUrls("40.4", "-3.7", 21_000) }.isSuccess)
    }
}
