package com.route.e_commercec42gsunwed

import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import org.junit.After
import org.junit.Assert.assertNotEquals
import org.junit.Before
import org.junit.Test

class MoviesGateWayTest {
    // 1- Target Unit    2- context     3- Expected Result
    lateinit var moviesRepository: MoviesRepository  //   API X      Simulate Behavior
    // Paymob <->


    // Repository
    // DataSource
    @Before
    fun setup() {
        moviesRepository = mockk()
    }

    @Test
    fun `getMoviesList() returns emptyList()`() {
        // arrange
        every { moviesRepository.getMoviesList() } returns listOf()
        // act
        val actual = moviesRepository.getMoviesList()
        // Assertion
        assertEquals(0, actual.size)
        assertTrue(actual.isEmpty())

    }

    @Test
    fun `getMoviesList() returns 3 Movies()`() {
        // arrange
        every { moviesRepository.getMoviesList() } returns listOf(
            Movie("A"),
            Movie("B"),
            Movie("C")
        )
        // act
        val actual = moviesRepository.getMoviesList()
        // Assertion
        assertTrue(actual.isNotEmpty())
    }

    @Test
    fun `getFavoriteList() with 2 favorite out of 3 returns 2 Movies then should returns `() {
        // arrange
        val allMovies = listOf(
            Movie("A"),
            Movie("B"),
            Movie("C")
        )
        val favoriteMovies = listOf(Movie("B"), Movie("C"))
        every { moviesRepository.getFavoriteMoviesList() } returns favoriteMovies
        // act
        val actual = moviesRepository.getFavoriteMoviesList()
        // Assertion
        assertNotEquals(actual.size, allMovies.size)
    }

    @Test
    fun `getFavoriteList() with all Movies favorite while Toggling off a first item  then should returns a favorite list size - 1  `() {
        // arrange
        val allMovies = listOf(
            Movie("A"),
            Movie("B"),
            Movie("C")
        )
        val favoriteMovies = listOf(Movie("A"), Movie("B"), Movie("C"))
        every { moviesRepository.toggleFavorite(favoriteMovies[0]) } returns Unit
        every { moviesRepository.getFavoriteMoviesList() } returns favoriteMovies
        // act
        moviesRepository.toggleFavorite(favoriteMovies.get(0))
        val newFavoriteItems = favoriteMovies.subList(1, favoriteMovies.size - 1)
        val actual = moviesRepository.getFavoriteMoviesList()
        // Assertion
        assertNotEquals(actual.size, newFavoriteItems.size)
    }

    @After
    fun tearDown() {

    }

}  //               10 Testing
//      Unit Testing                     ( 70%  )
//      Integration Testing              ( 20%  )
//      UI Testing - End-To-End Testing  ( 10%  )

