package com.ancla.safespace.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EmergencyHotlinesTest {
    @Test
    fun configuredCountriesHaveNumbersOfficialSourcesAndReviewDates() {
        assertEquals(setOf("ES", "MX", "CO"), EmergencyHotlines.countries.map { it.code }.toSet())
        EmergencyHotlines.countries.forEach { hotline ->
            assertTrue("${hotline.code} needs a support number", hotline.number.isNotBlank())
            assertTrue("${hotline.code} needs an emergency number", hotline.emergencyNumber.isNotBlank())
            assertTrue("${hotline.code} needs an official support source", hotline.sourceUrl.startsWith("https://"))
            assertTrue("${hotline.code} needs an emergency source", hotline.emergencySourceUrl.startsWith("https://"))
            assertTrue("${hotline.code} needs territorial scope", hotline.supportScope.isNotBlank())
            assertTrue("${hotline.code} needs a review date", hotline.reviewedOn.isNotBlank())
        }
    }

    @Test
    fun unconfiguredCountryNeverProvidesAnAssumedPhoneNumber() {
        assertEquals("UNSET", EmergencyHotlines.unconfigured.code)
        assertTrue(EmergencyHotlines.unconfigured.number.isBlank())
        assertTrue(EmergencyHotlines.unconfigured.emergencyNumber.isBlank())
        assertFalse(EmergencyHotlines.countries.any { it.code == EmergencyHotlines.unconfigured.code })
    }

    @Test
    fun colombianEmergencyNumberNotesRegionalAvailability() {
        val colombia = EmergencyHotlines.countries.single { it.code == "CO" }
        assertTrue(colombia.emergencyScope.contains("habilitado", ignoreCase = true))
    }
}
