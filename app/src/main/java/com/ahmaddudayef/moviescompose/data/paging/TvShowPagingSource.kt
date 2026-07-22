package com.ahmaddudayef.moviescompose.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ahmaddudayef.moviescompose.data.api.TmdbApiService
import com.ahmaddudayef.moviescompose.data.dto.toListTvShow
import com.ahmaddudayef.moviescompose.domain.model.TvShow

class TvShowPagingSource(
    private val apiService: TmdbApiService,
    private val genreId: Int? = null
) : PagingSource<Int, TvShow>() {

    override fun getRefreshKey(state: PagingState<Int, TvShow>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, TvShow> {
        return try {
            val position = params.key ?: 1
            val response = apiService.getTvShows(genreId = genreId, page = position)
            val tvShows = response.tvShowDtos.toListTvShow()

            LoadResult.Page(
                data = tvShows,
                prevKey = if (position == 1) null else position - 1,
                nextKey = if (tvShows.isEmpty()) null else position + 1
            )
        } catch (exception: Exception) {
            LoadResult.Error(exception)
        }
    }
}
