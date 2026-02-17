package com.example.designsystem.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.R
import com.example.designsystem.theme.ILTheme

@Composable
fun EmptyResultScreen(query: String?) {
    val message =
        if (query.isNullOrBlank()) stringResource(R.string.empty_result_message)
        else stringResource(R.string.search_empty_result_message, query)

    Box(
        modifier = Modifier.Companion.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EmptyResultScreenPreview() {
    ILTheme {
        EmptyResultScreen("query")
    }
}

@Preview(showBackground = true)
@Composable
fun EmptyResultScreenPreviewNoResult() {
    ILTheme {
        EmptyResultScreen(null)
    }
}