package com.example.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey
    val id: String,
    val width: Int,
    val height: Int,
    val color: String?,
    val blurHash: String?,
    val imageUrlRegular: String,
    val imageUrlSmall: String,
    val userName: String,
    val userProfileImage: String?,
    val description: String?,
    val likes: Int,
    val savedAt: Long = System.currentTimeMillis() // 정렬용 타임스탬프
)
