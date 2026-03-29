//Java For Dummies Listing 11-2 (Edited By Nafi Mia): Using an Array Initializer
package com.example.hotel;
import static java.lang.System.out;
import java.io.IOException;
import java.util.Scanner;
import java.io.File;

public class ShorterShowGuests {
    public static void main(String [] args) throws IOException {
        var diskScanner = new Scanner(new File("D:\\Java Coding Nafi\\Java For Dummies Using IntelliJ IDEA IDE\\src\\com\\example\\hotel\\GuestList.txt"));
        int[] guests = {diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt(), diskScanner.nextInt()};

        out.println("Room\tGuests");

        for (int roomNum = 0;roomNum < 10; roomNum++) {
            out.print(roomNum);
            out.print("\t");
            out.println(guests[roomNum]);
        }
    }
}