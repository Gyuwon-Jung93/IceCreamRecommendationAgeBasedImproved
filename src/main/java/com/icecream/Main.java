package com.icecream;

import com.icecream.service.IceCreamRecommendation;
import com.icecream.util.TestDataGenerator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        IceCreamRecommendation iceCreamRecommendation = new IceCreamRecommendation();

        // Generate test data
        TestDataGenerator.generateTestData(iceCreamRecommendation, 500);
        System.out.println("500 test data entries generated successfully!\n");

        while (choice != 6) {
            // Display menu
            System.out.println("\n=== Ice Cream Recommendation System ===");
            System.out.println("1. List all sales");
            System.out.println("2. Add new sale");
            System.out.println("3. View top three flavours");
            System.out.println("4. Get age-based recommendation");
            System.out.println("5. View age group statistics");
            System.out.println("6. Exit");
            System.out.print("\nEnter your choice (1-6): ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Clear buffer

                switch (choice) {
                    case 1:
                        System.out.println("\n=== Current Sales Report ===");
                        iceCreamRecommendation.listAllSales();
                        break;

                    case 2:
                        System.out.println("\n=== Add New Sale ===");
                        System.out.println("Available flavours: Vanilla, Strawberry, Chocolate, Mint, Coffee");
                        System.out.print("Enter flavour: ");
                        String flavour = scanner.nextLine();

                        System.out.print("Enter quantity sold: ");
                        int quantity = scanner.nextInt();

                        System.out.print("Enter customer age: ");
                        int customerAge = scanner.nextInt();
                        scanner.nextLine(); // Clear buffer

                        if (iceCreamRecommendation.addSale(flavour, quantity, customerAge)) {
                            System.out.println("Sale added successfully!");
                        } else {
                            System.out.println("Invalid flavour! Please enter a valid flavour.");
                        }
                        break;

                    case 3:
                        System.out.println("\n=== Top Three Flavours ===");
                        String[] topFlavours = iceCreamRecommendation.getTopThreeFlavours();
                        if (topFlavours.length == 0) {
                            System.out.println("No sales data available yet.");
                        } else {
                            for (int i = 0; i < topFlavours.length; i++) {
                                System.out.println((i + 1) + ". " + topFlavours[i]);
                            }
                        }
                        break;

                    case 4:
                        System.out.println("\n=== Age-based Recommendation ===");
                        System.out.print("Enter customer's age: ");
                        int age = scanner.nextInt();
                        scanner.nextLine(); // Clear buffer

                        String recommendation = iceCreamRecommendation.recommendFlavourByAge(age);
                        System.out.println("Recommended flavour: " + recommendation);
                        break;

                    case 5:
                        iceCreamRecommendation.showAgeGroupStats();
                        break;

                    case 6:
                        System.out.println("\nThank you for using Ice Cream Recommendation System!");
                        break;

                    default:
                        System.out.println("\nInvalid choice! Please enter a number between 1 and 6.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("\nInvalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear buffer
                choice = 0; // Reset choice to continue loop
            }
        }

        scanner.close();
    }
}