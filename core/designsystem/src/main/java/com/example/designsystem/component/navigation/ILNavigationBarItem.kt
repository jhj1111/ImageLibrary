package com.example.designsystem.component.navigation

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.theme.ImageLibraryTheme

@Composable
fun RowScope.ILNavigationBarItem(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    alwaysShowLabel: Boolean = true,
    icon: @Composable () -> Unit,
    selectedIcon: @Composable () -> Unit = icon,
    label: @Composable (() -> Unit)? = null,
) {
    NavigationBarItem(
        selected = selected,
        onClick = onClick,
        icon = if (selected) selectedIcon else icon,
        modifier = modifier,
        enabled = enabled,
        label = label,
        alwaysShowLabel = alwaysShowLabel,
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = ImageLibraryNavigationDefaults.navigationSelectedItemColor(),
            unselectedIconColor = ImageLibraryNavigationDefaults.navigationContentColor(),
            selectedTextColor = ImageLibraryNavigationDefaults.navigationSelectedItemColor(),
            unselectedTextColor = ImageLibraryNavigationDefaults.navigationContentColor(),
            indicatorColor = ImageLibraryNavigationDefaults.navigationIndicatorColor(),
        ),
    )
}