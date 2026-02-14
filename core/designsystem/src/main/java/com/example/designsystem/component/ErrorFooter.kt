package com.example.designsystem.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.theme.paddingLarge

@Composable
fun ErrorFooter(onRetry: () -> Unit) {
    Column(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .padding(paddingLarge),
        horizontalAlignment = Alignment.Companion.CenterHorizontally
    ) {
        Text(text = "Failed to load more.", style = MaterialTheme.typography.labelMedium)
        Button(onClick = onRetry, modifier = Modifier.Companion.wrapContentWidth()) {
            Text("Retry")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ErrorFooterPreview() {
    ErrorFooter(onRetry = {})
}