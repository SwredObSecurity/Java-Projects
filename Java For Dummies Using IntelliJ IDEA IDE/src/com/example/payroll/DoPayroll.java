//Java For Dummies Listing 8-2: Writing Payroll Checks
package com.example.payroll;
import java.io.IOException;
import java.util.Scanner;
import java.io.File;

public class DoPayroll {
    public static void main(String [] args) throws IOException {
        var diskScanner = new Scanner(new File("Employee.txt"));
        for (int empNum = 1;empNum <= 3;empNum++) {
            payOneEmployee(diskScanner);
        }
        diskScanner.close();
    }
    static void payOneEmployee(Scanner diskScanner) {
        var anEmployee = new Employee();

        anEmployee.setName(diskScanner.nextLine());
        anEmployee.setJobTitle(diskScanner.nextLine());
        anEmployee.cutCheck(diskScanner.nextDouble());
        diskScanner.nextLine();
    }
}
