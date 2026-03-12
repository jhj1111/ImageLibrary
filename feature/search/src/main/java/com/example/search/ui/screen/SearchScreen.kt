package com.example.search.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.designsystem.component.EmptyResultScreen
import com.example.designsystem.theme.paddingLarge
import com.example.model.ImageModel
import com.example.search.config.SAMPLE_RECENT_SEARCHES
import com.example.search.model.SearchIntent
import com.example.search.model.SearchSideEffect
import com.example.search.ui.SearchViewModel
import com.example.ui.component.PhotoGrid
import kotlinx.coroutines.flow.collectLatest

@Composable
fun SearchScreen(
    viewModel: SearchViewModel = hiltViewModel(),
    onNavigateToDetail: (String) -> Unit
) {
    val pagedImages = viewModel.searchResult.collectAsLazyPagingItems()
    val uiState by viewModel.uiState.collectAsState()

    // SideEffect 처리
    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                is SearchSideEffect.NavigateToDetail -> onNavigateToDetail(effect.imageId)
            }
        }
    }

    SearchScreen(
        query = uiState.query,
        pagedImages = pagedImages,
        onQueryChange = { viewModel.handleIntent(SearchIntent.OnQueryChanged(it)) },
        onSearchTriggered = { viewModel.handleIntent(SearchIntent.OnSearchTriggered) },
        onImageClick = { imageId -> viewModel.handleIntent(SearchIntent.OnImageClicked(imageId)) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SearchScreen(
    query: String,
    pagedImages: LazyPagingItems<ImageModel>,
    onQueryChange: (String) -> Unit,
    onSearchTriggered: () -> Unit,
    onImageClick: (String) -> Unit
) {
    val focusManager = LocalFocusManager.current

    Column {
        SearchBar(
            query = query,
            onQueryChange = onQueryChange,
            onSearch = {
                focusManager.clearFocus()
                onSearchTriggered()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(paddingLarge)
        )
        // 최근 검색어 (더미 데이터 예시)
        if (pagedImages.itemCount == 0) {
            RecentSearches(
                searches = SAMPLE_RECENT_SEARCHES,
                onClick = {
                    onQueryChange(it)
                    onSearchTriggered()
                }
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            if (pagedImages.itemCount > 0) {
                PhotoGrid(
                    pagedImages = pagedImages,
                    onImageClick = onImageClick
                )
            } else if (query.isNotEmpty() && pagedImages.itemCount == 0) {
                // 검색 결과 없음 표시
                EmptyResultScreen(query = query)
            }
        }

    }

}