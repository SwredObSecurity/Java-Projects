package ReserveCoach.JOptionPane;

import java.io.FileNotFoundException;
import javax.swing.JOptionPane;
import java.io.PrintStream;

public class JOPReserveBus {
    public static void main(String[] args) throws FileNotFoundException {
        var diskWriter = new PrintStream("D:\\Java Coding Nafi\\Programs Written By Nafi - Programing Language JAVA\\src\\DataFiles\\BusDetails.txt");
        String input = JOptionPane.showInputDialog("Departure Location:");
        if (input == null) {
            System.exit(0);
        }
        while (input.isEmpty() || input.isBlank()){
            input = JOptionPane.showInputDialog("Departure Location:\nCannot be empty");
            if (input == null) {
                System.exit(0);
            }
        }
        diskWriter.println(input);

        input = JOptionPane.showInputDialog("Departure Time:");
        if (input == null) {
            System.exit(0);
        }
        while (input.isEmpty() || input.isBlank()){
            input = JOptionPane.showInputDialog("Departure Time:\nCannot be empty");
            if (input == null) {
                System.exit(0);
            }
        }
        diskWriter.println(input);

        input = JOptionPane.showInputDialog("Arrival Time:");
        if (input == null) {
            System.exit(0);
        }
        while (input.isEmpty() || input.isBlank()){
            input = JOptionPane.showInputDialog("Arrival Time:\nCannot be empty");
            if (input == null) {
                System.exit(0);
            }
        }
        diskWriter.println(input);

        input = JOptionPane.showInputDialog("Arrival Location:");
        if (input == null) {
            System.exit(0);
        }
        while (input.isEmpty() || input.isBlank()){
            input = JOptionPane.showInputDialog("Arrival Location:\nCannot be empty");
            if (input == null) {
                System.exit(0);
            }
        }
        diskWriter.println(input);

        input = JOptionPane.showInputDialog("How many people?");
        if (input == null) {
            System.exit(0);
        }
        while (input.isEmpty() || input.isBlank()){
            input = JOptionPane.showInputDialog("How many people?\nCannot be empty");
            if (input == null) {
                System.exit(0);
            }
        }
        diskWriter.println(input);
        diskWriter.close();

        System.out.println("Survey completed! Request will be processed.");
    }
}