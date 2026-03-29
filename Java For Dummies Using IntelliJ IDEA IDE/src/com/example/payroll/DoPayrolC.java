//Java For Dummies Listing 13-10: Using Two Files
package com.example.payroll;
import static java.lang.System.out;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.File;

public class DoPayrolC {
    public static void main(String [] args) {
        out.println("Starting payroll...");
        try {
            cutCheck();
            out.println("Payroll complete...");
        } catch (FileNotFoundException e) {
            out.println(e.getMessage());
        }
    }

    public static void cutCheck() throws FileNotFoundException {
        var diskScanner = new Scanner(new File("D:\\Java Coding Nafi\\Java For Dummies Using IntelliJ IDEA IDE\\src\\com\\example\\payroll\\EmployeeInfo.txt"));
        var diskScanner2 = new Scanner(new File("D:\\Java Coding Nafi\\Java For Dummies Using IntelliJ IDEA IDE\\src\\com\\example\\payroll\\LegalInfo.txt"));
        final String format ="Pay to the order of %s: $%,.2f\n";
        String name = diskScanner.nextLine();
        double amountPaid = diskScanner.nextDouble();
        String disclaimer = diskScanner2.nextLine();

        out.printf(format, name, amountPaid);
        out.println(disclaimer);

        diskScanner.close();
        diskScanner2.close();
    }
}