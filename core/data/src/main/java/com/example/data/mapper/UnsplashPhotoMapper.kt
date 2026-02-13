package com.example.data.mapper

import com.example.database.entity.ImageEntity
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