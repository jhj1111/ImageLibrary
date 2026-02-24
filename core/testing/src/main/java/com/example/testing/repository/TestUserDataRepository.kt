package com.example.testing.repository

import com.example.domain.repository.UserDataRepository
import com.example.model.UserData
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import javax.inject.Inject

class TestUserDataRepository @Inject constructor() : UserDataRepository {

    private val _userData = MutableSharedFlow<UserData>(replay = 1, onBufferOverflow = BufferOverflow.DROP_OLDEST)
    override val userData: Flow<UserData> = _userData

    override suspend fun setImageResourceBookmarked(resourceId: String, isBookmarked: Boolean) {
        val current = _userData.replayCache.firstOrNull() ?: UserData(emptySet())
        val newBookmarks = if (isBookmarked) {
            current.bookmarkedImagesResources + resourceId
        } else {
            current.bookmarkedImagesResources - resourceId
        }
        _userData.tryEmit(current.copy(bookmarkedImagesResources = newBookmarks))
    }

    /**
     * Test-only API to set user data.
     */
    fun setUserData(userData: UserData) {
        _userData.tryEmit(userData)
    }
}
