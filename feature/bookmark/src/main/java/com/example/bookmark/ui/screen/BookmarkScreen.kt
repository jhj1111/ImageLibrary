package com.example.bookmark.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.bookmark.ui.BookmarkViewModel
import com.example.designsystem.component.DynamicAsyncImage
import com.example.designsystem.component.EmptyResultScreen
import com.example.designsystem.icons.ILIcons
import com.example.designsystem.theme.adaptiveSizeMedium
import com.example.designsystem.theme.elevationMicro
import com.example.designsystem.theme.paddingLarge
import com.example.designsystem.theme.paddingMedium
import com.example.model.ImageModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookmarkScreen(
    viewModel: BookmarkViewModel = hiltViewModel(),
    onNavigateToDetail: (String) -> Unit
) {
    val bookmarks by viewModel.bookmarks.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Collection") },
                actions = {
                    // 오프라인 모드 뱃지
                    AssistChip(
                        onClick = {},
                        label = { Text("Offline Ready") },
                        leadingIcon = { Icon(ILIcons.Info, null) },
                        modifier = Modifier.padding(end = paddingLarge)
                    )
                }
            )
        }
    ) { paddingValues ->
        if (bookmarks.isEmpty()) {
            EmptyResultScreen(modifier = Modifier.padding(paddingValues))
//            EmptyBookmarkScreen(modifier = Modifier.padding(paddingValues))
        } else {
            BookmarkGrid(
                images = bookmarks,
                onImageClick = onNavigateToDetail,
                contentPadding = paddingValues
            )
        }
    }
}

@Composable
internal fun BookmarkGrid(
    images: List<ImageModel>,
    onImageClick: (String) -> Unit,
    contentPadding: PaddingValues
) {
    // 저장된 이미지는 비율이 제각각이어도 정방형(Square) 그리드로 깔끔하게 보여주는 경우가 많습니다.
    LazyVerticalGrid(
        columns = GridCells.Adaptive(adaptiveSizeMedium),
        contentPadding = PaddingValues(
            top = contentPadding.calculateTopPadding() + paddingLarge,
            bottom = paddingLarge,
            start = paddingLarge,
            end = paddingLarge,
        ),
        verticalArrangement = Arrangement.spacedBy(paddingMedium),
        horizontalArrangement = Arrangement.spacedBy(paddingMedium),
        modifier = Modifier.fillMaxSize()
    ) {
        items(images, key = { it.id }) { image ->
            BookmarkItem(image = image, onClick = { onImageClick(image.id) })
        }
    }
}

@Composable
fun BookmarkItem(
    image: ImageModel,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(elevationMicro)
    ) {
        Box {
            DynamicAsyncImage(
                imageUrl = image.thumbnailUrl,
                contentDescription = null,
            )

//            AsyncImage(
//                model = ImageRequest.Builder(LocalContext.current)
//                    .data(image.thumbnailUrl)
//                    .crossfade(true)
//                    .build(),
//                contentDescription = null,
//                contentScale = ContentScale.Crop,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .aspectRatio(1f) // 1:1 정방형 비율
//            )

        }
    }
}

