package ReserveLibraryBook;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Scanner;

public class ReserveLibraryBook {
    public static void main(String[] args) throws FileNotFoundException {
        var keyboard = new Scanner(System.in);
        var diskWriter = new PrintStream("D:\\Java Coding Nafi\\Programs Written By Nafi - Programing Language JAVA\\src\\DataFiles\\BookRequest.txt");
        System.out.print("What is the name of the book you would like to reserve? ");
        diskWriter.println(keyboard.nextLine());

        System.out.print("\nWhat is the author of that book? ");
        diskWriter.println(keyboard.nextLine());

        System.out.print("\nWhat year was that book published in? ");
        diskWriter.println(keyboard.nextLine());

        System.out.print("\nWhere do you want the book to be delivered to? ");
        diskWriter.println(keyboard.nextLine());

        System.out.print("\nAny other details: ");
        diskWriter.println(keyboard.nextLine());

        keyboard.close();
        diskWriter.close();

        System.out.println("Survey completed\nYour book shall be delivered.");
    }
}