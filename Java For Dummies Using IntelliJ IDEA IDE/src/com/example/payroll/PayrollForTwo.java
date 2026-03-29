//Java For Dummies Listing 8-6: Putting Subclasses to Good Use
package com.example.payroll;

public class PayrollForTwo {
    public static void main(String [] args) {
        var ftEmployee = new FullTimeEmployee();
        var ptEmployee = new PartTimeEmployee();

        ftEmployee.setName("Barry Burd");
        ftEmployee.setJobTitle("CEO");
        ftEmployee.setWeeklySalary(5000.00);
        ftEmployee.setBenefitDeduction(500.00);
        ftEmployee.cutCheck(ftEmployee.findPaymentAmount());
        System.out.println();

        ptEmployee.setName("Steve Surace");
        ptEmployee.setJobTitle("Driver");
        ptEmployee.setHourlyRate(7.53);
        ptEmployee.cutCheck(ptEmployee.findPaymentAmount(10));
    }
}