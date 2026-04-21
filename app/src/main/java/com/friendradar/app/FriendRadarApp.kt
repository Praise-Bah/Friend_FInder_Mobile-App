package com.friendradar.app

import android.app.Application
import androidx.room.Room
import com.friendradar.app.ble.BleAdvertiser
import com.friendradar.app.ble.BleScanner
import com.friendradar.app.data.UserRepository
import com.friendradar.app.data.local.AppDatabase
import com.friendradar.app.nearby.NearbyDiscoveryEngine
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

class FriendRadarApp : Application() {

    lateinit var database: AppDatabase
        private set

    lateinit var userRepository: UserRepository
        private set

    lateinit var nearbyDiscoveryEngine: NearbyDiscoveryEngine
        private set

    lateinit var bleAdvertiser: BleAdvertiser
        private set

    lateinit var bleScanner: BleScanner
        private set

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    override fun onCreate() {
        super.onCreate()

        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        ).build()

        userRepository = UserRepository(
            userProfileDao = database.userProfileDao()
        )

        nearbyDiscoveryEngine = NearbyDiscoveryEngine(scope = appScope)

        bleAdvertiser = BleAdvertiser(applicationContext)
        bleScanner = BleScanner(applicationContext, nearbyDiscoveryEngine)
    }
}
