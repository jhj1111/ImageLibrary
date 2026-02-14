package com.example.home.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.designsystem.theme.ImageLibraryTheme

@Composable
fun PhotoItemPlaceholder() {
    Box(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .height(200.dp) // 임의의 높이
            .clip(RoundedCornerShape(12.dp))
            .background(Color.Companion.LightGray)
    )
}

@Preview(showBackground = true)
@Composable
fun PhotoItemPlaceholderPreview() {
    ImageLibraryTheme {
        PhotoItemPlaceholder()
    }
}