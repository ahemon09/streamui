package com.ahemon.streamui.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ahemon.streamui.data.Movie
import com.ahemon.streamui.ui.components.MovieCard
import com.ahemon.streamui.ui.components.PosterArt

@Composable
fun HomeScreen(
    featured: Movie,
    popular: List<Movie>,
    anime: List<Movie>,
    savedIds: Set<String>,
    onToggleSave: (Movie) -> Unit,
    onOpen: (Movie) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            FeaturedHeader(
                movie = featured,
                isSaved = featured.id in savedIds,
                onToggleSave = { onToggleSave(featured) },
                onOpen = { onOpen(featured) }
            )
        }
        item {
            SectionRow(
                title = "Popular movies",
                movies = popular,
                savedIds = savedIds,
                onToggleSave = onToggleSave,
                onOpen = onOpen
            )
        }
        item {
            SectionRow(
                title = "Trending anime",
                movies = anime,
                savedIds = savedIds,
                onToggleSave = onToggleSave,
                onOpen = onOpen
            )
        }
    }
}

@Composable
private fun FeaturedHeader(
    movie: Movie,
    isSaved: Boolean,
    onToggleSave: () -> Unit,
    onOpen: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable { onOpen() }
    ) {
        PosterArt(
            movie = movie,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 10f)
        )
        // Readability scrim
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, Color.Black.copy(alpha = 0.65f))
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp)
        ) {
            Text(
                text = "FEATURED",
                style = MaterialTheme.typography.labelMedium,
                color = Color.White.copy(alpha = 0.8f),
                fontWeight = FontWeight.Bold
            )
            Text(
                text = movie.title,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${movie.year} · ${movie.genres.joinToString(" · ")} · ★ ${movie.rating}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.85f)
            )
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = onOpen) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null)
                    Text(" Play")
                }
                OutlinedButton(onClick = onToggleSave) {
                    Icon(
                        imageVector = if (isSaved) Icons.Filled.Bookmark
                        else Icons.Filled.BookmarkBorder,
                        contentDescription = null,
                        tint = Color.White
                    )
                    Text(if (isSaved) " Saved" else " My List", color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun SectionRow(
    title: String,
    movies: List<Movie>,
    savedIds: Set<String>,
    onToggleSave: (Movie) -> Unit,
    onOpen: (Movie) -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(Modifier.height(12.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(movies, key = { it.id }) { movie ->
                MovieCard(
                    movie = movie,
                    isSaved = movie.id in savedIds,
                    onToggleSave = { onToggleSave(movie) },
                    onOpen = { onOpen(movie) }
                )
            }
        }
    }
}
