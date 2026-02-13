package com.example.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 이미지 캐싱용 테이블
 * 네트워크 DTO의 중첩 구조(Urls, User)를 Flattening(평탄화)하여 저장합니다.
 * 조인 쿼리 없이 빠르게 읽기 위함입니다.
 */
@Entity(tableName = "images")
data class ImageEntity(
    @PrimaryKey
    val id: String,

    // UI 레이아웃 계산용 (Jank 방지 핵심)
    val width: Int,
    val height: Int,
    val color: String?,
    val blurHash: String?,

    // 이미지 URL (필요한 것만 저장)
    val imageUrlRegular: String,
    val imageUrlSmall: String,

    // 사용자 정보 (UI 표시용)
    val userName: String,
    val userProfileImage: String?,

    val description: String?,
    val likes: Int,

    // 정렬 순서 유지를 위한 필드 (필수 아님, Paging 순서 보장용)
    // API 응답 순서대로 저장하기 위해 사용될 수 있습니다.
    val indexInResponse: Int = -1
)
