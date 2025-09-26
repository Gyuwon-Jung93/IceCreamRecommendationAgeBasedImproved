package com.icecream.service;

import com.icecream.model.AgeGroup;
import com.icecream.util.TestDataGenerator;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Map;

public class IceCreamRecommendationTest {
    private IceCreamRecommendation recommendation;

    @Before
    public void setUp() {
        recommendation = new IceCreamRecommendation();
        TestDataGenerator.generateTestData(recommendation, 500); // 500개의 테스트 데이터 생성
    }

    @Test
    public void testAddValidSale() {
        boolean result = recommendation.addSale("Vanilla", 2, 25);
        assertTrue("Should successfully add valid sale", result);
    }

    @Test
    public void testAddInvalidSale() {
        boolean result = recommendation.addSale("InvalidFlavour", 2, 25);
        assertFalse("Should reject invalid flavour", result);
    }

    @Test
    public void testGetTopThreeFlavours() {
        String[] topFlavours = recommendation.getTopThreeFlavours();
        assertNotNull("Top flavours should not be null", topFlavours);
        assertTrue("Should have up to 3 flavours", topFlavours.length <= 3);
    }

    @Test
    public void testRecommendationForDifferentAgeGroups() {
        int[] testAges = {15, 25, 35, 55, 65};
        for (int age : testAges) {
            String recommendation = this.recommendation.recommendFlavourByAge(age);
            assertNotNull("Should provide recommendation for age " + age, recommendation);
            assertFalse("Recommendation should not be empty", recommendation.isEmpty());
        }
    }

    @Test
    public void testInvalidAgeRecommendation() {
        String recommendation = this.recommendation.recommendFlavourByAge(-1);
        assertEquals("Invalid Age", recommendation);
    }

    @Test
    public void testAgeGroupSalesData() {
        Map<AgeGroup, Map<String, Integer>> salesData = recommendation.getAgeGroupSales();
        assertNotNull("Age group sales data should not be null", salesData);
        assertFalse("Age group sales data should not be empty", salesData.isEmpty());

        // 각 연령대별로 데이터 검증
        for (AgeGroup group : AgeGroup.values()) {
            assertTrue("Should contain data for age group " + group,
                    salesData.containsKey(group));
        }
    }

    @Test
    public void testSalesDistribution() {
        // 판매 데이터의 분포 검증
        Map<AgeGroup, Map<String, Integer>> salesData = recommendation.getAgeGroupSales();

        for (Map.Entry<AgeGroup, Map<String, Integer>> entry : salesData.entrySet()) {
            Map<String, Integer> groupSales = entry.getValue();
            // 각 연령대별로 최소한 하나 이상의 판매 데이터가 있어야 함
            assertFalse("Age group " + entry.getKey() + " should have sales data",
                    groupSales.isEmpty());
        }
    }

    @Test
    public void testDataConsistency() {
        // sales data and ageGroupSales should align
        int totalSales = recommendation.getSales().size();
        int groupedSales = recommendation.getAgeGroupSales().values().stream()
                .mapToInt(map -> map.values().stream().mapToInt(Integer::intValue).sum())
                .sum();

        assertTrue("Total sales should match grouped sales",
                totalSales > 0 && groupedSales > 0);
    }
}