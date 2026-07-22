package com.ahmaddudayef.moviescompose.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.ahmaddudayef.moviescompose.domain.Result
import com.ahmaddudayef.moviescompose.domain.model.Genre
import com.ahmaddudayef.moviescompose.domain.model.Movie
import com.ahmaddudayef.moviescompose.domain.model.TvShow
import com.ahmaddudayef.moviescompose.domain.usecase.GetMovieGenresUseCase
import com.ahmaddudayef.moviescompose.domain.usecase.GetPagingMoviesUseCase
import com.ahmaddudayef.moviescompose.domain.usecase.GetPagingTvShowsUseCase
import com.ahmaddudayef.moviescompose.domain.usecase.GetTvShowGenresUseCase
import com.ahmaddudayef.moviescompose.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getPagingMoviesUseCase: GetPagingMoviesUseCase,
    private val getPagingTvShowsUseCase: GetPagingTvShowsUseCase,
    private val getMovieGenresUseCase: GetMovieGenresUseCase,
    private val getTvShowGenresUseCase: GetTvShowGenresUseCase,
) : ViewModel() {
    private val _movieGenreState: MutableStateFlow<UiState<List<Genre>>> =
        MutableStateFlow(UiState.Loading)
    val movieGenreState: StateFlow<UiState<List<Genre>>> get() = _movieGenreState

    private val _tvShowGenreState: MutableStateFlow<UiState<List<Genre>>> =
        MutableStateFlow(UiState.Loading)
    val tvShowGenreState: StateFlow<UiState<List<Genre>>> get() = _tvShowGenreState

    private val _selectedMovieGenreId = MutableStateFlow<Int?>(null)
    private val _selectedTvShowGenreId = MutableStateFlow<Int?>(null)

    @OptIn(ExperimentalCoroutinesApi::class)
    val moviePagingData: Flow<PagingData<Movie>> = _selectedMovieGenreId
        .flatMapLatest { genreId ->
            getPagingMoviesUseCase(genreId)
        }
        .cachedIn(viewModelScope)

    @OptIn(ExperimentalCoroutinesApi::class)
    val tvShowPagingData: Flow<PagingData<TvShow>> = _selectedTvShowGenreId
        .flatMapLatest { genreId ->
            getPagingTvShowsUseCase(genreId)
        }
        .cachedIn(viewModelScope)

    init {
        fetchMovieGenres()
        fetchTvShowGenres()
    }

    fun onMovieGenreSelected(genreId: Int?) {
        _selectedMovieGenreId.value = genreId
    }

    fun onTvShowGenreSelected(genreId: Int?) {
        _selectedTvShowGenreId.value = genreId
    }

    fun fetchMovieGenres() {
        viewModelScope.launch {
            _movieGenreState.value = UiState.Loading
            getMovieGenresUseCase().collect { result ->
                _movieGenreState.value = when (result) {
                    is Result.Success -> UiState.Success(result.data)
                    is Result.Error -> UiState.Error(result.exception.message.toString())
                }
            }
        }
    }

    fun fetchTvShowGenres() {
        viewModelScope.launch {
            _tvShowGenreState.value = UiState.Loading
            getTvShowGenresUseCase().collect { result ->
                _tvShowGenreState.value = when (result) {
                    is Result.Success -> UiState.Success(result.data)
                    is Result.Error -> UiState.Error(result.exception.message.toString())
                }
            }
        }
    }

}
