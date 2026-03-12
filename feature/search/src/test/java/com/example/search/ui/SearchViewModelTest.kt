package com.example.search.ui

import com.example.domain.usecase.SearchImagesUseCase
import com.example.search.model.SearchIntent
import com.example.search.model.SearchSideEffect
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
class SearchViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val imageRepository = TestImageRepository()
    private val searchImagesUseCase = SearchImagesUseCase(imageRepository)
    
    private lateinit var viewModel: SearchViewModel

    @Before
    fun setup() {
        viewModel = SearchViewModel(searchImagesUseCase)
    }

    @Test
    fun `initial state is correct`() = runTest {
        assertEquals("", viewModel.uiState.value.query)
    }

    @Test
    fun `handle OnQueryChanged updates query in uiState`() = runTest {
        val newQuery = "cats"
        viewModel.handleIntent(SearchIntent.OnQueryChanged(newQuery))
        assertEquals(newQuery, viewModel.uiState.value.query)
    }

    @Test
    fun `handle OnImageClicked intent sets NavigateToDetail side effect`() = runTest {
        val imageId = "test_image_id"
        
        // Collect side effects in a separate coroutine
        val sideEffects = mutableListOf<SearchSideEffect>()
        val job = launch(UnconfinedTestDispatcher()) {
            viewModel.effect.collect { sideEffects.add(it) }
        }

        viewModel.handleIntent(SearchIntent.OnImageClicked(imageId))

        assertEquals(1, sideEffects.size)
        assertEquals(SearchSideEffect.NavigateToDetail(imageId), sideEffects[0])

        job.cancel()
    }
}
