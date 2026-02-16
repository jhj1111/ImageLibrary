package com.example.designsystem.component.navigation

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.designsystem.theme.ImageLibraryTheme
import com.example.designsystem.theme.elevationNone

/**
 * Now in Android navigation bar with content slot. Wraps Material 3 [NavigationBar].
 *
 * @param modifier Modifier to be applied to the navigation bar.
 * @param content Destinations inside the navigation bar. This should contain multiple
 * [NavigationBarItem]s.
 */
@Composable
fun ILNavigationBar(
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    NavigationBar(
        modifier = modifier,
        contentColor = ImageLibraryNavigationDefaults.navigationContentColor(),
        tonalElevation = elevationNone,
        content = content,
    )
}

@Preview
@Composable
fun ILNavigationBarPreview() {
    val items = listOf("Home", "Search", "Bookmarks")
    val icons = listOf(Icons.Outlined.Home, Icons.Outlined.Search, Icons.Outlined.Bookmarks)

    ImageLibraryTheme {
        ILNavigationBar {
            items.forEachIndexed { index, item ->
                NavigationBarItem(
                    icon = { Icon(icons[index], contentDescription = item) },
                    label = { Text(item) },
                    selected = index == 0,
                    onClick = {}
                )
            }
        }
    }
}