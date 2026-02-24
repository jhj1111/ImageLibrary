package com.example.domain.usecase

import androidx.paging.PagingData
import com.example.domain.repository.ImageRepository
import com.example.model.ImageModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetImagesUseCase @Inject constructor(
    private val repository: ImageRepository
) {
    // PagingData<Entity>를 PagingData<Model>로 변환하여 반환
    operator fun invoke(): Flow<PagingData<ImageModel>> {
        return repository.getImages()
//            .map { pagingData ->
//                pagingData.map { imageEntity ->
//                    imageEntity.toDomainModel()
//                }
//            }
    }
}