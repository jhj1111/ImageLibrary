package com.example.domain.repository

import com.example.model.UserData
import kotlinx.coroutines.flow.Flow

interface UserDataRepository {
    /**
     * [UserData] 저장
     */
    val userData: Flow<UserData>
    suspend fun setImageResourceBookmarked(resourceId: String, isBookmarked: Boolean)
    // ToDo Theme 설정 등
}