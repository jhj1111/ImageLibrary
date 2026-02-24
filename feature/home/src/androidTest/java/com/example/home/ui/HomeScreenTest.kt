package com.example.home.ui

import androidx.activity.ComponentActivity
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasProgressBarRangeInfo
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.paging.LoadState
import androidx.paging.LoadStates
import androidx.paging.PagingData
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.home.ui.screen.HomeScreen
import com.example.model.ImageModel
import com.example.testing.data.sampleImageModels
import kotlinx.coroutines.flow.flowOf
import org.junit.Rule
import org.junit.Test

class HomeScreenTest {

    @get:Rule
//    val composeTestRule = createComposeRule()
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun loading_is_displayed() {
        composeTestRule.setContent {
            val pagedImages = flowOf(
                PagingData.empty<ImageModel>(
                    sourceLoadStates = LoadStates(
                        refresh = LoadState.Loading,
                        prepend = LoadState.NotLoading(false),
                        append = LoadState.NotLoading(false)
                    )
                )
            ).collectAsLazyPagingItems()

            HomeScreen(
                pagedImages = pagedImages,
                onImageClick = {},
                onSearchClick = {}
            )
        }

        // CircularProgressIndicator does not have a default content description,
        // but we can find it by its semantics (ProgressBarRangeInfo)
        composeTestRule
            .onNode(hasProgressBarRangeInfo(
                rangeInfo = ProgressBarRangeInfo.Indeterminate,
            ))
            .assertIsDisplayed()
    }

    @Test
    fun images_are_displayed() {
        val testImages = sampleImageModels

        composeTestRule.setContent {
            val pagedImages = flowOf(
                PagingData.from(
                    data = testImages,
                    sourceLoadStates = LoadStates(
                        refresh = LoadState.NotLoading(endOfPaginationReached = false),
                        prepend = LoadState.NotLoading(endOfPaginationReached = false),
                        append = LoadState.NotLoading(endOfPaginationReached = false)
                    )
                )
            ).collectAsLazyPagingItems()

            HomeScreen(
                pagedImages = pagedImages,
                onImageClick = {},
                onSearchClick = {}
            )
        }

        // Verify the first image is displayed using its description
        // Use a timeout to account for PagingData processing
        composeTestRule
            .onNodeWithContentDescription(testImages[0].description!!, useUnmergedTree = true)
            .assertIsDisplayed()

        // Verify the second image is displayed
        composeTestRule
            .onNodeWithContentDescription(testImages[1].description!!, useUnmergedTree = true)
            .assertIsDisplayed()
    }

    @Test
    fun error_is_displayed() {
        composeTestRule.setContent {
            val pagedImages = flowOf(
                PagingData.empty<ImageModel>(
                    sourceLoadStates = LoadStates(
                        refresh = LoadState.Error(Exception("Failed to load")),
                        prepend = LoadState.NotLoading(false),
                        append = LoadState.NotLoading(false)
                    )
                )
            ).collectAsLazyPagingItems()

            HomeScreen(
                pagedImages = pagedImages,
                onImageClick = {},
                onSearchClick = {}
            )
        }

        // ErrorScreen에 표시되는 텍스트 확인
        composeTestRule
            .onNodeWithText("Failed to load trends.")
            .assertIsDisplayed()
    }

    @Test
    fun image_click_calls_callback() {
        val testImages = sampleImageModels
        var capturedId: String? = null

        composeTestRule.setContent {
            val pagedImages = flowOf(
                PagingData.from(
                    data = testImages,
                    sourceLoadStates = LoadStates(
                        refresh = LoadState.NotLoading(endOfPaginationReached = false),
                        prepend = LoadState.NotLoading(endOfPaginationReached = false),
                        append = LoadState.NotLoading(endOfPaginationReached = false)
                    )
                )
            ).collectAsLazyPagingItems()

            HomeScreen(
                pagedImages = pagedImages,
                onImageClick = { id -> capturedId = id },
                onSearchClick = {}
            )
        }

        // 첫 번째 이미지 클릭 (description 이용)
        composeTestRule
            .onNodeWithContentDescription(testImages[0].description!!, useUnmergedTree = true)
            .performClick()

        // 콜백이 호출되었는지 확인
        assert(capturedId == testImages[0].id)
    }
}
