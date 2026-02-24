package com.example.data.repository

import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.data.mapper.toDomainModel
import com.example.data.paging.UnsplashRemoteMediator
import com.example.database.AppDatabase
import com.example.database.mapper.toDomainModel
import com.example.domain.repository.ImageRepository
import com.example.model.ImageModel
import com.example.network.api.UnsplashPhotoAPI
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

const val IMAGE_REPOSITORY_TAG: String = "ImageRepositoryImpl"

class ImageRepositoryImpl @Inject constructor(
    private val api: UnsplashPhotoAPI,
    private val database: AppDatabase
) : ImageRepository {

    @OptIn(ExperimentalPagingApi::class)
    override fun getImages(): Flow<PagingData<ImageModel>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = true // 로딩 중 뼈대 화면을 보여주기 위해 true
            ),
            remoteMediator = UnsplashRemoteMediator(
                query = null,
                api = api,
                database = database
            ),
            pagingSourceFactory = {
                // DB를 SSOT(Single Source of Truth)로 사용
                database.imageDao().getPagingSource()
            }
        ).flow
            .map { PagingData ->
                PagingData.map { it.toDomainModel() }
            }
    }

    @OptIn(ExperimentalPagingApi::class)
    override fun searchImages(query: String): Flow<PagingData<ImageModel>> {
        // *참고*: 검색 결과는 별도의 테이블에 저장하거나, 메모리 캐시만 사용하는 전략을 쓸 수도 있습니다.
        // 포트폴리오의 단순화를 위해 메인 테이블을 공유하되, 검색 시에는 기존 데이터를 지우고 다시 채우는 방식을 사용합니다.
        // (실무에서는 SearchQueryEntity 등을 따로 둡니다)
        return Pager(
            config = PagingConfig(pageSize = 20, enablePlaceholders = true),
            remoteMediator = UnsplashRemoteMediator(
                query = query,
                api = api,
                database = database
            ),
            pagingSourceFactory = {
                // 여기서는 검색 결과 필터링 쿼리가 필요할 수 있으나,
                // RemoteMediator가 DB를 비우고 채우므로 getPagingSource() 재사용 가능
                database.imageDao().getPagingSource()
            }
        ).flow
            .map { PagingData ->
                PagingData.map { it.toDomainModel() }
            }
    }

    override fun getImageById(id: String): Flow<ImageModel?> = flow {
        val result = api.getPhotoById(id = id).toDomainModel()
        emit(result)
    }.catch {
        Log.e(IMAGE_REPOSITORY_TAG, "getImageById: $it")
    }


    override fun getImageArticle(id: String): Flow<ImageModel?> {
        return database.imageDao().getImageById(id).map { entity ->
            entity?.toDomainModel()
        }
    }
}