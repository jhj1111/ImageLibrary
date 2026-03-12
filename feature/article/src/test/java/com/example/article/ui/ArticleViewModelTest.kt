package com.example.article.ui

import com.example.article.model.ArticleIntent
import com.example.article.model.ArticleSideEffect
import com.example.domain.usecase.GetImageByIdUseCase
import com.example.model.UserData
import com.example.testing.data.sampleImageModels
import com.example.testing.repository.TestBookmarkRepository
import com.example.testing.repository.TestImageRepository
import com.example.testing.repository.TestUserDataRepository
import com.example.testing.util.MainDispatcherRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class ArticleViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val bookmarkRepository = TestBookmarkRepository()
    private val imageRepository = TestImageRepository()
    private val userDataRepository = TestUserDataRepository()
    private val getImageByIdUseCase = GetImageByIdUseCase(bookmarkRepository, imageRepository)

    private lateinit var viewModel: ArticleViewModel
    private val testImageId = sampleImageModels[0].id
    private val testImage = sampleImageModels[0]

    @Before
    fun setup() {
        // Initialize data
        imageRepository.sendImageDetail(testImage)
        bookmarkRepository.sendBookmarks(emptyList())
        userDataRepository.setUserData(UserData(emptySet()))

        viewModel = ArticleViewModel(
            bookmarkRepository = bookmarkRepository,
            getImageByIdUseCase = getImageByIdUseCase,
            userDataRepository = userDataRepository,
            imageId = testImageId
        )
    }

    @Test
    fun `initial state loads image correctly`() = runTest {
        val uiState = viewModel.uiState.value
        assertEquals(testImage, uiState.image)
        assertFalse(uiState.isLoading)
        assertFalse(uiState.isBookmarked)
    }

    @Test
    fun `handle ToggleBookmark adds bookmark when not bookmarked`() = runTest {
        // Collect side effects
        val sideEffects = mutableListOf<ArticleSideEffect>()
        val job = launch(UnconfinedTestDispatcher()) {
            viewModel.effect.collect { sideEffects.add(it) }
        }

        viewModel.handleIntent(ArticleIntent.ToggleBookmark)

        // Verify state update (via flow collection in ViewModel)
        assertTrue(viewModel.uiState.value.isBookmarked)
        
        // Verify side effect
        assertEquals(1, sideEffects.size)
        assertTrue(sideEffects[0] is ArticleSideEffect.ShowSnackbar)
        assertEquals("Saved to collection", (sideEffects[0] as ArticleSideEffect.ShowSnackbar).message)

        job.cancel()
    }

    @Test
    fun `handle ToggleBookmark removes bookmark when already bookmarked`() = runTest {
        // Setup initial bookmarked state
        bookmarkRepository.sendBookmarks(listOf(testImage))
        userDataRepository.setUserData(UserData(setOf(testImageId)))
        
        // Re-init viewModel to pick up the bookmarked state or wait for flow update
        // In this case, since it's UnconfinedTestDispatcher and flows are linked, it should update.
        assertTrue(viewModel.uiState.value.isBookmarked)

        // Collect side effects
        val sideEffects = mutableListOf<ArticleSideEffect>()
        val job = launch(UnconfinedTestDispatcher()) {
            viewModel.effect.collect { sideEffects.add(it) }
        }

        viewModel.handleIntent(ArticleIntent.ToggleBookmark)

        // Verify state update
        assertFalse(viewModel.uiState.value.isBookmarked)
        
        // Verify side effect
        assertEquals(1, sideEffects.size)
        assertTrue(sideEffects[0] is ArticleSideEffect.ShowSnackbar)
        assertEquals("Bookmark removed", (sideEffects[0] as ArticleSideEffect.ShowSnackbar).message)

        job.cancel()
    }

    @Test
    fun `handle OnBackClicked sets NavigateBack side effect`() = runTest {
        val sideEffects = mutableListOf<ArticleSideEffect>()
        val job = launch(UnconfinedTestDispatcher()) {
            viewModel.effect.collect { sideEffects.add(it) }
        }

        viewModel.handleIntent(ArticleIntent.OnBackClicked)

        assertEquals(1, sideEffects.size)
        assertEquals(ArticleSideEffect.NavigateBack, sideEffects[0])

        job.cancel()
    }
}
