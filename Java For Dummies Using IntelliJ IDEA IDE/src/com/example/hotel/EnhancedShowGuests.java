//Java For Dummies Listing 11-3 : Get a Load o'That for Loop!
package com.example.hotel;
import static java.lang.System.out;
import java.io.IOException;
import java.util.Scanner;
import java.io.File;

public class EnhancedShowGuests {
    public static void main(String[] args) throws IOException {
        var diskScanner = new Scanner(new File("D:\\Java Coding Nafi\\Java For Dummies Using IntelliJ IDEA IDE\\src\\com\\example\\hotel\\GuestList.txt"));
        int[] guests = {diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt()};
        int roomNum = 0;

        out.println("Room\tGuests");

        for (int numGuests : guests) {
            out.print(roomNum++);
            out.print("\t");
            out.println(guests[numGuests]);
        }
    }
}