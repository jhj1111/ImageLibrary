package com.example.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.designsystem.theme.ILTheme
import com.example.designsystem.theme.elevationMicro
import com.example.designsystem.theme.paddingSmall
import com.example.model.ImageModel

// -----------------------------------------------------------------------------
// 4. Individual Item (Coil Image)
// -----------------------------------------------------------------------------
@Composable
fun PhotoItem(
    image: ImageModel,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = elevationMicro),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        // Coil AsyncImage
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(image.thumbnailUrl) // 리스트에서는 썸네일 사용 (메모리 절약)
                .crossfade(true)
                .build(),
            contentDescription = image.description,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                // 핵심: 서버에서 받은 비율대로 미리 높이를 확보하여 레이아웃 점프 방지
                .aspectRatio(image.aspectRatio.takeIf { it > 0 } ?: 1f)
        )

        // 간단한 작가 이름 오버레이 (선택 사항)
        Text(
            text = image.authorName,
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(paddingSmall)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PhotoItemPreview() {
    ILTheme {
        PhotoItem(
            image = ImageModel.SAMPLE.copy(imageUrl = "https://placehold.net/3.png"),
            onClick = {}
        )
    }
}