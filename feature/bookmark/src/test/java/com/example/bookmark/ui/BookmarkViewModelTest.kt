package com.example.bookmark.ui

import com.example.testing.data.sampleImageModels
import com.example.testing.repository.TestBookmarkRepository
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
class BookmarkViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val bookmarkRepository = TestBookmarkRepository()
    private lateinit var viewModel: BookmarkViewModel

    @Before
    fun setup() {
        viewModel = BookmarkViewModel(bookmarkRepository)
    }

    @Test
    fun `bookmarks are loaded correctly`() = runTest {
        val testBookmarks = sampleImageModels.take(2)
        bookmarkRepository.sendBookmarks(testBookmarks)

        // Collect the stateIn flow
        val results = mutableListOf<List<com.example.model.ImageModel>>()
        val job = launch(UnconfinedTestDispatcher()) {
            viewModel.bookmarks.collect { results.add(it) }
        }

        assertEquals(testBookmarks, viewModel.bookmarks.value)
        
        job.cancel()
    }
}
