package com.mikweb.healthchecksync.core

import java.io.Reader

/** Reads at most [limit] characters, so that a server cannot fill the memory with its answer. */
fun Reader.readAtMost(limit: Int): String {
    val buffer = CharArray(limit)
    var size = 0
    while (size < limit) {
        val n = read(buffer, size, limit - size)
        if (n < 0) break
        size += n
    }
    return String(buffer, 0, size)
}
