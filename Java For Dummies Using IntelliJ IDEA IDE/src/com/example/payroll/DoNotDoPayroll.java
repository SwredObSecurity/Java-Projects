/*Java For Dummies Listing 13-7: Not Writing Payroll Checks
 *
 * This code does not compile
 */
package com.example.payroll;
import static java.lang.System.out;/*
import java.util.Scanner;
import java.io.File;*/

public class DoNotDoPayroll {
    public static void main(String [] args) {
        out.println("Starting payroll ...");
        doPayroll();
        out.println("Payroll completed");
    }
    public static void doPayroll() {
        /*var diskScanner = new Scanner(new File("D:\\Java Coding Nafi\\Java For Dummies Using IntelliJ IDEA IDE\\src\\com\\example\\payroll\\Employee.txt"));
        String name = diskScanner.nextLine();
        double amountPaid = diskScanner.nextDouble();

        out.printf("Pay to the order of %s: $%,.2f\n", name, amountPaid);

        diskScanner.close();*/
    }
}