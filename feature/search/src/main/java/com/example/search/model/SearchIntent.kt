package com.example.search.model

import com.example.common.model.UiIntent

sealed interface SearchIntent : UiIntent {
    data class OnQueryChanged(val query: String) : SearchIntent
    data object OnSearchTriggered : SearchIntent
    data class OnImageClicked(val imageId: String) : SearchIntent
}