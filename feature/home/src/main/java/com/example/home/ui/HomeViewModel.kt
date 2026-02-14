package com.example.home.ui

import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.common.base.BaseViewModel
import com.example.domain.usecase.GetImagesUseCase
import com.example.home.model.HomeIntent
import com.example.home.model.HomeSideEffect
import com.example.home.model.HomeUiState
import com.example.model.ImageModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getImagesUseCase: GetImagesUseCase
) : BaseViewModel<HomeUiState, HomeIntent, HomeSideEffect>(HomeUiState()) {

    // Paging Data Flow (Cold Flow)
    // Compose UI에서 collectAsLazyPagingItems()로 구독합니다.
    val pagedImages: Flow<PagingData<ImageModel>> = getImagesUseCase()
        .cachedIn(viewModelScope) // ViewModel Scope에 캐싱하여 Configuration Change(회전 등)에도 데이터 유지

    init {
        // 초기 데이터 로드는 Paging Adapter가 알아서 flow를 구독할 때 시작됩니다.
    }

    override fun handleIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.LoadData -> {
                // Paging3는 별도의 Load 호출이 필요 없고 Flow 구독 시 자동 시작
                // 필요하다면 여기서 Refresh 상태 등을 관리할 수 있음
            }
            is HomeIntent.OnImageClicked -> {
                setEffect { HomeSideEffect.NavigateToDetail(intent.imageId) }
            }
            is HomeIntent.OnSearchClicked -> {
                setEffect { HomeSideEffect.NavigateToSearch }
            }
        }
    }
}