package com.example.imagelibrary.navigation

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.bookmark.navigation.BookmarkNavKey
import com.example.designsystem.icons.ILIcons
import com.example.search.navigation.SearchNavKey
import com.example.home.navigation.HomeNavKey
import com.example.imagelibrary.R
import com.example.bookmark.R as bookmarkR
import com.example.home.R as homeR
import com.example.search.R as searchR

/**
 * Type for the top level navigation items in the application. Contains UI information about the
 * current route that is used in the top app bar and common navigation UI.
 *
 * @param selectedIcon The icon to be displayed in the navigation UI when this destination is
 * selected.
 * @param unselectedIcon The icon to be displayed in the navigation UI when this destination is
 * not selected.
 * @param iconTextId Text that to be displayed in the navigation UI.
 * @param titleTextId Text that is displayed on the top app bar.
 */
data class TopLevelNavItem(
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    @StringRes val iconTextId: Int,
    @StringRes val titleTextId: Int,
)

val HOME = TopLevelNavItem(
    selectedIcon = ILIcons.Home,
    unselectedIcon = ILIcons.HomeBorder,
    iconTextId = homeR.string.feature_home_api_title,
    titleTextId = R.string.app_name
)

val SEARCH = TopLevelNavItem(
    selectedIcon = ILIcons.Search,
    unselectedIcon = ILIcons.SearchBorder,
    iconTextId = searchR.string.feature_search_api_title,
    titleTextId = searchR.string.feature_search_api_title
)

val BOOKMARK = TopLevelNavItem(
    selectedIcon = ILIcons.Bookmark,
    unselectedIcon = ILIcons.BookmarkBorder,
    iconTextId = bookmarkR.string.feature_bookmark_api_title,
    titleTextId = bookmarkR.string.feature_bookmark_api_title,
)

val TOP_LEVEL_NAV_ITEMS = mapOf(
    HomeNavKey to HOME,
    SearchNavKey to SEARCH,
    BookmarkNavKey to BOOKMARK,
)