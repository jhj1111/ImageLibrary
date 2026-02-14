package com.example.home.model

import com.example.common.model.UiSideEffect

// 3. Effect: 네비게이션 등 일회성 이벤트 정의
sealed interface HomeSideEffect : UiSideEffect {
    data class NavigateToDetail(val imageId: String) : HomeSideEffect
    data object NavigateToSearch : HomeSideEffect
}