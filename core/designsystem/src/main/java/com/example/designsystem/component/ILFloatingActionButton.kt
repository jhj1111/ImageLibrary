package com.example.designsystem.component

import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.icons.ILIcons
import com.example.designsystem.theme.ILTheme

@Composable
fun ILFloatingActionButton(
    onClick: () -> Unit,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    contentColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    content: @Composable () -> Unit,
) {
    FloatingActionButton(
        onClick = onClick,
        containerColor = containerColor,
        contentColor = contentColor,
    ) {
        content()
    }
}

@Preview(showBackground = true)
@Composable
fun ILFloatingActionButtonPreview() {
    ILTheme {
        ILFloatingActionButton(
            onClick = {},
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        ) {
            Icon(
                imageVector = ILIcons.Bookmark,
                contentDescription = "Bookmark"
            )
        }
    }
}