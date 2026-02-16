package com.example.home.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.home.ui.screen.HomeScreen

fun EntryProviderScope<NavKey>.homeEntry() {
    entry<HomeNavKey> {
        HomeScreen(
            onNavigateToDetail = {},
            onNavigateToSearch = {},
        )
    }
}