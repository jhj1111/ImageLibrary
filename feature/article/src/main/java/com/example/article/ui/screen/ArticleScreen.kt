package com.example.article.ui.screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.article.R
import com.example.designsystem.R as designsystemR
import com.example.article.model.ArticleIntent
import com.example.article.model.ArticleSideEffect
import com.example.article.model.ArticleUiState
import com.example.article.ui.ArticleViewModel
import com.example.designsystem.component.DynamicAsyncImage
import com.example.designsystem.component.ILFloatingActionButton
import com.example.designsystem.component.LoadingScreen
import com.example.designsystem.icons.ILIcons
import com.example.designsystem.theme.Black
import com.example.designsystem.theme.ColorTransparent
import com.example.designsystem.theme.ILTheme
import com.example.designsystem.theme.PurpleGrey40
import com.example.designsystem.theme.White
import com.example.designsystem.theme.alphaMico
import com.example.designsystem.theme.paddingExtraLarge
import com.example.designsystem.theme.paddingLarge
import com.example.designsystem.theme.paddingMicro
import com.example.model.ImageModel

@Composable
fun ArticleScreen(
    viewModel: ArticleViewModel = hiltViewModel(),
    onNavigateUp: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(viewModel.effect) {
        viewModel.effect.collect { effect ->
            when (effect) {
                ArticleSideEffect.NavigateBack -> onNavigateUp()
                is ArticleSideEffect.ShowToast -> {
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    ArticleScreen(
        uiState = uiState,
        onToggleBookmark = { viewModel.handleIntent(ArticleIntent.ToggleBookmark) },
        onBackClick = { viewModel.handleIntent(ArticleIntent.OnBackClicked) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ArticleScreen(
    uiState: ArticleUiState,
    onToggleBookmark: () -> Unit,
    onBackClick: () -> Unit
) {
    val image = uiState.image

    Box(modifier = Modifier.fillMaxSize().background(Black)) {
        if (uiState.isLoading) {
            LoadingScreen()
//            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else if (image != null) {
            // 1. Full Screen Image
            DynamicAsyncImage(
                imageUrl = image.imageUrl,
                contentDescription = image.description,
                contentScale = ContentScale.Fit,
            )

//            AsyncImage(
//                model = ImageRequest.Builder(LocalContext.current)
//                    .data(image.imageUrl) // High Res Image
//                    .crossfade(true)
//                    .build(),
//                contentDescription = image.description,
//                contentScale = ContentScale.Fit,
//                modifier = Modifier.fillMaxSize()
//            )

            // 2. Top Bar (Transparent)
            MediumTopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(ILIcons.Back, contentDescription = "Back", tint = White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = ColorTransparent)
            )

            // 3. Bottom Info Sheet & FAB
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(
                        color = Black.copy(alpha = alphaMico),
                        shape = RoundedCornerShape(topStart = paddingLarge, topEnd = paddingLarge)
                    )
                    .padding(paddingExtraLarge)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = image.authorName,
                            style = MaterialTheme.typography.titleLarge,
                            color = White
                        )
                        Spacer(modifier = Modifier.height(paddingMicro))
                        Text(
                            text = image.description.ifEmpty { stringResource(R.string.feature_article_no_description) },
                            style = MaterialTheme.typography.bodyMedium,
                            color = PurpleGrey40,
                            maxLines = 2
                        )
                    }

                    // Bookmark FAB
                    ILFloatingActionButton(
                        onClick = onToggleBookmark,
                    ) {
                        Icon(
                            imageVector = if (uiState.isBookmarked) ILIcons.Bookmark else ILIcons.BookmarkBorder,
                            contentDescription = "Bookmark"
                        )
                    }
                }
                Spacer(modifier = Modifier.height(paddingLarge))
            }
        } else {
            // Error State
            Text(
                text = uiState.error ?: stringResource(designsystemR.string.unknown_error),
                color = White,
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

@Preview
@Composable
fun ArticleScreenPreview() {
    ILTheme {
        ArticleScreen(
            uiState = ArticleUiState(
                isLoading = false,
                image = ImageModel.SAMPLE,
                isBookmarked = true,
                error = null
            ),
            onToggleBookmark = {},
            onBackClick = {}
        )
    }
}

@Preview
@Composable
fun ArticleScreenLoadingPreview() {
    ILTheme {
        ArticleScreen(
            uiState = ArticleUiState(isLoading = true,
                image = null,
                isBookmarked = false,
                error = null,
                ),
            onToggleBookmark = {},
            onBackClick = {}
        )
    }
}

@Preview
@Composable
fun ArticleScreenErrorPreview() {
    ILTheme {
        ArticleScreen(
            uiState = ArticleUiState(
                isLoading = false,
                image = null,
                isBookmarked = false,
                error = "Failed to load image."
            ),
            onToggleBookmark = {},
            onBackClick = {}
        )
    }
}