package com.mikweb.healthchecksync

import com.mikweb.healthchecksync.core.maskToken
import org.junit.Assert.assertEquals
import org.junit.Test

class MaskTokenTest {
    @Test fun hidesTheTokenInALinkWithoutChangingItsLength() {
        val link = "healthcheck://pair?server=https%3A%2F%2Fa.example&token=hc_abcd1234&v=1"
        val masked = maskToken(link)
        assertEquals("healthcheck://pair?server=https%3A%2F%2Fa.example&token=hc_••••••••&v=1", masked)
        assertEquals(link.length, masked.length)
    }

    @Test fun leavesAServerAddressAlone() {
        assertEquals("https://cloud.example.org", maskToken("https://cloud.example.org"))
    }
}
