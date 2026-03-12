package com.example.imagelibrary.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.example.data.utils.NetworkMonitor
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

@Composable
fun rememberILAppState(
    networkMonitor: NetworkMonitor,
    coroutineScope: CoroutineScope = rememberCoroutineScope(),
): ILAppState {
    return remember(
        networkMonitor,
        coroutineScope
    ) {
        ILAppState(
            networkMonitor = networkMonitor,
            coroutineScope = coroutineScope,
        )
    }
}

class ILAppState(
    networkMonitor: NetworkMonitor,
    coroutineScope: CoroutineScope,
) {
    val isOffline = networkMonitor.isOnline
        .map(Boolean::not)
        .stateIn(
            scope = coroutineScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false,
        )
}