package com.friendradar.app.nearby

enum class ProximityLevel {
    VERY_CLOSE,
    NEARBY,
    FAR
}

fun rssiToProximity(rssi: Int): ProximityLevel = when {
    rssi >= -50 -> ProximityLevel.VERY_CLOSE
    rssi >= -70 -> ProximityLevel.NEARBY
    else -> ProximityLevel.FAR
}
