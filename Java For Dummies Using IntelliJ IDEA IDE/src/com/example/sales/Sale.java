//Java For Dummies Listing 12-3: The Sale Class
package com.example.sales;

public class Sale {
    private String item;
    private double price;

    public Sale(String item, double price) {
        this.price = price;
        this.item = item;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}