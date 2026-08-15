package com.example.movieapp.data

import com.example.movieapp.model.Movie

object MovieRepository {
    val movies = listOf(
        Movie(
            id = 1,
            title = "Inception",
            imageUrl = "https://m.media-amazon.com/images/M/MV5BMjAxMzY3NjcxNF5BMl5BanBnXkFtZTcwNTI5OTM0Mw@@._V1_SX300.jpg",
            description = "A thief who steals corporate secrets through dream-sharing technology is given the inverse task of planting an idea into the mind of a CEO.",
            rating = "8.8"
        ),
        Movie(
            id = 2,
            title = "Interstellar",
            imageUrl = "https://m.media-amazon.com/images/M/MV5BZjdkOTU3MDktN2IxOS00OGEyLWFmMjktY2FiMmZkNWIyODZiXkEyXkFqcGdeQXVyMTMxODk2OTU@._V1_SX300.jpg",
            description = "A team of explorers travel through a wormhole in space in an attempt to ensure humanity's survival.",
            rating = "8.6"
        ),
        Movie(
            id = 3,
            title = "The Dark Knight",
            imageUrl = "https://m.media-amazon.com/images/M/MV5BMTMxNTMwODM0NF5BMl5BanBnXkFtZTcwODAyMTk2Mw@@._V1_SX300.jpg",
            description = "When the menace known as the Joker wreaks havoc on Gotham, Batman must accept one of the greatest psychological tests.",
            rating = "9.0"
        ),
        Movie(
            id = 4,
            title = "Parasite",
            imageUrl = "https://m.media-amazon.com/images/M/MV5BYWZjMjk3ZTItODQ2ZC00NTY5LWE0ZDYtZTI3MjcwN2Q5NTVkXkEyXkFqcGdeQXVyODk4OTc3MTY@._V1_SX300.jpg",
            description = "Greed and class discrimination threaten the newly formed symbiotic relationship between the wealthy Park family and the destitute Kim clan.",
            rating = "8.5"
        ),
        Movie(
            id = 5,
            title = "The Matrix",
            imageUrl = "https://m.media-amazon.com/images/M/MV5BN2NmN2VhMTQtMDNiOS00NDlhLTliMDgtMmY2NzZmNmYyNjdhXkEyXkFqcGdeQXVyMTk4ODA5MDY@._V1_SX300.jpg",
            description = "A computer hacker learns from mysterious rebels about the true nature of his reality and his role in the war against its controllers.",
            rating = "8.7"
        ),
        Movie(
            id = 6,
            title = "Spider-Man: Into the Spider-Verse",
            imageUrl = "https://m.media-amazon.com/images/M/MV5BMjMwNDkxMTgzOF5BMl5BanBnXkFtZTgwNTkwNTQ3NTM@._V1_SX300.jpg",
            description = "Teen Miles Morales becomes the Spider-Man of his universe and must join with five spider-powered individuals from other dimensions.",
            rating = "8.4"
        )
    )

    fun getMovieById(id: Int): Movie? = movies.find { it.id == id }
}