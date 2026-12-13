package com.example;

public class App {
    public static void main(String[] args) {
        int daysLate = 3;

        if (args.length > 0) {
            try {
                daysLate = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Enter the number of late days as a whole number.");
                return;
            }
        }

        if (daysLate < 0) {
            System.out.println("Late days must be zero or more.");
            return;
        }

        long fine = daysLate * 5L;

        System.out.println("Library Fine Calculator");
        System.out.println("Late days: " + daysLate);
        System.out.println("Fine: Rs. " + fine);
    }
}