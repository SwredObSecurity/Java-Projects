package BookMarker.JOptionPane;

import javax.swing.JOptionPane;
import java.io.FileNotFoundException;
import java.io.PrintStream;

public class JOPBookMarker {
    public static void main(String[] args) throws FileNotFoundException {
        var diskWriter = new PrintStream("D:\\Java Coding Nafi\\Programs Written By Nafi - Programing Language JAVA\\src\\DataFiles\\BookMark - Sparx.txt");
        String reply;
        do {
            String input = JOptionPane.showInputDialog("Enter input");
            if (input == null) {
                System.exit(0);
            }
            while (input.isEmpty() || input.isBlank()) {
                input = JOptionPane.showInputDialog("Enter input\nCannot be empty");
                if (input == null) {
                    System.exit(0);
                }
            }
            if (input != null && input.equals("\\n")) {
                diskWriter.println();
            }
            if (input != null && (!input.equals("\\n"))){
                diskWriter.println(input);
            }
            reply = JOptionPane.showInputDialog("Want to do more?");
            if (reply == null) {
                System.exit(0);
            }
            while (reply.isEmpty() || reply.isBlank()) {
                reply = JOptionPane.showInputDialog("Want to do more?\nCannot be empty");
                if (reply == null) {
                    System.exit(0);
                }
            }
        } while (reply.equalsIgnoreCase("y"));
        diskWriter.close();
    }
}