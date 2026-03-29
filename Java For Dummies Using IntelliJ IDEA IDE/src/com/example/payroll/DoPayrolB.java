//Java For Dummies Listing 13-9: A Method Admits Its Shortcomings
package com.example.payroll;
import static java.lang.System.out;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.File;

public class DoPayrolB {
    public static void main(String [] args) {
        out.println("Starting payroll...");
        try {
            cutCheck();
            out.println("Payroll complete.");
        } catch (FileNotFoundException e) {
            out.println(e.getMessage());
        }
    }

    public static void cutCheck() throws FileNotFoundException {
        var diskScanner = new Scanner(new File("D:\\Java Coding Nafi\\Java For Dummies Using IntelliJ IDEA IDE\\src\\com\\example\\payroll\\EmployeeInfo.txt"));
        final String format = "Pay to the order of %s: $%,.2f\n";
        String name = diskScanner.nextLine();
        double amountPaid = diskScanner.nextDouble();

        out.printf(format, name, amountPaid);

        diskScanner.close();
    }
}