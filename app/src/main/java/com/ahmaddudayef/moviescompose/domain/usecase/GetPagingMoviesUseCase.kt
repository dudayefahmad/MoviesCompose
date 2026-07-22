package com.ahmaddudayef.moviescompose.domain.usecase

import androidx.paging.PagingData
import com.ahmaddudayef.moviescompose.domain.model.Movie
import com.ahmaddudayef.moviescompose.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPagingMoviesUseCase @Inject constructor(
    private val movieRepository: MovieRepository
) {
    suspend operator fun invoke(genreId: Int? = null): Flow<PagingData<Movie>> {
        return movieRepository.getMoviesPaging(genreId)
    }
}
