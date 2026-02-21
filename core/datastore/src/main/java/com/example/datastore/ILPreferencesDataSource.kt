package com.example.datastore

import android.util.Log
import androidx.datastore.core.DataStore
import com.example.datastore.data.UserPreferences
import com.example.datastore.data.copy
import com.example.model.UserData
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

class ILPreferencesDataSource @Inject constructor(
    private val userPreferences: DataStore<UserPreferences>
) {
    val userData = userPreferences.data
        .map {
            UserData(
                bookmarkedImagesResources = it.bookmarkedImagesResourceIdsMap.keys,
            )
        }
    suspend fun setImageResourceBookmarked(resourceId: String, isBookmarked: Boolean) {
        try {
            userPreferences.updateData {
                it.copy {
                    if (isBookmarked) {
                        bookmarkedImagesResourceIds.put(resourceId, true)
                    } else {
                        bookmarkedImagesResourceIds.remove(resourceId)
                    }
                }
            }
        } catch (ioException: IOException) {
            Log.e("ILPreferences", "Failed to update user preferences", ioException)
        }
    }
}