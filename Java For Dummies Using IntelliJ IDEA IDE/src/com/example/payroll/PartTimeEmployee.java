//Java For Dummies Listing 8-5: What Is a PartTimeEmployee
package com.example.payroll;

public class PartTimeEmployee extends Employee {
    private double hourlyRate;

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public double findPaymentAmount(int hours) {
        return hourlyRate * hours;
    }
}