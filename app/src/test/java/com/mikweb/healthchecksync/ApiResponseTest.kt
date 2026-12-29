package com.mikweb.healthchecksync

import com.mikweb.healthchecksync.core.ApiResponse
import org.json.JSONObject
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ApiResponseTest {
    @Test fun onlyAJsonAnswerCountsAsSuccess() {
        assertTrue(ApiResponse(200, JSONObject("""{"ok":true}"""), "").ok)
        assertFalse(ApiResponse(200, null, "<html>maintenance</html>").ok)
        assertFalse(ApiResponse(200, JSONObject("""{"ok":false}"""), "").ok)
        assertFalse(ApiResponse(500, JSONObject("""{"ok":true}"""), "").ok)
    }
}
