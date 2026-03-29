//Java For Dummies Listing 11-4: Do You Have a Room?
package com.example.hotel;
import static java.lang.System.*;
import java.util.Scanner;
import java.io.*;

public class FindVacancy {
    public static void main(String [] args) throws IOException {
        int[] guests = new int[10];
        int roomNum;

        var diskScanner = new Scanner(new File("D:\\Java Coding Nafi\\Java For Dummies Using IntelliJ IDEA IDE\\src\\com\\example\\hotel\\GuestList.txt"));
        for (roomNum = 0;roomNum < 10;roomNum++) {
            guests[roomNum] = diskScanner.nextInt();
        }
        diskScanner.close();

        roomNum = 0;
        while (roomNum < 10 && guests[roomNum] != 0) {
            roomNum++;
        }

        if (roomNum == 10){
            out.println("Sorry, no vacancy");
        } else {
            out.print("How many people for "+roomNum+"?");

            var keyboard = new Scanner(in);
            guests[roomNum] = keyboard.nextInt();
            keyboard.close();

            var diskWriter = new PrintStream("GuestList.txt");
            for (roomNum = 0;roomNum < 10;roomNum++) {
                diskWriter.print(guests[roomNum]+" ");
            }
            diskWriter.close();
        }
    }
}