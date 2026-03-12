package com.example.domain.repository

import androidx.paging.PagingData
import com.example.model.ImageModel
import kotlinx.coroutines.flow.Flow

interface ImageRepository {
    // 트렌드 이미지 가져오기
    fun getImages(): Flow<PagingData<ImageModel>>
    // 검색 이미지 가져오기
    fun searchImages(query: String): Flow<PagingData<ImageModel>>
    // 이미지 상세
    fun getImageById(id: String): Flow<ImageModel?>
    // 이미지 정보
    fun getImageArticle(id: String): Flow<ImageModel?>
}