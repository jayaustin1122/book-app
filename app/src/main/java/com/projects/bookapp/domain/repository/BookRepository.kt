package com.projects.bookapp.domain.repository

import com.projects.bookapp.data.repository.dto.PaperDto

interface BookRepository {

    suspend fun getPapers(): List<PaperDto>
}