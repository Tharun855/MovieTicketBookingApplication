
package com.moviebooking;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static MovieService movieService = new MovieService();
    static BookingService bookingService = new BookingService();
    static PersistentSeatService seatService = new PersistentSeatService();

    public static void main(String[] args) {

        int choice;

        while (true) {
            System.out.println("\n=================================");
            System.out.println("   MOVIE TICKET BOOKING SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Display Available Movies");
            System.out.println("2. Book Movie Tickets");
            System.out.println("3. View All Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    displayMovies();
                    break;

                case 2:
                    bookMovie();
                    break;

                case 3:
                    bookingService.displayAllBookings();
                    break;

                case 4:
                    cancelBooking();
                    break;

                case 5:
                    System.out.println("Thank you for using our Application!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please select 1 to 5.");
            }
        }
    }

    // Display movies
    public static void displayMovies() {
        movieService.displayMovies();
    }

    // Book movie tickets
    public static void bookMovie() {

        try {

            displayMovies();

            int movieId = readInteger("\nEnter Movie ID: ");

            Movie movie = movieService.getMovieById(movieId);

            if (movie == null) {
                throw new IllegalArgumentException("Movie not found!");
            }

            // Select showtime
            System.out.println("\nAvailable Showtimes:");
            System.out.println("1. 10:00 AM");
            System.out.println("2. 02:00 PM");
            System.out.println("3. 06:00 PM");

            int showChoice = readInteger("Select Showtime: ");

            String showTime;

            switch (showChoice) {
                case 1:
                    showTime = "10:00 AM";
                    break;

                case 2:
                    showTime = "02:00 PM";
                    break;

                case 3:
                    showTime = "06:00 PM";
                    break;

                default:
                    throw new IllegalArgumentException(
                        "Invalid showtime selection!"
                    );
            }

            // Customer details
            System.out.print("Enter Customer Name: ");
            String customerName = sc.nextLine();

            if (customerName.trim().isEmpty()) {
                throw new IllegalArgumentException(
                    "Customer name cannot be empty!"
                );
            }

            // Number of seats
            int numberOfSeats = readInteger("Enter Number of Seats: ");

            if (numberOfSeats <= 0 || numberOfSeats > 50) {
                throw new IllegalArgumentException(
                    "Please select between 1 and 50 seats!"
                );
            }

            // Display seat arrangement
            System.out.println("\nTheatre: " + movie.getTheatreName());
            System.out.println("Showtime: " + showTime);
            System.out.println("\nAvailable Seat Arrangement:");

            seatService.displaySeats(
                movie.getMovieId(),
                movie.getTheatreName(),
                showTime
            );

            // Store selected seats
            List<String> selectedSeats = new ArrayList<>();

            // Select multiple seats
            for (int i = 0; i < numberOfSeats; i++) {

                System.out.println("\nSelect Seat " + (i + 1));

                while (true) {

                    System.out.print("Enter Row (A-E): ");
                    String rowInput = sc.nextLine().trim();

                    if (rowInput.length() != 1) {
                        System.out.println("Invalid row! Enter A to E.");
                        continue;
                    }

                    char row = Character.toUpperCase(rowInput.charAt(0));

                    if (row < 'A' || row > 'E') {
                        System.out.println("Invalid row! Enter A to E.");
                        continue;
                    }

                    int seatNumber = readInteger(
                        "Enter Seat Number (1-10): "
                    );

                    if (seatNumber < 1 || seatNumber > 10) {
                        System.out.println("Invalid seat number!");
                        continue;
                    }

                    String seatName = row + String.valueOf(seatNumber);

                    if (selectedSeats.contains(seatName)) {
                        System.out.println(
                            "You already selected this seat!"
                        );
                        continue;
                    }

                    // Check seat availability
                    if (seatService.isSeatAvailable(
                            movie.getMovieId(),
                            movie.getTheatreName(),
                            showTime,
                            seatName)) {

                        selectedSeats.add(seatName);

                        System.out.println(
                            "Seat " + seatName + " selected successfully!"
                        );

                        break;

                    } else {

                        System.out.println(
                            "Sorry! Seat " + seatName + " is already booked."
                        );
                    }
                }
            }

            // Create booking
            Booking booking = bookingService.bookTicket(
                customerName,
                movie,
                showTime,
                selectedSeats
            );

            // Update booked seats after booking creation
            boolean saved = seatService.bookSeats(
                movie.getMovieId(),
                movie.getTheatreName(),
                showTime,
                selectedSeats
            );

            if (!saved) {
                System.out.println(
                    "Booking created, but seat update failed!"
                );
                return;
            }

            System.out.println("\nBooking Successful!");

            // Display receipt
            booking.displayBooking();

            // Display updated seats
            System.out.println("\nUpdated Seat Arrangement:");

            seatService.displaySeats(
                movie.getMovieId(),
                movie.getTheatreName(),
                showTime
            );

        } catch (IllegalArgumentException e) {

            System.out.println("Booking Error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Unexpected Error: " + e.getMessage());
        }
    }

    // Cancel booking
    public static void cancelBooking() {

        try {

            int bookingId = readInteger("\nEnter Booking ID: ");

            bookingService.cancelBooking(bookingId);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // Read integer safely
    public static int readInteger(String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine();

            try {

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");
            }
        }
    }
}
