//Java For Dummies Listing 15-9: How to Be a Cat
package com.example.species;

public class Cat extends HousePet{
    boolean isOutdoor;
    public Cat(String name, double weight, boolean isOutdoor){
        super(name, weight, "Meow");
        this.isOutdoor = isOutdoor;
    }

    @Override
    public void howToCareFor() {
        System.out.println
                (isOutdoor ? "Let " : "Do not let"+name+" outdoors");
    }
}