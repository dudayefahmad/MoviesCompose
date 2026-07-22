package com.ahmaddudayef.moviescompose.di

import com.ahmaddudayef.moviescompose.domain.repository.MovieRepository
import com.ahmaddudayef.moviescompose.domain.repository.TvShowRepository
import com.ahmaddudayef.moviescompose.domain.usecase.GetDetailMovieUseCase
import com.ahmaddudayef.moviescompose.domain.usecase.GetDetailTvShowUseCase
import com.ahmaddudayef.moviescompose.domain.usecase.GetPagingMoviesUseCase
import com.ahmaddudayef.moviescompose.domain.usecase.GetPagingTvShowsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideGetMoviesUseCase(
        repository: MovieRepository
    ): GetPagingMoviesUseCase {
        return GetPagingMoviesUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetDetailMovieUseCase(
        repository: MovieRepository
    ): GetDetailMovieUseCase {
        return GetDetailMovieUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetTvShowsUseCase(
        repository: TvShowRepository
    ): GetPagingTvShowsUseCase {
        return GetPagingTvShowsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetDetailTvShowUseCase(
        repository: TvShowRepository
    ): GetDetailTvShowUseCase {
        return GetDetailTvShowUseCase(repository)
    }
}