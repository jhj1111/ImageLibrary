package com.example.database.mapper

import com.example.database.entity.BookmarkEntity
import com.example.model.ImageModel

fun BookmarkEntity.toDomainModel(): ImageModel {
    return ImageModel(
        id = this.id,
        imageUrl = this.imageUrlRegular,
        thumbnailUrl = this.imageUrlSmall,
        aspectRatio = if (this.height > 0) this.width.toFloat() / this.height.toFloat() else 1f,
        blurHash = this.blurHash,
        description = this.description ?: "",
        authorName = this.userName,
        authorProfileUrl = this.userProfileImage,
        likes = this.likes
    )
}