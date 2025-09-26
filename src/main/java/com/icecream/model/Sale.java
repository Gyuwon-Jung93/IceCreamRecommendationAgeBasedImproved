// src/main/java/com/icecream/model/Sale.java
package com.icecream.model;

import java.time.LocalDateTime;

public class Sale {
    private String flavour;
    private int quantity;
    private int customerAge;
    private LocalDateTime purchaseDate;

    public Sale(String flavour, int quantity, int customerAge) {
        this.flavour = flavour;
        this.quantity = quantity;
        this.customerAge = customerAge;
        this.purchaseDate = LocalDateTime.now();
    }

    // Getters and Setters
    public String getFlavour() { return flavour; }
    public int getQuantity() { return quantity; }
    public int getCustomerAge() { return customerAge; }
    public LocalDateTime getPurchaseDate() { return purchaseDate; }
}
