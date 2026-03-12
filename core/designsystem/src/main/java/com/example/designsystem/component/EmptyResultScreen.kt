package com.example.designsystem.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.R
import com.example.designsystem.theme.ILTheme

@Composable
fun EmptyResultScreen(
    modifier: Modifier = Modifier,
    query: String? = null,
    customMessage: String? = null,
    style: TextStyle = MaterialTheme.typography.bodyLarge,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant,
) {
    val message = when {
        query.isNullOrBlank() && customMessage != null -> customMessage
        query.isNullOrBlank() -> stringResource(R.string.empty_result_message)
        else -> stringResource(R.string.search_empty_result_message, query)
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            style = style,
            color = color,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EmptyResultScreenPreview() {
    ILTheme {
        EmptyResultScreen(query = "query")
    }
}

@Preview(showBackground = true)
@Composable
fun EmptyResultScreenPreviewNoResult() {
    ILTheme {
        EmptyResultScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun EmptyResultScreenPreviewCustom() {
    ILTheme {
        EmptyResultScreen(
            customMessage = "ddd",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )
    }
}