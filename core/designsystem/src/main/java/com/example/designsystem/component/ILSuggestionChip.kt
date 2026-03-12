package com.example.designsystem.component

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.icons.ILIcons
import com.example.designsystem.theme.ILTheme
import com.example.designsystem.theme.elevationMicro
import com.example.designsystem.theme.elevationSmall

@Composable
fun ILSuggestionChip(
    query: String,
    icon: ImageVector? = null,
    onClick: (String) -> Unit
) {
    SuggestionChip(
        onClick = { onClick(query) },
        label = { Text(query) },
        icon = {
            icon?.let {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                )
            }
        },
        elevation = SuggestionChipDefaults.suggestionChipElevation(
            focusedElevation = elevationSmall,
            pressedElevation = elevationMicro,
        ),
        shape = MaterialTheme.shapes.small,
        colors = SuggestionChipDefaults.suggestionChipColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            labelColor = MaterialTheme.colorScheme.onSurface,
        )
    )
}

@Preview
@Composable
fun ILSuggestionChipPreview() {
    val icon = ILIcons.Tag

    ILTheme {
        ILSuggestionChip(
            query = "query",
            icon = icon,
            onClick = {}
        )
    }
}