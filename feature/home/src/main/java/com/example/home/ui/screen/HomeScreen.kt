package com.example.home.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.designsystem.component.ErrorScreen
import com.example.designsystem.component.LoadingScreen
import com.example.home.model.HomeIntent
import com.example.home.model.HomeSideEffect
import com.example.home.ui.HomeViewModel
import com.example.model.ImageModel
import com.example.ui.component.PhotoGrid

// -----------------------------------------------------------------------------
// 1. Entry Point (Route)
// -----------------------------------------------------------------------------
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onNavigateToDetail: (String) -> Unit,
    onNavigateToSearch: () -> Unit
) {
    // Flow<PagingData>를 LazyPagingItems로 변환
    val pagedImages = viewModel.pagedImages.collectAsLazyPagingItems()

    // SideEffect 처리 (Navigation)
    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is HomeSideEffect.NavigateToDetail -> onNavigateToDetail(effect.imageId)
                is HomeSideEffect.NavigateToSearch -> onNavigateToSearch()
            }
        }
    }

    HomeScreen(
        pagedImages = pagedImages,
        onImageClick = { imageId -> viewModel.handleIntent(HomeIntent.OnImageClicked(imageId)) },
        onSearchClick = { viewModel.handleIntent(HomeIntent.OnSearchClicked) }
    )
}

// -----------------------------------------------------------------------------
// 2. Main Screen
// -----------------------------------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun HomeScreen(
    pagedImages: LazyPagingItems<ImageModel>,
    onImageClick: (String) -> Unit,
    onSearchClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // 초기 로딩 중일 때 표시할 화면
        if (pagedImages.loadState.refresh is LoadState.Loading) {
            LoadingScreen()
        } else {
            PhotoGrid(
                pagedImages = pagedImages,
                onImageClick = onImageClick
            )
        }

        // 초기 로딩 에러 발생 시 표시할 화면
        if (pagedImages.loadState.refresh is LoadState.Error) {
            ErrorScreen(
                message = "Failed to load trends.",
                onRetry = { pagedImages.retry() }
            )
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun HomeScreenPreview() {
//    MaterialTheme {
//        HomeScreen(
//            pagedImages = LazyPagingItems(listOf(ImageModel.EMPTY)),
//            onImageClick = {},
//            onSearchClick = {}
//        )
//    }
//}