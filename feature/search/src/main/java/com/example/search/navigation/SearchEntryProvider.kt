package com.example.search.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.search.ui.screen.SearchScreen

fun EntryProviderScope<NavKey>.searchEntry(
    onNavigateToDetail: (String) -> Unit,
) {
    entry<SearchNavKey> {
        SearchScreen(
            onNavigateToDetail = onNavigateToDetail,
        )
    }
}