package com.example.bookmark.ui.screen

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.bookmark.ui.BookmarkViewModel
import com.example.designsystem.component.EmptyResultScreen
import com.example.ui.component.PhotoGrid

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookmarkScreen(
    viewModel: BookmarkViewModel = hiltViewModel(),
    onNavigateToDetail: (String) -> Unit
) {
    val bookmarks by viewModel.bookmarks.collectAsState()

    if (bookmarks.isEmpty()) {
        EmptyResultScreen()
    } else {
        PhotoGrid(
            images = bookmarks,
            onImageClick = onNavigateToDetail,
        )
    }

}