package com.pmdm.baseapps.movierating.data

// Modelo para representar una película.
// userRating y userReview son nullables porque una película
// puede estar en la watchlist sin haber sido valorada todavía.
data class Movie(
    val id: Int,
    val title: String,
    val director: String,
    val coverUrl: String, // En un caso real, usaríamos Coil o Glide para cargar esto
    var userRating: Int? = null,
    var userReview: String? = null
)
