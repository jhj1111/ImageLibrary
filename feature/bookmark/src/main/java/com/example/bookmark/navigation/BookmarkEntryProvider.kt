package com.example.bookmark.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.bookmark.ui.screen.BookmarkScreen

fun EntryProviderScope<NavKey>.bookmarkEntry() {
    entry<BookmarkNavKey> {
        BookmarkScreen(
            onNavigateToDetail = { imageId -> }
        )
    }
}