package com.example.bookmark.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.bookmark.ui.screen.BookmarkScreen

fun EntryProviderScope<NavKey>.bookmarkEntry(
    onNavigateToDetail: (String) -> Unit,
) {
    entry<BookmarkNavKey> {
        BookmarkScreen(
            onNavigateToDetail = onNavigateToDetail,
        )
    }
}