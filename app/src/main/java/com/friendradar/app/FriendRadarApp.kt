package com.friendradar.app

import android.app.Application
import androidx.room.Room
import com.friendradar.app.data.UserRepository
import com.friendradar.app.data.local.AppDatabase

class FriendRadarApp : Application() {

    lateinit var database: AppDatabase
        private set

    lateinit var userRepository: UserRepository
        private set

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
    }
}
