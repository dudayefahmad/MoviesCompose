package com.ahmaddudayef.moviescompose.domain.repository

import com.ahmaddudayef.moviescompose.domain.Result
import com.ahmaddudayef.moviescompose.domain.model.DetailMovie
import com.ahmaddudayef.moviescompose.domain.model.Genre
import com.ahmaddudayef.moviescompose.domain.model.Movie
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    suspend fun getMoviesPaging(genreId: Int? = null): Flow<PagingData<Movie>>
    suspend fun getDetailMovie(id: Long): Flow<Result<DetailMovie>>
    suspend fun getMovieGenres(): Flow<Result<List<Genre>>>
}