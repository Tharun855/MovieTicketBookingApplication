
package com.moviebooking;

import java.util.ArrayList;

public class MovieService {

    // Create ArrayList
    private ArrayList<Movie> movies = new ArrayList<>();

    // Constructor
    public MovieService() {

        movies.add(new Movie(1, "Avengers Doomsday", 300, "Asian Cinemas"));
        movies.add(new Movie(2, "Vrushakarma", 200,"AMB Cinemas"));
        movies.add(new Movie(3, "Eetha", 180,"INOX Cinemas"));
        movies.add(new Movie(4, "Aakasamlo Oka Tara", 250, "Cinepolis"));
        movies.add(new Movie(5, "O.M: Operation Mole", 220, "PVR Cinemas"));
    }

    // Display all movies
    public void displayMovies() {

        System.out.println("\n===== AVAILABLE MOVIES =====");

        for (Movie movie : movies) {
            System.out.println("---------------------------");
            movie.displayMovie();
        }

        System.out.println("---------------------------");
    }

    // Get movie using ID
    public Movie getMovieById(int movieId) {

        for (Movie movie : movies) {

            if (movie.getMovieId() == movieId) {
                return movie;
            }
        }

        return null;
    }
}
