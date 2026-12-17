
package com.moviebooking;

public class Movie {

    private int movieId;
    private String movieName;
    private double ticketPrice;
    private String theatreName;

    // Constructor
    public Movie(int movieId, String movieName,
                 double ticketPrice, String theatreName) {

        this.movieId = movieId;
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
        this.theatreName = theatreName;
    }

    // Getter methods
    public int getMovieId() {
        return movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public String getTheatreName() {
        return theatreName;
    }

    // Display movie details
    public void displayMovie() {

        System.out.println("Movie ID: " + movieId);
        System.out.println("Movie Name: " + movieName);
        System.out.println("Theatre Name: " + theatreName);
        System.out.println("Ticket Price: Rs." + ticketPrice);
    }
}
