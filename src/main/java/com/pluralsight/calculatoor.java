package com.pluralsight;

import java.util.Scanner;

public class calculatoor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt and store pickup date using static method
        String pickupDate = getPickupDate(scanner);

        // Prompt for number of rental days
        System.out.print("Enter number of rental days: ");
        int rentalDays = scanner.nextInt();
        scanner.nextLine(); // eat newline

        // optional features
        System.out.print("Do you want an electronic toll tag at $3.95/day (yes/no)? ");
        boolean tollTag = scanner.nextLine().equalsIgnoreCase("yes");

        System.out.print("Do you want a GPS at $2.95/day (yes/no)? ");
        boolean gps = scanner.nextLine().equalsIgnoreCase("yes");

        System.out.print("Do you want roadside assistance at $3.95/day (yes/no)? ");
        boolean roadside = scanner.nextLine().equalsIgnoreCase("yes");

        // Ask for driver's age
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Constants
        final double BASE_RATE = 29.99;
        final double UNDERAGE_SURCHARGE_RATE = 0.30;
        final double TOLL_TAG_RATE = 3.95;
        final double GPS_RATE = 2.95;
        final double ROADSIDE_RATE = 3.95;

        // Calculations
        double basicRentalCost = BASE_RATE * rentalDays;
        double optionsCost = 0.0;

        if (tollTag) optionsCost += TOLL_TAG_RATE * rentalDays;
        if (gps) optionsCost += GPS_RATE * rentalDays;
        if (roadside) optionsCost += ROADSIDE_RATE * rentalDays;

        double underageSurcharge = 0.0;
        if (age < 25) {
            underageSurcharge = basicRentalCost * UNDERAGE_SURCHARGE_RATE;
        }

        double totalCost = basicRentalCost + optionsCost + underageSurcharge;

        // Display results
        System.out.println("\n--- Rental Cost Estimate ---");
        System.out.println("Pickup Date: " + pickupDate);
        System.out.printf("Basic Car Rental: $%.2f\n", basicRentalCost);
        System.out.printf("Options Cost: $%.2f\n", optionsCost);
        System.out.printf("Underage Driver Surcharge: $%.2f\n", underageSurcharge);
        System.out.printf("Total Cost: $%.2f\n", totalCost);

        // Close scanner
        scanner.close();
    }
    // Static method to get pickup date
    public static String getPickupDate(Scanner scanner) {
        System.out.print("Enter pickup date (MM/DD/YYYY): ");
        return scanner.nextLine();

    }
}
