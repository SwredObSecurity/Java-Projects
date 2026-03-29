package BookMarker;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Scanner;

public class BookMarker {
    public static void main(String[] args) throws FileNotFoundException {
        var diskWriter = new PrintStream("D:\\Java Coding Nafi\\Programs Written By Nafi - Programing Language JAVA\\src\\DataFiles\\BookMark - Sparx.txt");
        var keyboard = new Scanner(System.in);
        String reply;
        do {
            System.out.print("Enter input ");
            String input = keyboard.next();
            if (input.equals("\\n")) {
                diskWriter.println();
            }
            if (!(input.equals("\\n"))){
                diskWriter.println(input);
            }
            System.out.print("Want to do more? ");
            reply = keyboard.next();
        } while (reply.equalsIgnoreCase("y"));
        diskWriter.close();
    }
}
