package com.example.designsystem.component.navigation

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteItemColors
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.designsystem.theme.ColorTransparent

/**
 * Image Library navigation suite scaffold with item and content slots.
 * Wraps Material 3 [NavigationSuiteScaffold].
 *
 * @param modifier Modifier to be applied to the navigation suite scaffold.
 * @param navigationSuiteItems A slot to display multiple items via [ILNavigationSuiteScope].
 * @param windowAdaptiveInfo The window adaptive info.
 * @param content The app content inside the scaffold.
 */
@Composable
fun ILNavigationSuiteScaffold(
    modifier: Modifier = Modifier,
    navigationSuiteItems: ILNavigationSuiteScope.() -> Unit,
    windowAdaptiveInfo: WindowAdaptiveInfo = currentWindowAdaptiveInfo(),
    content: @Composable () -> Unit,
) {
    val navigationSuiteItemColors = NavigationSuiteItemColors(
        navigationBarItemColors = NavigationBarItemDefaults.colors(
            selectedIconColor = ImageLibraryNavigationDefaults.navigationSelectedItemColor(),
            unselectedIconColor = ImageLibraryNavigationDefaults.navigationContentColor(),
            selectedTextColor = ImageLibraryNavigationDefaults.navigationSelectedItemColor(),
            unselectedTextColor = ImageLibraryNavigationDefaults.navigationContentColor(),
            indicatorColor = ImageLibraryNavigationDefaults.navigationIndicatorColor(),
        ),
        navigationRailItemColors = NavigationRailItemDefaults.colors(
            selectedIconColor = ImageLibraryNavigationDefaults.navigationSelectedItemColor(),
            unselectedIconColor = ImageLibraryNavigationDefaults.navigationContentColor(),
            selectedTextColor = ImageLibraryNavigationDefaults.navigationSelectedItemColor(),
            unselectedTextColor = ImageLibraryNavigationDefaults.navigationContentColor(),
            indicatorColor = ImageLibraryNavigationDefaults.navigationIndicatorColor(),
        ),
        navigationDrawerItemColors = NavigationDrawerItemDefaults.colors(
            selectedIconColor = ImageLibraryNavigationDefaults.navigationSelectedItemColor(),
            unselectedIconColor = ImageLibraryNavigationDefaults.navigationContentColor(),
            selectedTextColor = ImageLibraryNavigationDefaults.navigationSelectedItemColor(),
            unselectedTextColor = ImageLibraryNavigationDefaults.navigationContentColor(),
        ),
    )

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            ILNavigationSuiteScope(
                navigationSuiteScope = this,
                navigationSuiteItemColors = navigationSuiteItemColors
            ).run(navigationSuiteItems)
        },
        containerColor = ColorTransparent,
        navigationSuiteColors = NavigationSuiteDefaults.colors(
            navigationBarContentColor = ImageLibraryNavigationDefaults.navigationContentColor(),
            navigationRailContentColor = ColorTransparent,
        ),
        modifier = modifier,
    ) {
        content()
    }
}


/**
 * A wrapper around [NavigationSuiteScope] to declare navigation items.
 */
class ILNavigationSuiteScope internal constructor(
    private val navigationSuiteScope: NavigationSuiteScope,
    private val navigationSuiteItemColors: NavigationSuiteItemColors,
) {
    fun item(
        selected: Boolean,
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
        unselectedIcon: @Composable () -> Unit,
        selectedIcon: @Composable () -> Unit = unselectedIcon,
        label: @Composable (() -> Unit)? = null,
    ) = navigationSuiteScope.item(
        selected = selected,
        onClick = onClick,
        icon = {
            if (selected) {
                selectedIcon()
            } else {
                unselectedIcon()
            }
        },
        label = label,
        colors = navigationSuiteItemColors,
        modifier = modifier,
    )
}

/**
 * Now in Android navigation default values.
 */
object ImageLibraryNavigationDefaults {
    @Composable
    fun navigationContentColor() = MaterialTheme.colorScheme.onSurfaceVariant

    @Composable
    fun navigationSelectedItemColor() = MaterialTheme.colorScheme.onPrimaryContainer

    @Composable
    fun navigationIndicatorColor() = MaterialTheme.colorScheme.primaryContainer
}