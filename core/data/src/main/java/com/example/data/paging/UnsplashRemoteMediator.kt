package com.example.data.paging

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.example.data.mapper.toEntity
import com.example.database.AppDatabase
import com.example.database.entity.ImageEntity
import com.example.database.entity.RemoteKeysEntity
import com.example.network.api.UnsplashPhotoAPI
import retrofit2.HttpException
import java.io.IOException

/**
 * Paging 3의 두뇌 역할.
 * DB에 데이터가 부족할 때 네트워크에서 데이터를 가져와 DB에 채워넣습니다.
 * * @param query 검색어 (null이면 트렌드/홈 화면, 값이 있으면 검색 화면 동작)
 */
@OptIn(ExperimentalPagingApi::class)
class UnsplashRemoteMediator(
    private val query: String? = null,
    private val api: UnsplashPhotoAPI,
    private val database: AppDatabase
) : RemoteMediator<Int, ImageEntity>() {

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, ImageEntity>
    ): MediatorResult {
        return try {
            // 1. 로드 타입에 따라 페이지 키(Page Key) 결정
            val page = when (loadType) {
                LoadType.REFRESH -> {
                    // 사용자가 당겨서 새로고침하거나, 최초 진입 시
                    val remoteKeys = getRemoteKeyClosestToCurrentPosition(state)
                    remoteKeys?.nextKey?.minus(1) ?: 1
                }
                LoadType.PREPEND -> {
                    // 스크롤을 위로 올릴 때 (이전 데이터 로드)
                    val remoteKeys = getRemoteKeyForFirstItem(state)
                    // 이전 키가 없으면 로드 중단 (끝에 도달)
                    val prevKey = remoteKeys?.prevKey
                        ?: return MediatorResult.Success(endOfPaginationReached = remoteKeys != null)
                    prevKey
                }
                LoadType.APPEND -> {
                    // 스크롤을 아래로 내릴 때 (다음 데이터 로드)
                    val remoteKeys = getRemoteKeyForLastItem(state)
                    // 다음 키가 없으면 로드 중단
                    val nextKey = remoteKeys?.nextKey
                        ?: return MediatorResult.Success(endOfPaginationReached = remoteKeys != null)
                    nextKey
                }
            }

            // 2. 네트워크 요청
            // 검색어가 있으면 searchPhotos, 없으면 getPhotos 호출
            val apiResponse = if (query == null) {
                api.getPhotos(page = page, perPage = state.config.pageSize)
            } else {
                api.searchPhotos(query = query, page = page, perPage = state.config.pageSize).results
            }

            // 3. 더 불러올 데이터가 있는지 확인
            val endOfPaginationReached = apiResponse.isEmpty()

            // 4. DB 트랜잭션 (저장)
            database.withTransaction {
                // REFRESH일 경우 기존 데이터 삭제 (새로고침)
                if (loadType == LoadType.REFRESH) {
                    database.remoteKeysDao().clearRemoteKeys()
                    database.imageDao().clearAll()
                }

                // 다음/이전 페이지 키 계산
                val prevKey = if (page == 1) null else page - 1
                val nextKey = if (endOfPaginationReached) null else page + 1

                // RemoteKeys 저장
                val keys = apiResponse.map { photo ->
                    RemoteKeysEntity(
                        id = photo.id,
                        prevKey = prevKey,
                        nextKey = nextKey
                    )
                }
                database.remoteKeysDao().insertAll(keys)

                // ImageEntity 저장 (DTO -> Entity 변환)
                val entities = apiResponse.mapIndexed { index, dto ->
                    dto.toEntity(indexInResponse = index) // 아래 확장 함수 참조
                }
                database.imageDao().insertAll(entities)
            }

            MediatorResult.Success(endOfPaginationReached = endOfPaginationReached)

        } catch (exception: IOException) {
            // 네트워크 연결 실패 등
            MediatorResult.Error(exception)
        } catch (exception: HttpException) {
            // API 에러 (404, 500 등)
            MediatorResult.Error(exception)
        }
    }

    // --- Helper Functions for Keys ---

    private suspend fun getRemoteKeyClosestToCurrentPosition(
        state: PagingState<Int, ImageEntity>
    ): RemoteKeysEntity? {
        // 현재 보고 있는 포지션(anchorPosition)과 가장 가까운 아이템의 키를 찾음
        return state.anchorPosition?.let { position ->
            state.closestItemToPosition(position)?.id?.let { id ->
                database.remoteKeysDao().getRemoteKeysId(id)
            }
        }
    }

    private suspend fun getRemoteKeyForFirstItem(
        state: PagingState<Int, ImageEntity>
    ): RemoteKeysEntity? {
        // 로드된 페이지 중 첫 번째 아이템의 키
        return state.pages.firstOrNull { it.data.isNotEmpty() }?.data?.firstOrNull()
            ?.let { item ->
                database.remoteKeysDao().getRemoteKeysId(item.id)
            }
    }

    private suspend fun getRemoteKeyForLastItem(
        state: PagingState<Int, ImageEntity>
    ): RemoteKeysEntity? {
        // 로드된 페이지 중 마지막 아이템의 키
        return state.pages.lastOrNull { it.data.isNotEmpty() }?.data?.lastOrNull()
            ?.let { item ->
                database.remoteKeysDao().getRemoteKeysId(item.id)
            }
    }
}