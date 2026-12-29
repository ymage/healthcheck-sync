package com.mikweb.healthchecksync

import com.mikweb.healthchecksync.core.readAtMost
import org.junit.Assert.assertEquals
import org.junit.Test

class ReadAtMostTest {
    @Test fun stopsAtTheLimit() {
        assertEquals(10, "x".repeat(50_000).reader().readAtMost(10).length)
    }

    @Test fun keepsAShortBodyWhole() {
        assertEquals("{\"ok\":true}", "{\"ok\":true}".reader().readAtMost(65_536))
    }
}
