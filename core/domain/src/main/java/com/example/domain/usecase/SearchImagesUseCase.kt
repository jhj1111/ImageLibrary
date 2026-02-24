package com.example.domain.usecase

import androidx.paging.PagingData
import com.example.domain.repository.ImageRepository
import com.example.model.ImageModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchImagesUseCase @Inject constructor(
    private val repository: ImageRepository
) {
    operator fun invoke(query: String): Flow<PagingData<ImageModel>> {
        return repository.searchImages(query)
//            .map { pagingData ->
//                pagingData.map { imageEntity ->
//                    imageEntity.toDomainModel()
//                }
//            }
    }
}