package com.ahmaddudayef.moviescompose.domain.usecase

import androidx.paging.PagingData
import com.ahmaddudayef.moviescompose.domain.model.TvShow
import com.ahmaddudayef.moviescompose.domain.repository.TvShowRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPagingTvShowsUseCase @Inject constructor(
    private val tvShowRepository: TvShowRepository
) {
    suspend operator fun invoke(genreId: Int? = null): Flow<PagingData<TvShow>> {
        return tvShowRepository.getTvShowsPaging(genreId)
    }
}
