package com.example.data.repository

import com.example.datastore.ILPreferencesDataSource
import com.example.domain.repository.UserDataRepository
import com.example.model.UserData
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserDataRepositoryImpl @Inject constructor(
    private val ilPreferencesDataSource: ILPreferencesDataSource,
): UserDataRepository {
    override val userData: Flow<UserData> = ilPreferencesDataSource.userData
    override suspend fun setImageResourceBookmarked(resourceId: String, isBookmarked: Boolean) {
        ilPreferencesDataSource.setImageResourceBookmarked(resourceId, isBookmarked)
    }
}