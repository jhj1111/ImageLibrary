package com.example.data.repository

import androidx.paging.PagingData
import com.example.database.entity.ImageEntity
import kotlinx.coroutines.flow.Flow

interface ImageRepository {
    // 트렌드 이미지 가져오기
    fun getImages(): Flow<PagingData<ImageEntity>>
    // 검색 이미지 가져오기
    fun searchImages(query: String): Flow<PagingData<ImageEntity>>
}