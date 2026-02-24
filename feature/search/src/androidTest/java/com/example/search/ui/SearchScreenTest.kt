package com.example.search.ui

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.paging.LoadState
import androidx.paging.LoadStates
import androidx.paging.PagingData
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.model.ImageModel
import com.example.search.config.SAMPLE_RECENT_SEARCHES
import com.example.search.ui.screen.SearchScreen
import com.example.testing.data.sampleImageModels
import kotlinx.coroutines.flow.flowOf
import org.junit.Rule
import org.junit.Test
import kotlin.test.assertEquals

class SearchScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun initial_state_shows_recent_searches() {
        composeTestRule.setContent {
            val pagedImages = flowOf(
                PagingData.empty<ImageModel>()
            ).collectAsLazyPagingItems()

            SearchScreen(
                query = "",
                pagedImages = pagedImages,
                onQueryChange = {},
                onSearchTriggered = {},
                onImageClick = {}
            )
        }

        // SearchBar placeholder 확인
        composeTestRule
            .onNodeWithText("검색어 입력…")
            .assertIsDisplayed()

        // 최근 검색어 섹션 타이틀 확인
        composeTestRule
            .onNodeWithText("최근 검색어")
            .assertIsDisplayed()

        // 최근 검색어 중 하나가 표시되는지 확인
        composeTestRule
            .onNodeWithText(SAMPLE_RECENT_SEARCHES[0])
            .assertIsDisplayed()
    }

    @Test
    fun typing_updates_query() {
        var capturedQuery = ""
        composeTestRule.setContent {
            val pagedImages = flowOf(
                PagingData.empty<ImageModel>()
            ).collectAsLazyPagingItems()

            SearchScreen(
                query = capturedQuery,
                pagedImages = pagedImages,
                onQueryChange = { capturedQuery = it },
                onSearchTriggered = {},
                onImageClick = {}
            )
        }

        val testInput = "Mountain"
        composeTestRule
            .onNodeWithText("검색어 입력…")
            .performTextInput(testInput)

        assertEquals(testInput, capturedQuery)
    }

    @Test
    fun results_are_displayed() {
        val testImages = sampleImageModels

        composeTestRule.setContent {
            val pagedImages = flowOf(
                PagingData.from(
                    data = testImages,
                    sourceLoadStates = LoadStates(
                        refresh = LoadState.NotLoading(false),
                        prepend = LoadState.NotLoading(false),
                        append = LoadState.NotLoading(false)
                    )
                )
            ).collectAsLazyPagingItems()

            SearchScreen(
                query = "Nature",
                pagedImages = pagedImages,
                onQueryChange = {},
                onSearchTriggered = {},
                onImageClick = {}
            )
        }

        composeTestRule.waitForIdle()

        // 첫 번째 검색 결과 이미지의 description 확인 (PhotoItem에 contentDescription 적용됨)
        // useUnmergedTree=true를 사용하는 이유는 DynamicAsyncImage 내부에 이미지가 있기 때문
        composeTestRule
            .onNodeWithText(testImages[0].authorName, useUnmergedTree = true)
            .assertIsDisplayed()
    }
}
