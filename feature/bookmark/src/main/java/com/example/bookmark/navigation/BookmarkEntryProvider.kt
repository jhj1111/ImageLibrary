package com.example.bookmark.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey

fun EntryProviderScope<NavKey>.bookmarkEntry() {
    entry<BookmarkNavKey> {
        // ToDo BookmarkScreen()
    }
}