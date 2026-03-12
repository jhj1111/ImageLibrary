package com.example.domain.repository

import com.example.model.ImageModel
import kotlinx.coroutines.flow.Flow

interface BookmarkRepository {
    fun getBookmarks(): Flow<List<ImageModel>>
    fun getBookmarkedById(imageId: String): Flow<ImageModel?>
    suspend fun addBookmark(image: ImageModel)
    suspend fun removeBookmark(imageId: String)
}