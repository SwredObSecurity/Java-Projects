//Java For Dummies Listing 9-5: The Nice Temperature Class
package com.example.weather;
import static java.lang.System.out;

public class TemperatureNice extends Temperature {
    public TemperatureNice(){
        super();
    }

    public TemperatureNice(double number) {
        super(number);
    }

    public TemperatureNice(TempScale scale) {
        super(scale);
    }

    public TemperatureNice(double number, TempScale scale) {
        super(number, scale);
    }

    public void Display() {
        out.printf("%5.2f degrees %s\n", getNumber(), getScale());
    }
}