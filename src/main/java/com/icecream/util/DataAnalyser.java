package com.icecream.util;

import com.icecream.model.AgeGroup;
import com.icecream.model.Sale;
import java.util.*;

public class DataAnalyser {
    public static Map<String, Integer> analyzeAgeGroupTrends(List<Sale> sales) {
        Map<String, Integer> trends = new HashMap<>();

        for (Sale sale : sales) {
            String ageGroup = AgeGroup.fromAge(sale.getCustomerAge()).getRange();
            trends.merge(ageGroup, sale.getQuantity(), Integer::sum);
        }

        return trends;
    }
}