package com.friendradar.app.data

import com.friendradar.app.data.local.UserProfileDao
import com.friendradar.app.data.local.UserProfileEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserRepository(
    private val userProfileDao: UserProfileDao
) {

    val currentUser: Flow<UserProfile?> =
        userProfileDao.observeUserProfile().map { entity ->
            entity?.toDomain()
        }

    suspend fun saveUser(profile: UserProfile) {
        userProfileDao.upsert(profile.toEntity())
    }

    suspend fun clearUser() {
        userProfileDao.clear()
    }
}

private fun UserProfileEntity.toDomain(): UserProfile =
    UserProfile(
        id = id,
        displayName = displayName,
        email = email
    )

private fun UserProfile.toEntity(): UserProfileEntity =
    UserProfileEntity(
        id = id,
        displayName = displayName,
        email = email
    )
