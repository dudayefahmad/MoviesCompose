package com.ahmaddudayef.moviescompose.data.repository

import com.ahmaddudayef.moviescompose.data.api.TmdbApiService
import com.ahmaddudayef.moviescompose.data.dto.toDetailTvShow
import com.ahmaddudayef.moviescompose.data.dto.toGenres
import com.ahmaddudayef.moviescompose.data.dto.toListTvShow
import com.ahmaddudayef.moviescompose.domain.Result
import com.ahmaddudayef.moviescompose.domain.model.DetailTvShow
import com.ahmaddudayef.moviescompose.domain.model.Genre
import com.ahmaddudayef.moviescompose.domain.model.TvShow
import com.ahmaddudayef.moviescompose.domain.repository.TvShowRepository
import com.ahmaddudayef.moviescompose.data.paging.TvShowPagingSource
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class ITvShowRepository @Inject constructor(
    private val apiService: TmdbApiService
) : TvShowRepository {

    override suspend fun getTvShowsPaging(genreId: Int?): Flow<PagingData<TvShow>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                TvShowPagingSource(apiService, genreId)
            }
        ).flow
    }

    override suspend fun getDetailTvShow(id: Long): Flow<Result<DetailTvShow>> = flow {
        try {
            val detailTvShowResponse = apiService.getDetailTvShow(id)
            emit(Result.Success(detailTvShowResponse.toDetailTvShow()))
        } catch (e: Throwable) {
            emit(Result.Error(e))
        }
    }.flowOn(Dispatchers.IO)

    override suspend fun getTvShowGenres(): Flow<Result<List<Genre>>> = flow {
        try {
            val genreResponse = apiService.getTvShowGenres()
            emit(Result.Success(genreResponse.genres.toGenres()))
        } catch (e: Throwable) {
            emit(Result.Error(e))
        }
    }.flowOn(Dispatchers.IO)
}