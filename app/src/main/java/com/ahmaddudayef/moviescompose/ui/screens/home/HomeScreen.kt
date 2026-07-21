package com.ahmaddudayef.moviescompose.ui.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.ahmaddudayef.moviescompose.R
import com.ahmaddudayef.moviescompose.data.Constants
import com.ahmaddudayef.moviescompose.domain.model.Genre
import com.ahmaddudayef.moviescompose.domain.model.Movie
import com.ahmaddudayef.moviescompose.domain.model.TvShow
import com.ahmaddudayef.moviescompose.ui.common.UiState
import com.ahmaddudayef.moviescompose.ui.components.ErrorScreen
import com.ahmaddudayef.moviescompose.utils.ContentType

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
    navigateToDetail: (Long, String) -> Unit,
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf(
        stringResource(R.string.movie_tab_title),
        stringResource(R.string.tv_show_tab_title)
    )

    Column(modifier = modifier.fillMaxWidth()) {
        TabRow(
            selectedTabIndex = selectedTab,
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    text = { Text(title) },
                    selected = selectedTab == index,
                    onClick = { selectedTab = index }
                )
            }
        }
        when (selectedTab) {
            0 -> MovieContentScreen(viewModel, navigateToDetail)
            1 -> TvShowContentScreen(viewModel, navigateToDetail)
        }
    }
}

@Composable
fun MovieContentScreen(
    viewModel: HomeViewModel,
    navigateToDetail: (Long, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val movieState by viewModel.movieState.collectAsStateWithLifecycle()
    val genreState by viewModel.movieGenreState.collectAsStateWithLifecycle()
    var selectedGenreId by remember { mutableStateOf<Int?>(null) }

    Column(modifier = modifier.fillMaxSize()) {
        when (genreState) {
            is UiState.Success -> {
                GenreList(
                    genres = (genreState as UiState.Success<List<Genre>>).data,
                    selectedGenreId = selectedGenreId,
                    onGenreSelected = { genreId ->
                        selectedGenreId = genreId
                        viewModel.fetchMovies(genreId)
                    }
                )
            }

            else -> {}
        }

        when (movieState) {
            is UiState.Loading -> {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                ) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Success -> {
                MovieContent(
                    (movieState as UiState.Success<List<Movie>>).data,
                    modifier = Modifier.weight(1f),
                    navigateToDetail,
                )
            }

            is UiState.Error -> {
                ErrorScreen(
                    errorMessage = (movieState as UiState.Error).errorMessage,
                    onRetry = { viewModel.fetchMovies(selectedGenreId) },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
fun GenreList(
    genres: List<Genre>,
    selectedGenreId: Int?,
    onGenreSelected: (Int?) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        item {
            AssistChip(
                onClick = { onGenreSelected(null) },
                label = { Text("All") },
                colors = if (selectedGenreId == null) {
                    AssistChipDefaults.assistChipColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                } else {
                    AssistChipDefaults.assistChipColors()
                }
            )
        }
        items(genres) { genre ->
            AssistChip(
                onClick = { onGenreSelected(genre.id) },
                label = { Text(genre.name) },
                colors = if (selectedGenreId == genre.id) {
                    AssistChipDefaults.assistChipColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                } else {
                    AssistChipDefaults.assistChipColors()
                }
            )
        }
    }
}

@Composable
fun TvShowContentScreen(
    viewModel: HomeViewModel,
    navigateToDetail: (Long, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val tvShowState by viewModel.tvShowState.collectAsStateWithLifecycle()
    val genreState by viewModel.tvShowGenreState.collectAsStateWithLifecycle()
    var selectedGenreId by remember { mutableStateOf<Int?>(null) }

    Column(modifier = modifier.fillMaxSize()) {
        when (genreState) {
            is UiState.Success -> {
                GenreList(
                    genres = (genreState as UiState.Success<List<Genre>>).data,
                    selectedGenreId = selectedGenreId,
                    onGenreSelected = { genreId ->
                        selectedGenreId = genreId
                        viewModel.fetchTvShows(genreId)
                    }
                )
            }

            else -> {}
        }

        when (tvShowState) {
            is UiState.Loading -> {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                ) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Success -> {
                TvShowContent(
                    (tvShowState as UiState.Success<List<TvShow>>).data,
                    modifier = Modifier.weight(1f),
                    navigateToDetail,
                )
            }

            is UiState.Error -> {
                ErrorScreen(
                    errorMessage = (tvShowState as UiState.Error).errorMessage,
                    onRetry = { viewModel.fetchTvShows(selectedGenreId) },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
private fun MovieContent(
    listMovie: List<Movie>,
    modifier: Modifier = Modifier,
    navigateToDetail: (Long, String) -> Unit,
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier.testTag("MovieList")
    ) {
        itemsIndexed((listMovie)) { _, movie ->
            MovieItem(
                title = movie.title,
                rating = movie.rating.toString(),
                posterUrl = movie.posterUrl,
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 8.dp)
                    .clickable {
                        navigateToDetail(movie.id.toLong(), ContentType.MOVIE)
                    }
            )
        }
    }
}

@Composable
private fun TvShowContent(
    listTvShow: List<TvShow>,
    modifier: Modifier = Modifier,
    navigateToDetail: (Long, String) -> Unit,
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier.testTag("MovieList")
    ) {
        itemsIndexed((listTvShow)) { _, tvShow ->
            MovieItem(
                title = tvShow.title,
                rating = tvShow.rating.toString(),
                posterUrl = tvShow.posterUrl,
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 8.dp)
                    .clickable {
                        navigateToDetail(tvShow.id.toLong(), ContentType.TV_SHOW)
                    }
            )
        }
    }
}

@Composable
fun MovieItem(
    title: String,
    rating: String,
    posterUrl: String,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_medium))
                .sizeIn(minHeight = 72.dp)
        ) {
            Column(modifier = modifier.weight(1f)) {
                Text(
                    text = title, style = MaterialTheme.typography.displaySmall
                )
                Text(
                    text = "Rating: $rating",
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(8.dp))
            ) {
                AsyncImage(
                    model = "${Constants.TMDB_IMAGE_URL}${posterUrl}",
                    contentDescription = null,
                    contentScale = ContentScale.FillWidth,
                )
            }
        }
    }
}