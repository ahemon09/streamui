package com.ahemon.streamui.data

/** Which home-screen row a title belongs to. */
enum class Section { POPULAR, ANIME }

/**
 * One catalog entry. [hue] drives the generated gradient poster, so the UI
 * needs no image assets. Swap this model for your own legal catalog later.
 */
data class Movie(
    val id: String,
    val title: String,
    val year: Int,
    val rating: Double,
    val duration: String,
    val genres: List<String>,
    val moods: List<String>,
    val synopsis: String,
    val hue: Float,
    val section: Section
)

/** Mood categories shown on the Search screen. */
val Moods = listOf(
    "Feel-good", "Thrilling", "Cozy", "Dark", "Adventurous", "Romantic", "Funny", "Classic"
)
