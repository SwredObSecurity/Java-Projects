//Java For Dummies Listing 12-5: Living the Functional Way of Life
package com.example.sales;
import java.text.NumberFormat;
import java.util.ArrayList;

public class TallySalesAgain {
    public static void main(String [] args) {
        var sales = new ArrayList<Sale>();
        var currency = NumberFormat.getCurrencyInstance();

        fillTheList(sales);


        double total = sales.stream()
                .filter((sale) -> sale.getItem().equals("DVD"))
                .map((sale) -> sale.getPrice())
                .reduce(0.0, (price1, price2) -> price1+price2);
    }
    static void fillTheList(ArrayList<Sale> sales) {
        sales.add(new Sale("DVD", 15.00));
        sales.add(new Sale("Book", 12.00));
        sales.add(new Sale("DVD", 21.00));
        sales.add(new Sale("CD", 5.25));
    }
}
