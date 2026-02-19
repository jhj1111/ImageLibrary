package com.example.article.model

import com.example.common.model.UiSideEffect

sealed interface ArticleSideEffect : UiSideEffect {
    data object NavigateBack : ArticleSideEffect
    data class ShowToast(val message: String) : ArticleSideEffect
}