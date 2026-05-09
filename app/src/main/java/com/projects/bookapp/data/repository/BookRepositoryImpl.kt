package com.projects.bookapp.data.repository

import com.projects.bookapp.data.remote.BooksApi
import com.projects.bookapp.data.repository.dto.PaperDto
import com.projects.bookapp.domain.repository.BookRepository
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor(
    private val api: BooksApi

) : BookRepository {
    override suspend fun getPapers(): List<PaperDto> {
        return api.getPapers().data
    }
}