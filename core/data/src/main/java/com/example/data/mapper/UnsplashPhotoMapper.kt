package com.example.data.mapper

import com.example.database.entity.ImageEntity
import com.example.model.ImageModel
import com.example.network.model.UnsplashPhotoDto

fun UnsplashPhotoDto.toEntity(indexInResponse: Int = -1): ImageEntity {
    return ImageEntity(
        id = this.id,
        width = this.width,
        height = this.height,
        color = this.color,
        blurHash = this.blurHash,
        imageUrlRegular = this.urls.regular,
        imageUrlSmall = this.urls.small,
        userName = this.user.name,
        userProfileImage = this.user.profileImage?.medium,
        description = this.description,
        likes = this.likes,
        indexInResponse = indexInResponse
    )
}

fun UnsplashPhotoDto.toDomainModel(): ImageModel = ImageModel(
    id = this.id,
    imageUrl = this.urls.small,
    thumbnailUrl = this.urls.thumb,
    aspectRatio = this.height.toFloat() / this.width.toFloat(),
    blurHash = this.blurHash,
    description = this.description ?: "",
    authorName = this.user.name,
    authorProfileUrl = this.user.profileImage?.medium,
    likes = this.likes,
)