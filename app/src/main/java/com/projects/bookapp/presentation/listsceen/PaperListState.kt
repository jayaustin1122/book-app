package com.projects.bookapp.presentation.listsceen

import com.projects.bookapp.domain.model.Paper

data class PaperListState(
    val isLoading: Boolean = false,
    val papers: List<Paper> = emptyList(),
    val error: String = ""
)