package com.example.article.navigation

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.article.ui.ArticleViewModel
import com.example.article.ui.screen.ArticleScreen
import com.example.ui.LocalSnackbarHostState

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
fun EntryProviderScope<NavKey>.articleEntry(
    onNavigateUp: () -> Unit
){
    entry<ArticleNavKey>(
        metadata = ListDetailSceneStrategy.detailPane(),
    ) { key ->
        val id = key.id
        val snackbarHostState = LocalSnackbarHostState.current

        ArticleScreen(
            onNavigateUp = onNavigateUp,
            onShowSnackbar = { message, action ->
                snackbarHostState.showSnackbar(
                    message = message,
                    actionLabel = action,
                    duration = SnackbarDuration.Short,
                ) == SnackbarResult.ActionPerformed
            },
            viewModel = hiltViewModel<ArticleViewModel, ArticleViewModel.Factory>(
                key = id
            ) { factory ->
                factory.create(id)
            },
        )
    }
}