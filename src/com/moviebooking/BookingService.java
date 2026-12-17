
package com.moviebooking;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {

    // Collection to store multiple bookings
    private ArrayList<Booking> bookings = new ArrayList<>();

    // Automatic booking ID
    private int nextBookingId = 101;

    // Normal ticket booking
    public Booking bookTicket(String customerName,
                              Movie movie,
                              String showTime,
                              int seats) {

        validateBooking(customerName, movie, showTime);

        if (seats <= 0) {
            throw new IllegalArgumentException(
                "Seats must be greater than zero!"
            );
        }

        Booking booking = new Booking(
            nextBookingId,
            customerName,
            movie,
            showTime,
            seats
        );

        bookings.add(booking);
        nextBookingId++;

        return booking;
    }

    // Multiple-seat booking
    public Booking bookTicket(String customerName,
                              Movie movie,
                              String showTime,
                              List<String> selectedSeats) {

        validateBooking(customerName, movie, showTime);

        if (selectedSeats == null || selectedSeats.isEmpty()) {
            throw new IllegalArgumentException(
                "Please select at least one seat!"
            );
        }

        Booking booking = new Booking(
            nextBookingId,
            customerName,
            movie,
            showTime,
            selectedSeats.size(),
            selectedSeats
        );

        bookings.add(booking);
        nextBookingId++;

        return booking;
    }

    // Common validation method
    private void validateBooking(String customerName,
                                 Movie movie,
                                 String showTime) {

        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Customer name cannot be empty!"
            );
        }

        if (movie == null) {
            throw new IllegalArgumentException(
                "Movie not found!"
            );
        }

        if (showTime == null || showTime.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Showtime cannot be empty!"
            );
        }
    }

    // Display all bookings
    public void displayAllBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings available!");
            return;
        }

        System.out.println("\n===== ALL BOOKINGS =====");

        for (Booking booking : bookings) {
            booking.displayBooking();
        }
    }

    // Cancel booking
    public boolean cancelBooking(int bookingId) {

        Iterator<Booking> iterator = bookings.iterator();

        while (iterator.hasNext()) {

            Booking booking = iterator.next();

            if (booking.getBookingId() == bookingId) {

                iterator.remove();

                System.out.println(
                    "Booking cancelled successfully!"
                );

                return true;
            }
        }

        System.out.println("Booking ID not found!");
        return false;
    }
}
