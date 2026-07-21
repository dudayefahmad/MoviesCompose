package com.ahmaddudayef.moviescompose.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ahmaddudayef.moviescompose.domain.Result
import com.ahmaddudayef.moviescompose.domain.model.Genre
import com.ahmaddudayef.moviescompose.domain.model.Movie
import com.ahmaddudayef.moviescompose.domain.model.TvShow
import com.ahmaddudayef.moviescompose.domain.usecase.GetMovieGenresUseCase
import com.ahmaddudayef.moviescompose.domain.usecase.GetMoviesUseCase
import com.ahmaddudayef.moviescompose.domain.usecase.GetTvShowGenresUseCase
import com.ahmaddudayef.moviescompose.domain.usecase.GetTvShowsUseCase
import com.ahmaddudayef.moviescompose.ui.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase,
    private val getTvShowsUseCase: GetTvShowsUseCase,
    private val getMovieGenresUseCase: GetMovieGenresUseCase,
    private val getTvShowGenresUseCase: GetTvShowGenresUseCase,
) : ViewModel() {

    private val _movieState: MutableStateFlow<UiState<List<Movie>>> =
        MutableStateFlow(UiState.Loading)
    val movieState: StateFlow<UiState<List<Movie>>> get() = _movieState

    private val _tvShowState: MutableStateFlow<UiState<List<TvShow>>> =
        MutableStateFlow(UiState.Loading)
    val tvShowState: StateFlow<UiState<List<TvShow>>> get() = _tvShowState

    private val _movieGenreState: MutableStateFlow<UiState<List<Genre>>> =
        MutableStateFlow(UiState.Loading)
    val movieGenreState: StateFlow<UiState<List<Genre>>> get() = _movieGenreState

    private val _tvShowGenreState: MutableStateFlow<UiState<List<Genre>>> =
        MutableStateFlow(UiState.Loading)
    val tvShowGenreState: StateFlow<UiState<List<Genre>>> get() = _tvShowGenreState

    init {
        fetchMovieGenres()
        fetchTvShowGenres()
        fetchMovies()
        fetchTvShows()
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

    fun fetchMovies(genreId: Int? = null) {
        viewModelScope.launch {
            _movieState.value = UiState.Loading
            getMoviesUseCase(genreId).collect { result ->
                _movieState.value = when (result) {
                    is Result.Success -> UiState.Success(result.data)
                    is Result.Error -> UiState.Error(result.exception.message.toString())
                }
            }
        }
    }

    fun fetchTvShows(genreId: Int? = null) {
        viewModelScope.launch {
            _tvShowState.value = UiState.Loading
            getTvShowsUseCase(genreId).collect { result ->
                _tvShowState.value = when (result) {
                    is Result.Success -> UiState.Success(result.data)
                    is Result.Error -> UiState.Error(result.exception.message.toString())
                }
            }
        }
    }

}