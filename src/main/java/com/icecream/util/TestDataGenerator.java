package com.icecream.util;

import com.icecream.service.IceCreamRecommendation;
import java.util.Random;

public class TestDataGenerator {
    // available flavours
    private static final String[] FLAVOURS = {"Vanilla", "Chocolate", "Strawberry", "Mint", "Coffee"};
    private static final Random random = new Random();

    /**
     * Generates specified number of test data entries
     * @param recommendation IceCreamRecommendation service instance
     * @param count Number of data entries to generate
     */

    public static void generateTestData(IceCreamRecommendation recommendation, int count) {
        for (int i = 0; i < count; i++) {
            // Generate random age (1-80 years)
            int age = generateRandomAge();

            // Select random flavour (with weights)
            String flavour = generateWeightedFlavour();

            // Generate random quantity (1-5)
            int quantity = random.nextInt(5) + 1;

            // Add sale data
            recommendation.addSale(flavour, quantity, age);
        }
    }

    /**
     * Generates realistic age distribution using Gaussian distribution
     * @return Generated age between 1 and 80
     */
    private static int generateRandomAge() {
        // Using mean of 35 and standard deviation of 15
        double gaussianAge = random.nextGaussian() * 15 + 35;
        return Math.min(80, Math.max(1, (int) gaussianAge));
    }

    /**
     * Generates weighted flavour selection to simulate real preferences
     * @return Selected flavour name
     */
    private static String generateWeightedFlavour() {
        int rand = random.nextInt(100);

        // 가중치 적용된 확률 분포
        if (rand < 30) return "Chocolate";    // 30% 확률
        if (rand < 55) return "Vanilla";      // 25% 확률
        if (rand < 75) return "Strawberry";   // 20% 확률
        if (rand < 90) return "Mint";         // 15% 확률
        return "Coffee";                      // 10% 확률
    }

    /**
     * Generates age-appropriate flavour preferences
     * @param age Customer age
     * @return Recommended flavour for the age group
     */
    private static String generateAgeBasedFlavour(int age) {
        if (age <= 12) {
            // Children prefer chocolate and vanilla
            return random.nextBoolean() ? "Chocolate" : "Vanilla";
        } else if (age <= 25) {
            // Young adults try various flavours
            return FLAVOURS[random.nextInt(FLAVOURS.length)];
        } else if (age <= 50) {
            // Adults prefer coffee and mint
            String[] adultFlavours = {"Coffee", "Mint", "Vanilla", "Strawberry"};
            return adultFlavours[random.nextInt(adultFlavours.length)];
        } else {
            // Seniors prefer traditional flavours
            String[] seniorFlavours = {"Vanilla", "Chocolate", "Strawberry"};
            return seniorFlavours[random.nextInt(seniorFlavours.length)];
        }
    }
}
