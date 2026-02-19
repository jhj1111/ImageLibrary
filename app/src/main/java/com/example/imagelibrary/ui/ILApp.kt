package com.example.imagelibrary.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.article.navigation.ArticleNavKey
import com.example.article.navigation.articleEntry
import com.example.bookmark.navigation.bookmarkEntry
import com.example.designsystem.component.navigation.ILNavigationSuiteScaffold
import com.example.designsystem.component.navigation.ILTopAppbar
import com.example.home.navigation.HomeNavKey
import com.example.home.navigation.homeEntry
import com.example.imagelibrary.R
import com.example.imagelibrary.navigation.TOP_LEVEL_NAV_ITEMS
import com.example.search.navigation.searchEntry

val LocalSnackbarHostState = compositionLocalOf<SnackbarHostState> {
    error("No SnackbarHostState provided")
}

@Composable
fun ILApp(
    modifier: Modifier = Modifier,
    appState: ILAppState,
    windowAdaptiveInfo: WindowAdaptiveInfo = currentWindowAdaptiveInfo(),
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val offlineMessage = stringResource(R.string.app_offline_message)
    val isOffline by appState.isOffline.collectAsStateWithLifecycle()

    LaunchedEffect(isOffline) {
        if (isOffline) {
            snackbarHostState.showSnackbar(
                message = offlineMessage,
                withDismissAction = true,
                duration = SnackbarDuration.Indefinite
            )
        }
    }

    CompositionLocalProvider(LocalSnackbarHostState provides snackbarHostState) {
        ILApp(
            modifier = modifier,
            appState = appState,
            onTopBarActionClick = { },
            windowAdaptiveInfo = windowAdaptiveInfo
        )
    }

}

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
internal fun ILApp(
    modifier: Modifier,
    appState: ILAppState,
    onTopBarActionClick: () -> Unit,
    windowAdaptiveInfo: WindowAdaptiveInfo,
) {
    val snackbarHostState = LocalSnackbarHostState.current
    // Screen 진입점
    val currentNavKey = rememberSaveable { mutableStateListOf<NavKey>(HomeNavKey) }

    ILNavigationSuiteScaffold(
        modifier = modifier,
        navigationSuiteItems = {
            TOP_LEVEL_NAV_ITEMS.forEach { (navKey, navItem) ->
                item(
                    selected = navKey == currentNavKey.lastOrNull(),
                    onClick = {
                        currentNavKey.takeIf { it.lastOrNull() != navKey }?.add(navKey)
                    },
                    unselectedIcon = {
                        Icon(
                            imageVector = navItem.unselectedIcon,
                            contentDescription = null,
                        )
                    },
                    selectedIcon = {
                        Icon(
                            imageVector = navItem.selectedIcon,
                            contentDescription = null,
                        )
                    },
                    label = { Text(text = stringResource(navItem.iconTextId)) },
                )
            }
        },
        windowAdaptiveInfo = windowAdaptiveInfo,
    ) {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .consumeWindowInsets(paddingValues)
                    .windowInsetsPadding(
                        WindowInsets.safeDrawing.only(
                            WindowInsetsSides.Horizontal + WindowInsetsSides.Top
                        )
                    ),
            ) {
                var shouldShowTopAppBar = false

                if (TOP_LEVEL_NAV_ITEMS.get(currentNavKey.lastOrNull()) != null) {
                    shouldShowTopAppBar = true
                    ILTopAppbar(
                        titleRes = TOP_LEVEL_NAV_ITEMS[currentNavKey.lastOrNull()]?.titleTextId ?: -1
                    )

                }

                Box(
                    modifier = Modifier.consumeWindowInsets(
                        if (shouldShowTopAppBar) {
                            WindowInsets.safeDrawing.only(WindowInsetsSides.Top)
                        } else {
                            WindowInsets(0, 0, 0, 0)
                        },
                    ),
                ) {
                    val listDetailStrategy = rememberListDetailSceneStrategy<NavKey>()

                    val entryProvider = entryProvider {
                        homeEntry(
                            onNavigateToDetail = { id -> currentNavKey.add(ArticleNavKey(id)) },
                            onNavigateToSearch = { /* TODO */ }
                        )
                        searchEntry(
                            onNavigateToDetail = { id -> currentNavKey.add(ArticleNavKey(id)) },
                        )
                        bookmarkEntry(
                            onNavigateToDetail = { id -> currentNavKey.add(ArticleNavKey(id)) },
                        )
                        articleEntry(
                            onNavigateUp = { currentNavKey.removeLastOrNull() }
                        )
                    }

                    val decorators = listOf(
                        rememberSaveableStateHolderNavEntryDecorator<NavKey>(),
                        rememberViewModelStoreNavEntryDecorator<NavKey>(),
                    )

                    NavDisplay(
                        backStack = currentNavKey,
                        onBack = { currentNavKey.removeLastOrNull() },
                        entryProvider = entryProvider,
                        sceneStrategy = listDetailStrategy,
                        entryDecorators = decorators,
                    )
                }
            }
        }
    }
}