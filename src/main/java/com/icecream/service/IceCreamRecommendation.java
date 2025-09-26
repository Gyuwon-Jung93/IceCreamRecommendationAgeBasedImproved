package com.icecream.service;

import com.icecream.model.AgeGroup;
import com.icecream.model.Sale;
import java.util.*;

public class IceCreamRecommendation {
    private final Map<String, String> permittedFlavours;
    private final List<Sale> sales;
    private final Map<AgeGroup, Map<String, Integer>> ageGroupSales;

    public IceCreamRecommendation() {
        permittedFlavours = new HashMap<>();
        sales = new ArrayList<>();
        ageGroupSales = new EnumMap<>(AgeGroup.class);

        initializeFlavours();
        initializeAgeGroupSales();
    }

    private void initializeFlavours() {
        permittedFlavours.put("Vanilla", "Vanilla");
        permittedFlavours.put("Chocolate", "Chocolate");
        permittedFlavours.put("Strawberry", "Strawberry");
        permittedFlavours.put("Mint", "Mint");
        permittedFlavours.put("Coffee", "Coffee");
    }

    private void initializeAgeGroupSales() {
        for (AgeGroup group : AgeGroup.values()) {
            ageGroupSales.put(group, new HashMap<>());
        }
    }
    /**
     * Adds a new sale record
     * @param flavour Ice cream flavour
     * @param quantity Number of items sold
     * @param customerAge Customer's age
     * @return true if sale was added successfully, false otherwise
     */
    public boolean addSale(String flavour, int quantity, int age) {
        if (!permittedFlavours.containsKey(flavour)) {
            return false;
        }

        Sale sale = new Sale(flavour, quantity, age);
        sales.add(sale);

        AgeGroup ageGroup = AgeGroup.fromAge(age);
        Map<String, Integer> groupSales = ageGroupSales.get(ageGroup);
        groupSales.merge(flavour, quantity, Integer::sum);

        return true;
    }
    /**
     * Gets top three most popular flavours
     * @return Array of top three flavour names
     */
    public String[] getTopThreeFlavours() {
        Map<String, Integer> totalSales = new HashMap<>();

        // Count sales for each flavour
        for (Sale sale : sales) {
            totalSales.merge(sale.getFlavour(), sale.getQuantity(), Integer::sum);
        }

        // Sort flavours by quantity sold
        return totalSales.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .toArray(String[]::new);
    }

    public String recommendFlavourByAge(int age) {
        if (age <= 0) {
            return "Invalid Age";
        }

        AgeGroup ageGroup = AgeGroup.fromAge(age);
        Map<String, Integer> groupData = ageGroupSales.get(ageGroup);

        // Find popular flavours for the age group
        if (!groupData.isEmpty()) {
            return groupData.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .map(Map.Entry::getKey)
                    .orElse(getDefaultRecommendation(ageGroup));
        }

        // Basic recommendation if no data
        return getDefaultRecommendation(ageGroup);
    }

    private String getDefaultRecommendation(AgeGroup ageGroup) {
        switch (ageGroup) {
            case CHILDREN:
                return "Chocolate";
            case YOUNG_ADULT:
                return "Vanilla";
            case ADULT:
                return "Strawberry";
            case SENIOR:
                return "Mint";
            case ELDERLY:
                return "Coffee";
            default:
                return "Vanilla";
        }
    }

    public void listAllSales() {
        if (sales.isEmpty()) {
            System.out.println("No sales data available");
            return;
        }

        Map<String, Integer> totalSales = new HashMap<>();
        for (Sale sale : sales) {
            totalSales.merge(sale.getFlavour(), sale.getQuantity(), Integer::sum);
        }

        System.out.println("Current Sales Data:");
        totalSales.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .forEach(entry -> System.out.printf("%s: %d units%n",
                        entry.getKey(), entry.getValue()));
    }

    public void showAgeGroupStats() {
        System.out.println("\n=== Age Group Sales Statistics ===");

        for (Map.Entry<AgeGroup, Map<String, Integer>> entry : ageGroupSales.entrySet()) {
            System.out.println("\nAge Group: " + entry.getKey().getRange());
            Map<String, Integer> groupData = entry.getValue();

            if (groupData.isEmpty()) {
                System.out.println("No sales data available");
                continue;
            }

            groupData.entrySet().stream()
                    .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                    .forEach(e -> System.out.printf("%s: %d units%n",
                            e.getKey(), e.getValue()));
        }
    }

    // test hooks
    public Map<AgeGroup, Map<String, Integer>> getAgeGroupSales() {
        return ageGroupSales;
    }

    public List<Sale> getSales() {
        return sales;
    }

    public Map<String, String> getPermittedFlavours() {
        return permittedFlavours;
    }
}