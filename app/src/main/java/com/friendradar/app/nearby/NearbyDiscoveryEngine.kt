package com.friendradar.app.nearby

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class NearbyDiscoveryEngine(
    private val scope: CoroutineScope,
    private val expiryMillis: Long = 15_000L
) {

    private val _nearbyUsers = MutableStateFlow<List<NearbyUser>>(emptyList())
    val nearbyUsers: StateFlow<List<NearbyUser>> = _nearbyUsers.asStateFlow()

    private val expiryJob: Job

    init {
        expiryJob = scope.launch(Dispatchers.Default) {
            while (isActive) {
                delay(expiryMillis / 3)
                pruneExpired()
            }
        }
    }

    fun onDeviceSeen(userId: String, displayName: String, rssi: Int) {
        val now = System.currentTimeMillis()
        val current = _nearbyUsers.value.associateBy { it.userId }.toMutableMap()
        current[userId] = NearbyUser(
            userId = userId,
            displayName = displayName,
            rssi = rssi,
            lastSeenTimeMillis = now
        )
        _nearbyUsers.value = current.values
            .sortedByDescending { it.rssi }
    }

    private fun pruneExpired() {
        val cutoff = System.currentTimeMillis() - expiryMillis
        val filtered = _nearbyUsers.value.filter { it.lastSeenTimeMillis >= cutoff }
        if (filtered.size != _nearbyUsers.value.size) {
            _nearbyUsers.value = filtered
        }
    }

    fun stop() {
        expiryJob.cancel()
    }
}
