package com.example.article.model

import com.example.common.model.UiState
import com.example.model.ImageModel

data class ArticleUiState(
    val isLoading: Boolean = true,
    val image: ImageModel? = null,
    val isBookmarked: Boolean = false,
    val error: String? = null
) : UiState