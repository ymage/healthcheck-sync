package com.mikweb.healthchecksync.core

import org.json.JSONObject

data class ApiResponse(val status: Int, val body: JSONObject?, val raw: String) {
    // a 2xx without a JSON body (proxy or maintenance page) is not an acceptance
    val ok get() = status in 200..299 && body != null && body.optBoolean("ok", true)
    val received get() = body?.optInt("received", 0) ?: 0
}
