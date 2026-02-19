package com.example.article.model

import com.example.common.model.UiIntent

sealed interface ArticleIntent : UiIntent {
    data object ToggleBookmark : ArticleIntent
    data object OnBackClicked : ArticleIntent
}