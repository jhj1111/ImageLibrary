package com.example.data.repository

import com.example.database.dao.BookmarkDao
import com.example.database.entity.BookmarkEntity
import com.example.database.mapper.toDomainModel
import com.example.domain.repository.BookmarkRepository
import com.example.model.ImageModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class BookmarkRepositoryImpl @Inject constructor(
    private val bookmarkDao: BookmarkDao
) : BookmarkRepository {

    override fun getBookmarks(): Flow<List<ImageModel>> {
        return bookmarkDao.getAllBookmarks().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    override fun getBookmarkedById(imageId: String): Flow<ImageModel?> {
        return bookmarkDao.getBookmarkedById(imageId).map { it?.toDomainModel() }
    }

    override suspend fun addBookmark(image: ImageModel) {
        val entity = BookmarkEntity(
            id = image.id,
            width = (image.aspectRatio * 100).toInt(), // 임시 복원
            height = 100, // 임시 복원
            color = "#E0E0E0",
            blurHash = image.blurHash,
            imageUrlRegular = image.imageUrl,
            imageUrlSmall = image.thumbnailUrl,
            userName = image.authorName,
            userProfileImage = image.authorProfileUrl,
            description = image.description,
            likes = image.likes
        )
        bookmarkDao.insertBookmark(entity)
    }

    override suspend fun removeBookmark(imageId: String) {
        bookmarkDao.deleteBookmark(imageId)
    }
}