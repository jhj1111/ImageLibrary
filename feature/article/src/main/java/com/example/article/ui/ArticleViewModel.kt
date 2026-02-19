package com.example.article.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.article.model.ArticleIntent
import com.example.article.model.ArticleSideEffect
import com.example.article.model.ArticleUiState
import com.example.common.base.BaseViewModel
import com.example.domain.repsitory.BookmarkRepository
import com.example.domain.repsitory.ImageRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel(assistedFactory = ArticleViewModel.Factory::class)
class ArticleViewModel @AssistedInject constructor(
//    savedStateHandle: SavedStateHandle,
    private val imageRepository: ImageRepository,
    private val bookmarkRepository: BookmarkRepository,
    @Assisted val imageId: String,
) : BaseViewModel<ArticleUiState, ArticleIntent, ArticleSideEffect>(ArticleUiState()) {

    // Navigation Argument로 전달받은 imageId
//    private val imageId: String = checkNotNull(savedStateHandle["imageId"])

    init {
        fetchArticle()
    }

    @AssistedFactory
    interface Factory {
        fun create(
            imageId: String,
        ): ArticleViewModel
    }

    private fun fetchArticle() {
        viewModelScope.launch {
            // 이미지 정보와 북마크 여부를 병렬로 구독하여 Combine
            combine(
                imageRepository.getImageArticle(imageId),
                // BookmarkRepository에 isBookmarked(id) 함수가 있다고 가정 (아래 설명 참조)
                // 만약 없다면 bookmarkRepository.getBookmarks().map { list -> list.any { it.id == imageId } } 로 대체 가능
                bookmarkRepository.getBookmarks()
            ) { image, bookmarks ->
                val isBookmarked = bookmarks.any { it.id == imageId }

                if (image != null) {
                    ArticleUiState(
                        isLoading = false,
                        image = image,
                        isBookmarked = isBookmarked
                    )
                } else {
                    ArticleUiState(isLoading = false, error = "Image not found")
                }
            }.collect { newState ->
                setState { newState }
            }
        }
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
            if (currentState.isBookmarked) {
                bookmarkRepository.removeBookmark(image.id)
                setEffect { ArticleSideEffect.ShowToast("Bookmark removed") }
            } else {
                bookmarkRepository.addBookmark(image)
                setEffect { ArticleSideEffect.ShowToast("Saved to collection") }
            }
            // State update is handled automatically by the flow collection in init block
        }
    }
}