package com.example.home.model

import com.example.common.model.UiIntent

// 2. Intent: 사용자가 할 수 있는 행동 정의
sealed interface HomeIntent : UiIntent {
    data object LoadData : HomeIntent
    data class OnImageClicked(val imageId: String) : HomeIntent
    data object OnSearchClicked : HomeIntent
}