package com.example.search.model

import com.example.common.model.UiSideEffect

sealed interface SearchSideEffect : UiSideEffect {
    data class NavigateToDetail(val imageId: String) : SearchSideEffect
}