//Java For Dummies Listing 9-6: Using The TemperatureNice Class
package com.example.weather;

public class UseTemperatureNice {
    public static void main(String [] args) {

        var temp = new TemperatureNice();
        temp.setNumber(70.0);
        temp.setScale(TempScale.FAHRENHEIT);
        temp.Display();

        temp = new TemperatureNice(32.0);
        temp.Display();

        temp = new TemperatureNice(TempScale.CELSIUS);
        temp.Display();

        temp = new TemperatureNice(2.73, TempScale.KELVIN);
        temp.Display();

    }
}