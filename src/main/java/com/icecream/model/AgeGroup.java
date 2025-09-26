
// src/main/java/com/icecream/model/AgeGroup.java
package com.icecream.model;

public enum AgeGroup {
    CHILDREN("1-20"),
    YOUNG_ADULT("21-30"),
    ADULT("31-50"),
    SENIOR("51-60"),
    ELDERLY("60+");

    private final String range;

    AgeGroup(String range) {
        this.range = range;
    }

    public String getRange() {
        return range;
    }

    public static AgeGroup fromAge(int age) {
        if (age <= 20) return CHILDREN;
        if (age <= 30) return YOUNG_ADULT;
        if (age <= 50) return ADULT;
        if (age <= 60) return SENIOR;
        return ELDERLY;
    }
}