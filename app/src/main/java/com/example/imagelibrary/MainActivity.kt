package com.example.imagelibrary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.designsystem.theme.ImageLibraryTheme
import com.example.home.ui.HomeViewModel
import com.example.home.ui.screen.HomeRoute
import com.example.home.ui.screen.HomeScreen
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.HiltAndroidApp

@AndroidEntryPoint
//@HiltAndroidApp
class MainActivity : ComponentActivity() {
    private val homeViewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ImageLibraryTheme {
                HomeRoute(
                    viewModel = homeViewModel,
                    onNavigateToDetail = { imageId -> },
                    onNavigateToSearch = { }
                )
            }
        }
    }
}