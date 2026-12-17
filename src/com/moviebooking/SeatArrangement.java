
package com.moviebooking;

public class SeatArrangement {

    private char[][] seats;

    public SeatArrangement() {

        seats = new char[5][10];

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {

                seats[i][j] = 'O';

            }
        }
    }

    public void displaySeats() {

        System.out.println("\n========== SCREEN ==========\n");

        for (int i = 0; i < seats.length; i++) {

            System.out.print((char) ('A' + i) + "  ");

            for (int j = 0; j < seats[i].length; j++) {

                System.out.print("[" + seats[i][j] + "] ");

                if (j == 4) {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        System.out.println("\nO = Available");
        System.out.println("X = Booked");
    }


public boolean bookSeat(char row, int seatNumber) {

    int rowIndex = Character.toUpperCase(row) - 'A';
    int seatIndex = seatNumber - 1;

    // Validate row and seat number
    if (rowIndex < 0 || rowIndex >= seats.length ||
        seatIndex < 0 || seatIndex >= seats[0].length) {

        System.out.println("Invalid seat selection!");
        return false;
    }

    // Check whether seat is already booked
    if (seats[rowIndex][seatIndex] == 'X') {

        System.out.println("Sorry! This seat is already booked.");
        return false;
    }

    // Book the seat
    seats[rowIndex][seatIndex] = 'X';

    System.out.println("Seat " + row + seatNumber + " booked successfully!");

    return true;
    
    
}

public int bookMultipleSeats(char[] rows, int[] seatNumbers) {

    if (rows.length != seatNumbers.length) {
        System.out.println("Invalid seat selection!");
        return 0;
    }

    int bookedCount = 0;

    for (int i = 0; i < rows.length; i++) {

        if (bookSeat(rows[i], seatNumbers[i])) {
            bookedCount++;
        }
    }

    System.out.println(bookedCount + " seats booked successfully!");

    return bookedCount;
}
}



