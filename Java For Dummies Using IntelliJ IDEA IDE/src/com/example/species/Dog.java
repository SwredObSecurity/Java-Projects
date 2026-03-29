//Java For Dummies Listing 15-8: It's a Dog's Life
package com.example.species;

public class Dog extends HousePet{
    int walksPerDay;

    public Dog(String name, double weight, int walksPerDay) {
        super(name, weight, "Woof");
        this.walksPerDay = walksPerDay;
    }

    @Override
    public void howToCareFor() {
        System.out.print("Walk "+name);
        System.out.println(" "+walksPerDay+" times each day");
    }
}