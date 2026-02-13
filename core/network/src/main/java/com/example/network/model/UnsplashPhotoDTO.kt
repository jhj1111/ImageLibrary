package com.example.network.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Unsplash 이미지 데이터 모델
 * UI 최적화를 위해 width, height, blur_hash가 필수적입니다.
 */
@JsonClass(generateAdapter = true)
data class UnsplashPhotoDto(
    val id: String,
    val width: Int,
    val height: Int,
    val color: String? = "#E0E0E0",
    @Json(name = "blur_hash")
    val blurHash: String?,
    @Json(name = "alt_description")
    val description: String?,
    val urls: PhotoUrlsDto,
    val user: UserDto,
    val likes: Int,
    // 상세 화면용 (리스트 조회 시에는 null일 수 있음)
    val views: Int? = 0,
    val downloads: Int? = 0
)

@JsonClass(generateAdapter = true)
data class PhotoUrlsDto(
    val raw: String,
    val full: String,
    val regular: String, // 리스트 및 상세화면용
    val small: String,
    val thumb: String    // 썸네일용 (Low Res)
)

@JsonClass(generateAdapter = true)
data class UserDto(
    val id: String,
    val username: String,
    val name: String,
    @Json(name = "profile_image")
    val profileImage: ProfileImageDto?
)

@JsonClass(generateAdapter = true)
data class ProfileImageDto(
    val small: String,
    val medium: String,
    val large: String
)

/**
 * 검색 결과 래퍼 (Pagination 지원)
 */
@JsonClass(generateAdapter = true)
data class SearchResponseDto(
    val total: Int,
    @Json(name = "total_pages")
    val totalPages: Int,
    val results: List<UnsplashPhotoDto>
)