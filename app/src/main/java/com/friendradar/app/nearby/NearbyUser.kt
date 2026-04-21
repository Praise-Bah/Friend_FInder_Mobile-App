package com.friendradar.app.nearby

data class NearbyUser(
    val userId: String,
    val displayName: String,
    val rssi: Int,
    val lastSeenTimeMillis: Long
)
