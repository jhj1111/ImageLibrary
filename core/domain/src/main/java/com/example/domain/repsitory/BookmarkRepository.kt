package com.example.domain.repsitory

import com.example.model.ImageModel
import kotlinx.coroutines.flow.Flow

interface BookmarkRepository {
    fun getBookmarks(): Flow<List<ImageModel>>
    suspend fun addBookmark(image: ImageModel)
    suspend fun removeBookmark(imageId: String)
}