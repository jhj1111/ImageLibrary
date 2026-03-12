package com.example.article.ui

import androidx.lifecycle.viewModelScope
import com.example.article.model.ArticleIntent
import com.example.article.model.ArticleSideEffect
import com.example.article.model.ArticleUiState
import com.example.common.base.BaseViewModel
import com.example.common.result.Result
import com.example.common.result.asResult
import com.example.domain.repository.BookmarkRepository
import com.example.domain.repository.UserDataRepository
import com.example.domain.usecase.GetImageByIdUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = ArticleViewModel.Factory::class)
class ArticleViewModel @AssistedInject constructor(
    private val bookmarkRepository: BookmarkRepository,
    getImageByIdUseCase: GetImageByIdUseCase,
    private val userDataRepository: UserDataRepository,
    @Assisted val imageId: String,
) : BaseViewModel<ArticleUiState, ArticleIntent, ArticleSideEffect>(ArticleUiState()) {

    init {
        viewModelScope.launch {
            articleUiState(
                uiState = uiState.value,
                imageId = imageId,
                getImageByIdUseCase = getImageByIdUseCase,
                bookmarkRepository = bookmarkRepository,
            )
                .collect { setState { it } }
        }
    }

    @AssistedFactory
    interface Factory {
        fun create(
            imageId: String,
        ): ArticleViewModel
    }


    override fun handleIntent(intent: ArticleIntent) {
        when (intent) {
            ArticleIntent.ToggleBookmark -> toggleBookmark()
            ArticleIntent.OnBackClicked -> setEffect { ArticleSideEffect.NavigateBack }
        }
    }

    private fun toggleBookmark() {
        val currentState = uiState.value
        val image = currentState.image ?: return

        viewModelScope.launch {
            userDataRepository.setImageResourceBookmarked(image.id, !currentState.isBookmarked)

            if (currentState.isBookmarked) {
                bookmarkRepository.removeBookmark(image.id)
                setEffect { ArticleSideEffect.ShowSnackbar("Bookmark removed") }
            } else {
                bookmarkRepository.addBookmark(image)
                setEffect { ArticleSideEffect.ShowSnackbar("Saved to collection") }
            }
            // State update is handled automatically by the flow collection in init block
        }
    }
}

private fun articleUiState(
    uiState: ArticleUiState,
    imageId: String,
    getImageByIdUseCase: GetImageByIdUseCase,
    bookmarkRepository: BookmarkRepository,
): Flow<ArticleUiState> {
    return combine(
        getImageByIdUseCase(imageId),
        bookmarkRepository.getBookmarks(),
        ::Pair,
    )
        .asResult()
        .map { result ->
            when (result) {
                is Result.Success -> {
                    val image = result.data.first
                    val bookmarked = result.data.second.map { it.id }.toSet()

                    uiState.copy(
                        isLoading = false,
                        image = image,
                        isBookmarked = bookmarked.contains(image?.id ?: ""),
                        error = null,
                    )
                }
                is Result.Loading -> uiState.copy(
                    image = null,
                    isBookmarked = false,
                    isLoading = true,
                    error = null,
                )
                is Result.Error -> uiState.copy(
                    isLoading = false,
                    image = null,
                    isBookmarked = false,
                    error = result.exception.message,
                )
            }
        }
}