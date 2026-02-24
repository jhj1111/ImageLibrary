package com.example.testing.repository

import com.example.domain.repository.BookmarkRepository
import com.example.model.ImageModel
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TestBookmarkRepository @Inject constructor() : BookmarkRepository {

    private val bookmarksFlow: MutableSharedFlow<List<ImageModel>> =
        MutableSharedFlow(replay = 1, onBufferOverflow = BufferOverflow.DROP_OLDEST)

    override fun getBookmarks(): Flow<List<ImageModel>> = bookmarksFlow

    override fun getBookmarkedById(imageId: String): Flow<ImageModel?> =
        bookmarksFlow.map { it.find { image -> image.id == imageId } }

    override suspend fun addBookmark(image: ImageModel) {
        val current = bookmarksFlow.replayCache.firstOrNull() ?: emptyList()
        if (current.none { it.id == image.id }) {
            bookmarksFlow.tryEmit(current + image)
        }
    }

    override suspend fun removeBookmark(imageId: String) {
        val current = bookmarksFlow.replayCache.firstOrNull() ?: emptyList()
        bookmarksFlow.tryEmit(current.filterNot { it.id == imageId })
    }

    /**
     * Test-only API to initialize bookmarks.
     */
    fun sendBookmarks(bookmarks: List<ImageModel>) {
        bookmarksFlow.tryEmit(bookmarks)
    }
}
