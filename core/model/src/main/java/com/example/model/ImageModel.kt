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
) {
    companion object {
        val EMPTY = ImageModel(
            id = "",
            imageUrl = "",
            thumbnailUrl = "",
            aspectRatio = 0f,
            blurHash = null,
            description = "",
            authorName = "",
            authorProfileUrl = null,
            likes = 0
        )
        val SAMPLE = ImageModel(
            id = "1",
            imageUrl = "https://picsum.photos/id/237/200/300",
            thumbnailUrl = "https://picsum.photos/id/237/200/300",
            aspectRatio = 1f,
            blurHash = null,
            description = "Description",
            authorName = "Author",
            authorProfileUrl = null,
            likes = 100
        )
    }
}