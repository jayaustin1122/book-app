package com.projects.bookapp.data.repository.dto

import com.projects.bookapp.domain.model.Paper

data class PaperDto(
    val id: String,
    val labels: List<String>,
    val partId: String,
    val sortId: String,
    val title: String,
    val video: Video
)


fun PaperDto.toPaper(): Paper {
    return Paper(
        id = id,
        labels = labels,
        partId = partId,
        sortId = sortId,
        title = title,
        video = video
    )
}