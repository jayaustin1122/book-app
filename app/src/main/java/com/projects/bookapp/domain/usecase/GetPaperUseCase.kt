package com.projects.bookapp.domain.usecase

import android.os.Build
import androidx.annotation.RequiresExtension
import com.projects.bookapp.common.Resource
import com.projects.bookapp.data.repository.dto.toPaper
import com.projects.bookapp.domain.model.Paper
import com.projects.bookapp.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetPaperUseCase @Inject constructor(
    private val repository: BookRepository
) {
     operator fun invoke(): Flow<Resource<List<Paper>>> = flow {
        try {
            emit(Resource.Loading<List<Paper>>())
            val papers = repository.getPapers().map { it.toPaper() }
            emit(Resource.Success<List<Paper>>(papers))
        } catch (e: HttpException) {
            emit(Resource.Error<List<Paper>>(e.localizedMessage ?: "An unexpected error occured"))
        } catch (e: IOException) {
            emit(Resource.Error<List<Paper>>("Couldn't reach server. Check your internet connection."))
        }
    }
}