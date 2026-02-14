package com.example.common.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.common.model.UiIntent
import com.example.common.model.UiSideEffect
import com.example.common.model.UiState
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<S : UiState, I : UiIntent, E : UiSideEffect>(
    initialState: S
) : ViewModel() {

    private val _uiState = MutableStateFlow(initialState)
    val uiState: StateFlow<S> = _uiState.asStateFlow()

    private val _effect = Channel<E>()
    val effect = _effect.receiveAsFlow()

    // Intent 처리 진입점
    abstract fun handleIntent(intent: I)

    // 상태 업데이트용 헬퍼
    protected fun setState(reduce: S.() -> S) {
        _uiState.update(reduce)
    }

    // 효과 발생용 헬퍼
    protected fun setEffect(builder: () -> E) {
        viewModelScope.launch {
            _effect.send(builder())
        }
    }
}