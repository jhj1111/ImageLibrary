package com.example.domain.usecase

import com.example.domain.repository.BookmarkRepository
import com.example.domain.repository.ImageRepository
import com.example.model.ImageModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
class GetImageByIdUseCase @Inject constructor(
    private val bookmarkRepository: BookmarkRepository,
    private val imageRepository: ImageRepository,
) {
    operator fun invoke(imageId: String): Flow<ImageModel?> {
        return bookmarkRepository.getBookmarkedById(imageId)
            .flatMapLatest { bookmark ->
                if (bookmark != null) {
                    flowOf(bookmark)
                } else {
                    imageRepository.getImageById(imageId)
                }
            }
    }
}