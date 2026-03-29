//Java For Dummies Listing 15-10: You May Grow Up to Be a Fish
package com.example.species;

public class Fish extends HousePet{
    public Fish(String name, double weight) {
        super(name, weight, null);
    }
    @Override
    public void howToCareFor() {
        System.out.println("Feed "+name+" daily.");
    }
}
