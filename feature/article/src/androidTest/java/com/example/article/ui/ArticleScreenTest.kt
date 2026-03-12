package com.example.article.ui

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.article.model.ArticleUiState
import com.example.article.ui.screen.ArticleScreen
import com.example.testing.data.sampleImageModels
import org.junit.Rule
import org.junit.Test
import kotlin.test.assertTrue

class ArticleScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun success_state_shows_image_details() {
        val testImage = sampleImageModels[0]
        val uiState = ArticleUiState(
            isLoading = false,
            image = testImage,
            isBookmarked = false
        )

        composeTestRule.setContent {
            ArticleScreen(
                uiState = uiState,
                onToggleBookmark = {},
                onBackClick = {}
            )
        }

        // 작가 이름 확인
        composeTestRule
            .onNodeWithText(testImage.authorName)
            .assertIsDisplayed()

        // 설명 확인 (DynamicAsyncImage의 contentDescription으로도 사용됨)
        composeTestRule
            .onNodeWithText(testImage.description!!)
            .assertIsDisplayed()

        // 북마크 버튼 확인
        composeTestRule
            .onNodeWithContentDescription("Bookmark")
            .assertIsDisplayed()

        // 뒤로가기 버튼 확인
        composeTestRule
            .onNodeWithContentDescription("Back")
            .assertIsDisplayed()
    }

    @Test
    fun toggle_bookmark_calls_callback() {
        val testImage = sampleImageModels[0]
        var toggleCalled = false
        val uiState = ArticleUiState(
            isLoading = false,
            image = testImage,
            isBookmarked = false
        )

        composeTestRule.setContent {
            ArticleScreen(
                uiState = uiState,
                onToggleBookmark = { toggleCalled = true },
                onBackClick = {}
            )
        }

        // 북마크 버튼 클릭
        composeTestRule
            .onNodeWithContentDescription("Bookmark")
            .performClick()

        assertTrue(toggleCalled)
    }

    @Test
    fun error_state_shows_error_message() {
        val errorMessage = "Failed to load image details."
        val uiState = ArticleUiState(
            isLoading = false,
            image = null,
            error = errorMessage
        )

        composeTestRule.setContent {
            ArticleScreen(
                uiState = uiState,
                onToggleBookmark = {},
                onBackClick = {}
            )
        }

        // 에러 메시지 확인
        composeTestRule
            .onNodeWithText(errorMessage)
            .assertIsDisplayed()
    }
}
