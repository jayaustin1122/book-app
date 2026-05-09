package com.projects.bookapp.presentation.listsceen

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.projects.bookapp.common.Resource
import com.projects.bookapp.domain.usecase.GetPaperUseCase
import androidx.compose.runtime.State
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class ListViewModel @Inject constructor(
    private val getPaperUseCase: GetPaperUseCase
) : ViewModel() {

    private val _state = mutableStateOf(PaperListState())
    val state : State<PaperListState> = _state

    init {
        getPapers()
    }

    private fun getPapers() {
        getPaperUseCase().onEach{ result ->
            when (result) {
                is Resource.Success -> {
                    _state.value = PaperListState(papers = result.data ?: emptyList())
                }
                is Resource.Error -> {
                    _state.value = PaperListState(
                        error = result.message ?: "An unexpected error occured"
                    )
                }
                is Resource.Loading -> {
                    _state.value = PaperListState(isLoading = true)
                }
            }
        }.launchIn(viewModelScope)
    }
}