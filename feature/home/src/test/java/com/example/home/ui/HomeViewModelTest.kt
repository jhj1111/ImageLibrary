package com.example.home.ui

import com.example.domain.usecase.GetImagesUseCase
import com.example.home.model.HomeIntent
import com.example.home.model.HomeSideEffect
import com.example.testing.repository.TestImageRepository
import com.example.testing.util.MainDispatcherRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val imageRepository = TestImageRepository()
    private val getImagesUseCase = GetImagesUseCase(imageRepository)
    
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setup() {
        viewModel = HomeViewModel(getImagesUseCase)
    }

    @Test
    fun `initial state is correct`() = runTest {
        assertEquals(false, viewModel.uiState.value.isLoading)
    }

    @Test
    fun `handle OnImageClicked intent sets NavigateToDetail side effect`() = runTest {
        val imageId = "test_image_id"
        
        // Collect side effects in a separate coroutine
        val sideEffects = mutableListOf<HomeSideEffect>()
        val job = launch(UnconfinedTestDispatcher()) {
            viewModel.effect.collect { sideEffects.add(it) }
        }

        viewModel.handleIntent(HomeIntent.OnImageClicked(imageId))

        assertEquals(1, sideEffects.size)
        assertEquals(HomeSideEffect.NavigateToDetail(imageId), sideEffects[0])

        job.cancel()
    }

    @Test
    fun `handle OnSearchClicked intent sets NavigateToSearch side effect`() = runTest {
        val sideEffects = mutableListOf<HomeSideEffect>()
        val job = launch(UnconfinedTestDispatcher()) {
            viewModel.effect.collect { sideEffects.add(it) }
        }

        viewModel.handleIntent(HomeIntent.OnSearchClicked)

        assertEquals(1, sideEffects.size)
        assertEquals(HomeSideEffect.NavigateToSearch, sideEffects[0])

        job.cancel()
    }
}
