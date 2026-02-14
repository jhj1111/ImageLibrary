package com.example.home.model

import com.example.common.model.UiState

// 1. State: 화면에 보여줄 상태 정의
data class HomeUiState(
    val isLoading: Boolean = false
    // PagingData는 StateFlow로 관리하기 어렵기 때문에 별도의 Flow로 노출합니다.
) : UiState