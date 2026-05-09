package com.projects.bookapp.data.remote

import com.projects.bookapp.data.repository.dto.PapersResponseDto
import retrofit2.http.GET

interface BooksApi {

    @GET("/papers")
    suspend fun getPapers() : PapersResponseDto
}
