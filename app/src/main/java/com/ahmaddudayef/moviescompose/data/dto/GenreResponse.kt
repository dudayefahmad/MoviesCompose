package com.ahmaddudayef.moviescompose.data.dto

import com.ahmaddudayef.moviescompose.domain.model.Genre
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class GenreResponse(
    @Json(name = "genres")
    val genres: List<GenreDto>
) {
    @JsonClass(generateAdapter = true)
    data class GenreDto(
        @Json(name = "id")
        val id: Int,
        @Json(name = "name")
        val name: String
    )
}

fun List<GenreResponse.GenreDto>.toGenres(): List<Genre> {
    return map { it.toGenre() }
}

fun GenreResponse.GenreDto.toGenre(): Genre {
    return Genre(
        id = id,
        name = name
    )
}
