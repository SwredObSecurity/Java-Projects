package ReserveLibraryBook.JOptionPane;

import static javax.swing.JOptionPane.showInputDialog;
import static javax.swing.JOptionPane.showMessageDialog;
import java.io.FileNotFoundException;
import java.io.PrintStream;

public class JOPReserveLibraryBook {
    public static void main(String[] args) throws FileNotFoundException {
        var diskWriter = new PrintStream("D:\\Java Coding Nafi\\Programs Written By Nafi - Programing Language JAVA\\src\\DataFiles\\BookRequest.txt");
        String input = showInputDialog("What is the name of the book you would like to reserve?");
        if (input == null) {
            System.exit(0);
        }
        while (input.isEmpty() || input.isBlank()) {
            input = showInputDialog("What is the name of the book you would like to reserve?\nCannot be empty");
            if (input == null) {
                System.exit(0);
            }
        }
        diskWriter.println(input);

        input = showInputDialog("What is the author of that book?");
        if (input == null) {
            System.exit(0);
        }
        while (input.isEmpty() || input.isBlank()) {
            input = showInputDialog("What is the author of that book?\nCannot be empty");
            if (input == null) {
                System.exit(0);
            }
        }
        diskWriter.println(input);

        input = showInputDialog("What year was that book published in?");
        if (input == null) {
            System.exit(0);
        }
        while (input.isEmpty() || input.isBlank()) {
            input = showInputDialog("What year was that book published in?\nCannot be empty");
            if (input == null) {
                System.exit(0);
            }
        }
        diskWriter.println(input);

        input = showInputDialog("Where do you want the book to be delivered to?");
        if (input == null) {
            System.exit(0);
        }
        while (input.isEmpty() || input.isBlank()) {
            input = showInputDialog("Where do you want the book to be delivered to?\nCannot be empty");
            if (input == null) {
                System.exit(0);
            }
        }
        diskWriter.println(input);

        input = showInputDialog("Any other details");
        if (input == null) {
            System.exit(0);
        }
        while (input.isEmpty() || input.isBlank()) {
            input = showInputDialog("Any other details\nCannot be empty");
            if (input == null) {
                System.exit(0);
            }
        }
        diskWriter.println(input);
        diskWriter.close();

        showMessageDialog(null,"Survey completed\nYour book shall be delivered.");
    }
}