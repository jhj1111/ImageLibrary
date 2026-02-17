package com.example.search.ui

import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.common.base.BaseViewModel
import com.example.domain.usecase.SearchImagesUseCase
import com.example.model.ImageModel
import com.example.search.model.SearchIntent
import com.example.search.model.SearchSideEffect
import com.example.search.model.SearchUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import javax.inject.Inject

@HiltViewModel
@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
class SearchViewModel @Inject constructor(
    private val searchImagesUseCase: SearchImagesUseCase
) : BaseViewModel<SearchUiState, SearchIntent, SearchSideEffect>(SearchUiState()) {

    private val _searchQuery = MutableStateFlow("")

    val searchResult: Flow<PagingData<ImageModel>> = _searchQuery
        .debounce(300) // 300ms 디바운스
        .filter { it.isNotEmpty() }
        .flatMapLatest { query ->
            searchImagesUseCase(query)
        }
        .cachedIn(viewModelScope)

    override fun handleIntent(intent: SearchIntent) {
        when (intent) {
            is SearchIntent.OnQueryChanged -> {
                setState { copy(query = intent.query) }
            }
            is SearchIntent.OnSearchTriggered -> {
                _searchQuery.value = uiState.value.query
            }
            is SearchIntent.OnImageClicked -> {
                setEffect { SearchSideEffect.NavigateToDetail(intent.imageId) }
            }
        }
    }
}