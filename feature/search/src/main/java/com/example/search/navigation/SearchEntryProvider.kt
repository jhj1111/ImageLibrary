package com.example.search.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey

fun EntryProviderScope<NavKey>.searchEntry() {
    entry<SearchNavKey> {
        // ToDo SearchScreen()

    }
}