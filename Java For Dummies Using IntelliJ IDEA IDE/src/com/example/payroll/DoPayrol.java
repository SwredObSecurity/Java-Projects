//Java For Dummies Listing 13-8: Acknowledging with a try-catch Statement
package com.example.payroll;
import java.io.FileNotFoundException;
import static java.lang.System.out;
import java.util.Scanner;
import java.io.File;

public class DoPayrol {
    public static void main(String [] args) {
        out.println("Starting payroll ...");
        cutCheck();
        out.println("Payroll completed");
    }
    public static void cutCheck() {
        try {
            var diskScanner = new Scanner(new File("D:\\Java Coding Nafi\\Java For Dummies Using IntelliJ IDEA IDE\\src\\com\\example\\payroll\\Employee.txt"));
            String name = diskScanner.nextLine();
            double amountPaid = diskScanner.nextDouble();

            out.printf("Pay to the order of %s: $%,.2f\n", name, amountPaid);

            diskScanner.close();
        } catch (FileNotFoundException e) {
            out.println(e.getMessage());
        }
    }
}