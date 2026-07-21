package com.ahmaddudayef.moviescompose.domain.usecase

import com.ahmaddudayef.moviescompose.domain.Result
import com.ahmaddudayef.moviescompose.domain.model.Genre
import com.ahmaddudayef.moviescompose.domain.repository.TvShowRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTvShowGenresUseCase @Inject constructor(private val tvShowRepository: TvShowRepository) {
    suspend operator fun invoke(): Flow<Result<List<Genre>>> {
        return tvShowRepository.getTvShowGenres()
    }
}