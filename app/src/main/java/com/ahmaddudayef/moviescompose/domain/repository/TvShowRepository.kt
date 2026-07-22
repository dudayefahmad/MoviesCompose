package com.ahmaddudayef.moviescompose.domain.repository

import com.ahmaddudayef.moviescompose.domain.Result
import com.ahmaddudayef.moviescompose.domain.model.DetailTvShow
import com.ahmaddudayef.moviescompose.domain.model.Genre
import com.ahmaddudayef.moviescompose.domain.model.TvShow
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

interface TvShowRepository {
    suspend fun getTvShowsPaging(genreId: Int? = null): Flow<PagingData<TvShow>>
    suspend fun getDetailTvShow(id: Long): Flow<Result<DetailTvShow>>
    suspend fun getTvShowGenres(): Flow<Result<List<Genre>>>
}