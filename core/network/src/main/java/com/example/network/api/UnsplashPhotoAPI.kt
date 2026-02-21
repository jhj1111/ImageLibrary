package com.example.network.api

import com.example.network.model.SearchResponseDto
import com.example.network.model.UnsplashPhotoDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface UnsplashPhotoAPI {
    /**
     * 트렌드(홈) 이미지 조회
     * @param page 페이지 번호 (1부터 시작)
     * @param perPage 페이지당 아이템 수 (기본 10)
     */
    @GET("photos")
    suspend fun getPhotos(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int = 20,
        @Query("order_by") orderBy: String = "popular"
    ): List<UnsplashPhotoDto>

    /**
     * 이미지 검색
     */
    @GET("search/photos")
    suspend fun searchPhotos(
        @Query("query") query: String,
        @Query("page") page: Int,
        @Query("per_page") perPage: Int = 20
    ): SearchResponseDto

    /**
     * 이미지 상세 정보 조회
     */
    @GET("photos/{id}")
    suspend fun getPhotoById(
        @Path("id") id: String
    ): UnsplashPhotoDto
}