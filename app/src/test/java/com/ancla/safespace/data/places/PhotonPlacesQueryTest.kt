package com.ancla.safespace.data.places

import java.net.URLDecoder
import java.nio.charset.StandardCharsets
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PhotonPlacesQueryTest {
    @Test
    fun nearbyUrlIncludesCoordinatesRadiusAndSupportCategories() {
        val url = buildPhotonReverseUrl("40.4168", "-3.7038", 7_000)
        val parameters = url.substringAfter('?').split('&')
        val decodedTags = parameters.filter { it.startsWith("osm_tag=") }.map {
            URLDecoder.decode(it.substringAfter('='), StandardCharsets.UTF_8.name())
        }

        assertTrue(url.startsWith("https://photon.komoot.io/reverse?"))
        assertTrue(parameters.contains("lat=40.4168"))
        assertTrue(parameters.contains("lon=-3.7038"))
        assertTrue(parameters.contains("radius=7.0"))
        assertEquals(6, decodedTags.size)
        assertTrue(decodedTags.containsAll(listOf("healthcare", "amenity:clinic", "amenity:hospital", "amenity:doctors", "amenity:community_centre", "social_facility")))
    }

    @Test
    fun nearbyUrlRejectsRadiusOutsideTheVisibleSliderRange() {
        assertFalse(runCatching { buildPhotonReverseUrl("40.4", "-3.7", 0) }.isSuccess)
        assertFalse(runCatching { buildPhotonReverseUrl("40.4", "-3.7", 21_000) }.isSuccess)
    }
}
