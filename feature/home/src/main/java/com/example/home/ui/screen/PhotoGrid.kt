package com.example.home.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemContentType
import androidx.paging.compose.itemKey
import com.example.designsystem.component.ErrorFooter
import com.example.model.ImageModel

// -----------------------------------------------------------------------------
// 3. Staggered Grid (핵심 UI)
// -----------------------------------------------------------------------------
@Composable
fun PhotoGrid(
    pagedImages: LazyPagingItems<ImageModel>,
    onImageClick: (String) -> Unit
) {
    val listState = rememberLazyStaggeredGridState()

    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Adaptive(150.dp), // 반응형 컬럼
        state = listState,
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalItemSpacing = 12.dp,
        modifier = Modifier.Companion.fillMaxSize()
    ) {
        // Paging Items
        items(
            count = pagedImages.itemCount,
            key = pagedImages.itemKey { it.id }, // 성능 최적화: 고유 Key 제공
            contentType = pagedImages.itemContentType { "photo" }
        ) { index ->
            val image = pagedImages[index]
            if (image != null) {
                PhotoItem(
                    image = image,
                    onClick = { onImageClick(image.id) }
                )
            } else {
                // Placeholder (데이터가 아직 null일 때)
                PhotoItemPlaceholder()
            }
        }

        // Footer Loading / Error (무한 스크롤 하단)
        item(span = StaggeredGridItemSpan.Companion.FullLine) {
            if (pagedImages.loadState.append is LoadState.Loading) {
                Box(
                    modifier = Modifier.Companion
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Companion.Center
                ) {
                    CircularProgressIndicator(modifier = Modifier.Companion.size(24.dp))
                }
            } else if (pagedImages.loadState.append is LoadState.Error) {
                ErrorFooter(onRetry = { pagedImages.retry() })
            }
        }
    }
}

//@Preview(showBackground = true)
//@Composable
//fun PhotoGridPreview() {
//    MaterialTheme {
//        PhotoGrid(
//            pagedImages = LazyPagingItems(listOf(ImageModel.SAMPLE)),
//            onImageClick = {}
//    }
//}