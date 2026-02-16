package com.example.imagelibrary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.data.utils.NetworkMonitor
import com.example.designsystem.theme.ImageLibraryTheme
import com.example.home.ui.HomeViewModel
import com.example.imagelibrary.ui.ILApp
import com.example.imagelibrary.ui.rememberILAppState
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val homeViewModel: HomeViewModel by viewModels()
    @Inject
    lateinit var networkMonitor: NetworkMonitor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val appState = rememberILAppState(
                networkMonitor = networkMonitor,
            )

            ImageLibraryTheme {
                ILApp(
                    appState = appState,
                )
            }
        }
    }
}