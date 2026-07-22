package com.ahmaddudayef.moviescompose.data.api

import com.ahmaddudayef.moviescompose.data.dto.DetailMovieResponse
import com.ahmaddudayef.moviescompose.data.dto.DetailTvShowResponse
import com.ahmaddudayef.moviescompose.data.dto.GenreResponse
import com.ahmaddudayef.moviescompose.data.dto.MovieResponse
import com.ahmaddudayef.moviescompose.data.dto.TvShowResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TmdbApiService {

    @GET("discover/movie")
    suspend fun getMovies(
        @Query("with_genres") genreId: Int? = null,
        @Query("page") page: Int
    ): MovieResponse

    @GET("movie/{movie_id}")
    suspend fun getDetailMovie(@Path("movie_id") movieId: Long): DetailMovieResponse

    @GET("discover/tv")
    suspend fun getTvShows(
        @Query("with_genres") genreId: Int? = null,
        @Query("page") page: Int
    ): TvShowResponse

    @GET("tv/{series_id}")
    suspend fun getDetailTvShow(@Path("series_id") seriesId: Long): DetailTvShowResponse

    @GET("genre/movie/list")
    suspend fun getMovieGenres(): GenreResponse

    @GET("genre/tv/list")
    suspend fun getTvShowGenres(): GenreResponse

}