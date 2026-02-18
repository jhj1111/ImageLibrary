package com.example.bookmark.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.repsitory.BookmarkRepository
import com.example.model.ImageModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class BookmarkViewModel @Inject constructor(
     bookmarkRepository: BookmarkRepository,
) : ViewModel() {

    // 임시 StateFlow (Repository 연결 전)
//    private val _bookmarks = MutableStateFlow<List<ImageModel>>(emptyList())
    val bookmarks: StateFlow<List<ImageModel>> = bookmarkRepository.getBookmarks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )
}