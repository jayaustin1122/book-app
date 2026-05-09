package com.projects.bookapp.domain.model

import com.projects.bookapp.data.repository.dto.Video

data class Paper (
    val id: String,
    val labels: List<String>,
    val partId: String,
    val sortId: String,
    val title: String,
    val video: Video
)