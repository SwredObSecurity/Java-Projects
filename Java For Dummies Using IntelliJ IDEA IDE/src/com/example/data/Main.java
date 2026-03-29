//Java For Dummies Listing 15-5: Getting the Most out of Your Interfaces
package com.example.data;

public class Main {
    public static void main(String [] args) {
        double [] numbers = {21.7, 68.3, 5.5};
        var column = new ColumnOfNumbers(numbers);
        displayMe(column);
        sumarizeMe(column);

        var table = new Table("D:\\Java Coding Nafi\\Java For Dummies Using IntelliJ IDEA IDE\\src\\com\\example\\data\\Table.txt");

        displayMe(table);
        sumarizeMe(table);
    }

    static void displayMe(Displayable displayable) {
        displayable.display();
        System.out.println();
    }

    static void sumarizeMe(Summarizable summarizable) {
        System.out.println(summarizable.summarize());
        System.out.println();
    }
}