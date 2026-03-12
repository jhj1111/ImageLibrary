package com.example.testing.repository

import androidx.paging.PagingData
import com.example.domain.repository.ImageRepository
import com.example.model.ImageModel
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TestImageRepository @Inject constructor() : ImageRepository {

    private val imagesFlow: MutableSharedFlow<PagingData<ImageModel>> =
        MutableSharedFlow(replay = 1, onBufferOverflow = BufferOverflow.DROP_OLDEST)

    private val imageDetailFlow: MutableSharedFlow<ImageModel?> =
        MutableSharedFlow(replay = 1, onBufferOverflow = BufferOverflow.DROP_OLDEST)

    override fun getImages(): Flow<PagingData<ImageModel>> = imagesFlow

    override fun searchImages(query: String): Flow<PagingData<ImageModel>> = imagesFlow

    override fun getImageById(id: String): Flow<ImageModel?> = imageDetailFlow

    override fun getImageArticle(id: String): Flow<ImageModel?> = imageDetailFlow

    /**
     * Test-only API to send paging data.
     */
    fun sendImages(data: PagingData<ImageModel>) {
        imagesFlow.tryEmit(data)
    }

    /**
     * Test-only API to send image detail.
     */
    fun sendImageDetail(image: ImageModel?) {
        imageDetailFlow.tryEmit(image)
    }
}
