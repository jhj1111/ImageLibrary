package com.example.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.component.DynamicAsyncImage
import com.example.designsystem.component.ILIconToggleButton
import com.example.designsystem.config.SAMPLE_PLACEHOLDER_URL
import com.example.designsystem.icons.ILIcons
import com.example.designsystem.theme.ILTheme
import com.example.designsystem.theme.elevationMicro
import com.example.designsystem.theme.paddingLarge
import com.example.designsystem.theme.paddingMedium
import com.example.designsystem.theme.paddingSmall
import com.example.model.ImageModel

// -----------------------------------------------------------------------------
// 4. Individual Item (Coil Image)
// -----------------------------------------------------------------------------
@Composable
fun PhotoItem(
    image: ImageModel,
    onClick: () -> Unit,
    onBookmarkClick: ((Boolean) -> Unit)? = null,
    bookmarkChecked: Boolean = false,
) {
    Card(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = elevationMicro),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        DynamicAsyncImage(
            imageUrl = image.thumbnailUrl,
            contentDescription = image.description,
            aspectRatio = image.aspectRatio,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // 간단한 작가 이름 오버레이 (선택 사항)
            Text(
                text = image.authorName,
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(paddingSmall)
            )
            onBookmarkClick?.let {
                ILIconToggleButton(
                    checked = bookmarkChecked,
                    onCheckedChange = onBookmarkClick,
                    icon = { Icon(
                        imageVector = ILIcons.BookmarkBorder,
                        contentDescription = null,
                    )
                    },
                    checkedIcon = {
                        Icon(
                            imageVector = ILIcons.Bookmark,
                            contentDescription = null,
                        )
                    },
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun PhotoItemPreview() {
    ILTheme {
        PhotoItem(
            image = ImageModel.SAMPLE.copy(thumbnailUrl = SAMPLE_PLACEHOLDER_URL),
            onClick = {},
            onBookmarkClick = {},
            bookmarkChecked = true,
        )
    }
}