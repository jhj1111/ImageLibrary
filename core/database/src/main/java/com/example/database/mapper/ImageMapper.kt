package com.example.database.mapper

import com.example.database.entity.ImageEntity
import com.example.model.ImageModel

fun ImageEntity.toDomainModel(): ImageModel {
    return ImageModel(
        id = this.id,
        imageUrl = this.imageUrlRegular,
        thumbnailUrl = this.imageUrlSmall,
        // 0으로 나누기 방지 및 기본 비율 설정
        aspectRatio = if (this.height > 0) this.width.toFloat() / this.height.toFloat() else 1f,
        blurHash = this.blurHash,
        description = this.description ?: "",
        authorName = this.userName,
        authorProfileUrl = this.userProfileImage,
        likes = this.likes
    )
}