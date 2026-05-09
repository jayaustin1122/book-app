package com.projects.bookapp.di

import com.projects.bookapp.common.Constants
import com.projects.bookapp.data.remote.BooksApi
import com.projects.bookapp.data.repository.BookRepositoryImpl
import com.projects.bookapp.domain.repository.BookRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePapersApi() : BooksApi {
        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BooksApi::class.java)
    }

    @Provides
    @Singleton
    fun provideBookRepository (api: BooksApi) : BookRepository {
        return BookRepositoryImpl(api)
    }
}