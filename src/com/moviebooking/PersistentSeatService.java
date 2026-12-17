
package com.moviebooking;

import java.util.*;

public class PersistentSeatService {

    private Map<String, Set<String>> bookedSeats = new HashMap<>();

    private String createKey(int movieId, String theatre, String showTime) {
        return movieId + "|" + theatre + "|" + showTime;
    }

    public void displaySeats(int movieId, String theatre, String showTime) {

        String key = createKey(movieId, theatre, showTime);

        Set<String> seats = bookedSeats.getOrDefault(
            key, Collections.emptySet()
        );

        System.out.println("\n========== SCREEN ==========\n");

        for (char row = 'A'; row <= 'E'; row++) {

            System.out.print(row + "  ");

            for (int number = 1; number <= 10; number++) {

                String seat = row + String.valueOf(number);

                if (seats.contains(seat)) {
                    System.out.print("[X] ");
                } else {
                    System.out.print("[O] ");
                }

                if (number == 5) {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        System.out.println("\n[O] = Available");
        System.out.println("[X] = Booked");
    }

    public boolean isSeatAvailable(
            int movieId, String theatre,
            String showTime, String seat) {

        String key = createKey(movieId, theatre, showTime);

        Set<String> seats = bookedSeats.getOrDefault(
            key, Collections.emptySet()
        );

        return !seats.contains(seat);
    }

    public boolean bookSeats(
            int movieId, String theatre,
            String showTime, List<String> selectedSeats) {

        String key = createKey(movieId, theatre, showTime);

        Set<String> seats = bookedSeats.computeIfAbsent(
            key, k -> new HashSet<>()
        );

        Set<String> newSeats = new HashSet<>();

        for (String seat : selectedSeats) {

            if (!seat.matches("[A-E](10|[1-9])")) {
                return false;
            }

            if (seats.contains(seat) || !newSeats.add(seat)) {
                return false;
            }
        }

        seats.addAll(newSeats);
        return true;
    }
}
