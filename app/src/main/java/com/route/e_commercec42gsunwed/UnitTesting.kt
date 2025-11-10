package com.route.e_commercec42gsunwed


class Auth {
    fun validateRegistrationFields(
        email: String,
        password: String,
        fullName: String,
        age: String
    ): Boolean {
        if (fullName.isEmpty() || fullName.isBlank())
            return false
        if (email.isEmpty() || email.isBlank())
            return false
        if (password.isEmpty() || password.isBlank())
            return false
        if (age.isEmpty() || age.isBlank())
            return false
        if (password.length < 6 || password.length > 20)
            return false
        if (fullName.length < 4)
            return false
        return true
    }
}

interface MoviesRepository {
    fun getMoviesList(): List<Movie>
    fun getFavoriteMoviesList(): List<Movie>
    fun toggleFavorite(movie: Movie)
}
// Unit Testing runs on Main Thread


class MoviesGatewayImpl : MoviesRepository {

    override fun getMoviesList(): List<Movie> {
        return listOf() // Calls Api
    }

    override fun getFavoriteMoviesList(): List<Movie> {
        return listOf() // Calls Api
    }

    override fun toggleFavorite(movie: Movie) {
        TODO("Not yet implemented")
    }

}


data class Movie(
    val title: String? = null,
    val isFavorite: Boolean? = null
)

