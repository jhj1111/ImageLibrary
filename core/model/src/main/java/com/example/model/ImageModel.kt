package com.example.model

data class ImageModel(
    val id: String,
    val imageUrl: String,
    val thumbnailUrl: String,
    val aspectRatio: Float, // UI 레이아웃 계산(Jank 방지)을 위해 미리 계산
    val blurHash: String?,
    val description: String,
    val authorName: String,
    val authorProfileUrl: String?,
    val likes: Int
)