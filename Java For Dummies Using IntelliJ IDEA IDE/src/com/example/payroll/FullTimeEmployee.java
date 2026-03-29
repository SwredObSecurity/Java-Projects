//Java For Dummies Listing 8-3: What Is a FullTimeEmployee
//and
//Java For Dummies Listing 9-8: Look, I Have a Constructor (Edits Listing 8-3)
package com.example.payroll;

public class FullTimeEmployee extends Employee {
    private double weeklySalary;
    private double benefitDeduction;

    public FullTimeEmployee(double weeklySalary){
        this.weeklySalary = weeklySalary;
    }

    public FullTimeEmployee() {
        super();
    }

    public double findPaymentAmount() {
        return weeklySalary - benefitDeduction;
    }

    public double getWeeklySalary() {
        return weeklySalary;
    }

    public void setWeeklySalary(double weeklySalary) {
        this.weeklySalary = weeklySalary;
    }

    public double getBenefitDeduction() {
        return benefitDeduction;
    }

    public void setBenefitDeduction(double benefitDeduction) {
        this.benefitDeduction = benefitDeduction;
    }
}