package com.friendradar.app.nearby

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.friendradar.app.ble.BleAdvertiser
import com.friendradar.app.ble.BleScanner
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn

class NearbyViewModel(
    private val engine: NearbyDiscoveryEngine,
    private val bleAdvertiser: BleAdvertiser,
    private val bleScanner: BleScanner
) : ViewModel() {

    val nearbyUsers: StateFlow<List<NearbyUser>> =
        engine.nearbyUsers.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    private val _isScanning = MutableStateFlow(false)
    val isScanning: StateFlow<Boolean> = _isScanning.asStateFlow()

    fun startDiscovery(userId: String, displayName: String) {
        bleAdvertiser.start(userId, displayName)
        bleScanner.start()
        _isScanning.value = true
    }

    fun stopDiscovery() {
        bleScanner.stop()
        bleAdvertiser.stop()
        _isScanning.value = false
    }

    private val demoNames = listOf(
        "Alex", "Jordan", "Taylor", "Morgan", "Casey",
        "Riley", "Avery", "Quinn", "Charlie", "Sam",
        "Jamie", "Drew", "Skyler", "Reese", "Kai"
    )

    fun simulateDemoUser() {
        val randomId = "demo-${System.currentTimeMillis()}"
        val randomRssi = (-80..-40).random()
        val name = demoNames.random()
        engine.onDeviceSeen(
            userId = randomId,
            displayName = name,
            rssi = randomRssi
        )
    }

    override fun onCleared() {
        super.onCleared()
        stopDiscovery()
    }
}

class NearbyViewModelFactory(
    private val engine: NearbyDiscoveryEngine,
    private val bleAdvertiser: BleAdvertiser,
    private val bleScanner: BleScanner
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NearbyViewModel::class.java)) {
            return NearbyViewModel(engine, bleAdvertiser, bleScanner) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: " + modelClass.name)
    }
}
