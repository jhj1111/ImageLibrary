package com.example.search.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.component.ILSuggestionChip
import com.example.designsystem.icons.ILIcons
import com.example.designsystem.theme.ILTheme
import com.example.designsystem.theme.paddingLarge
import com.example.designsystem.theme.paddingSmall
import com.example.search.R

@Composable
fun RecentSearches(
    searches: List<String>,
    onClick: (String) -> Unit
) {
    Column(modifier = Modifier.Companion.padding(horizontal = paddingLarge)) {
        Text(
            text = stringResource(R.string.feature_search_recent_searches),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.Companion.padding(bottom = paddingSmall)
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(paddingSmall)) {
            items(searches) { search ->
                ILSuggestionChip(query = search, icon = ILIcons.Tag, onClick = onClick)
            }
        }
    }
}

@Preview
@Composable
fun RecentSearchesPreview() {
    ILTheme {
        RecentSearches(
            searches = listOf("Minimal", "Nature", "Office", "Architecture"),
            onClick = {},
        )
    }
}