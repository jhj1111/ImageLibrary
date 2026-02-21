package com.example.bookmark.model

import com.example.model.ImageModel

sealed interface BookmarkUiState {
    data class Loading(val isLoading: Boolean) : BookmarkUiState
    data class Success(val bookmarks: List<ImageModel>) : BookmarkUiState
    data class Error(val exception: Throwable) : BookmarkUiState
}