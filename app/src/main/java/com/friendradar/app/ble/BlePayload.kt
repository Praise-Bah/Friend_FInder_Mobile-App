package com.friendradar.app.ble

import java.nio.charset.Charset

object BlePayload {

    private const val SEPARATOR = '|'

    fun encode(userId: String, displayName: String): ByteArray {
        val shortId = userId.take(8)
        val maxNameLen = BleConstants.MAX_PAYLOAD_BYTES - shortId.length - 1
        val name = displayName.take(maxNameLen.coerceAtLeast(1))
        return "$shortId$SEPARATOR$name".toByteArray(Charset.forName("UTF-8"))
    }

    fun decode(data: ByteArray): Pair<String, String>? {
        return try {
            val str = String(data, Charset.forName("UTF-8"))
            val separatorIndex = str.indexOf(SEPARATOR)
            if (separatorIndex <= 0) return null
            val userId = str.substring(0, separatorIndex)
            val displayName = str.substring(separatorIndex + 1)
            if (userId.isBlank() || displayName.isBlank()) return null
            userId to displayName
        } catch (_: Exception) {
            null
        }
    }
}
