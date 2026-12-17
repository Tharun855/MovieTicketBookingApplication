
package com.moviebooking;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class Booking {

    private int bookingId;
    private String customerName;
    private Movie movie;
    private String showTime;
    private int numberOfSeats;
    private List<String> selectedSeats;

    private double originalPrice;
    private double discount;
    private double totalPrice;

    // Constructor for normal booking
    public Booking(int bookingId, String customerName,
                   Movie movie, String showTime,
                   int numberOfSeats) {

        this(bookingId, customerName, movie, showTime,
             numberOfSeats, new ArrayList<String>());
    }

    // Constructor for multiple-seat booking
    public Booking(int bookingId, String customerName,
                   Movie movie, String showTime,
                   int numberOfSeats,
                   List<String> selectedSeats) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.movie = movie;
        this.showTime = showTime;
        this.numberOfSeats = numberOfSeats;

        this.selectedSeats = new ArrayList<>(selectedSeats);

        // Calculate ticket price
        this.originalPrice = movie.getTicketPrice() * numberOfSeats;

        // Apply 10% discount for more than 2 seats
        if (numberOfSeats > 2) {
            this.discount = originalPrice * 0.10;
        } else {
            this.discount = 0;
        }

        this.totalPrice = originalPrice - discount;
    }

    // Display booking receipt
    public void displayBooking() {

        System.out.println("\n================================");
        System.out.println("       MOVIE TICKET RECEIPT");
        System.out.println("================================");

        System.out.println("Booking ID: " + bookingId);
        System.out.println("Booking Date: " +
        	    LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        System.out.println("Customer Name: " + customerName);
        System.out.println("Movie Name: " + movie.getMovieName());
        System.out.println("Theatre Name: " + movie.getTheatreName());
        System.out.println("Show Time: " + showTime);
        System.out.println("Number of Seats: " + numberOfSeats);
        System.out.println("Selected Seats: " + selectedSeats);

        System.out.println("--------------------------------");
        System.out.println("Original Price: Rs." + originalPrice);
        System.out.println("Discount: Rs." + discount);
        System.out.println("Final Amount: Rs." + totalPrice);
        System.out.println("================================");
        System.out.println("       BOOKING SUCCESSFUL");
        System.out.println("================================");
    }

    // Getters
    public int getBookingId() {
        return bookingId;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public double getDiscount() {
        return discount;
    }
}
