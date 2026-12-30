package com.ahemon.streamui.data

/**
 * Sample catalog for the UI scaffold.
 *
 * Movie entries are public-domain / open-license titles (Internet Archive
 * classics and Blender Studio open movies). Anime entries are invented
 * sample titles. Replace this file with your own legal catalog when wiring
 * up real playback.
 */
object SampleData {

    val featured = Movie(
        id = "sintel",
        title = "Sintel",
        year = 2010,
        rating = 8.4,
        duration = "15 min",
        genres = listOf("Fantasy", "Adventure"),
        moods = listOf("Adventurous", "Dark"),
        synopsis = "A young warrior crosses frozen wastelands searching for the " +
            "dragon she once rescued. Blender Studio open movie.",
        hue = 210f,
        section = Section.POPULAR
    )

    val catalog: List<Movie> = listOf(
        featured,
        Movie(
            "big-buck-bunny", "Big Buck Bunny", 2008, 8.1, "10 min",
            listOf("Animation", "Comedy"), listOf("Feel-good", "Funny"),
            "A giant rabbit takes cheerful revenge on three forest bullies. " +
                "Blender Studio open movie.",
            110f, Section.POPULAR
        ),
        Movie(
            "tears-of-steel", "Tears of Steel", 2012, 7.8, "12 min",
            listOf("Sci-Fi", "Action"), listOf("Thrilling", "Dark"),
            "Scientists in Amsterdam stage a desperate plan to stop a robot " +
                "uprising. Blender Studio open movie.",
            190f, Section.POPULAR
        ),
        Movie(
            "his-girl-friday", "His Girl Friday", 1940, 8.2, "1h 32m",
            listOf("Comedy", "Romance"), listOf("Funny", "Classic", "Romantic"),
            "A newspaper editor schemes to keep his star reporter — and ex-wife — " +
                "from leaving. Public-domain classic.",
            35f, Section.POPULAR
        ),
        Movie(
            "phantom-opera", "The Phantom of the Opera", 1925, 7.6, "1h 47m",
            listOf("Horror", "Drama"), listOf("Dark", "Classic"),
            "A masked figure haunts the Paris Opera House. Public-domain " +
                "silent classic.",
            270f, Section.POPULAR
        ),
        Movie(
            "charade", "Charade", 1963, 8.0, "1h 53m",
            listOf("Mystery", "Romance"), listOf("Thrilling", "Romantic", "Classic"),
            "A widow in Paris is hunted by men searching for her husband's " +
                "stolen fortune. Public-domain classic.",
            330f, Section.POPULAR
        ),
        Movie(
            "night-living-dead", "Night of the Living Dead", 1968, 7.9, "1h 36m",
            listOf("Horror"), listOf("Dark", "Thrilling", "Classic"),
            "Strangers barricade themselves in a farmhouse as the dead rise. " +
                "Public-domain classic.",
            0f, Section.POPULAR
        ),
        Movie(
            "elephants-dream", "Elephants Dream", 2006, 7.2, "11 min",
            listOf("Animation", "Sci-Fi"), listOf("Dark", "Adventurous"),
            "Two travelers explore a strange, endless machine. The first " +
                "Blender Studio open movie.",
            160f, Section.POPULAR
        ),
        // Sample anime entries (invented titles for layout purposes).
        Movie(
            "neon-ronin", "Neon Ronin", 2024, 8.7, "24 episodes",
            listOf("Action", "Cyberpunk"), listOf("Thrilling", "Dark"),
            "Sample entry — a masterless swordsman drifts through a neon city.",
            300f, Section.ANIME
        ),
        Movie(
            "starlight-academy", "Starlight Academy", 2023, 8.3, "12 episodes",
            listOf("Slice of Life", "Romance"), listOf("Cozy", "Romantic", "Feel-good"),
            "Sample entry — students at an astronomy school chase a comet.",
            250f, Section.ANIME
        ),
        Movie(
            "mecha-heart", "Mecha Heart", 2024, 8.5, "24 episodes",
            listOf("Mecha", "Drama"), listOf("Adventurous", "Thrilling"),
            "Sample entry — a young pilot bonds with an ancient machine.",
            15f, Section.ANIME
        ),
        Movie(
            "paper-crane", "Paper Crane", 2022, 8.9, "13 episodes",
            listOf("Drama", "Fantasy"), listOf("Cozy", "Feel-good"),
            "Sample entry — a paper folder's creations come to life at night.",
            45f, Section.ANIME
        ),
        Movie(
            "void-runner", "Void Runner", 2025, 8.6, "12 episodes",
            listOf("Sci-Fi", "Action"), listOf("Thrilling", "Adventurous"),
            "Sample entry — couriers race through collapsing space lanes.",
            200f, Section.ANIME
        ),
        Movie(
            "ramen-days", "Ramen Days", 2023, 8.0, "12 episodes",
            listOf("Comedy", "Slice of Life"), listOf("Funny", "Cozy", "Feel-good"),
            "Sample entry — a tiny ramen shop, big neighborhood stories.",
            25f, Section.ANIME
        )
    )

    fun bySection(section: Section): List<Movie> = catalog.filter { it.section == section }
}
