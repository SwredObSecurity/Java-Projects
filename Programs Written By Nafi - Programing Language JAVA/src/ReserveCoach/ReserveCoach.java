package ReserveCoach;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ReserveCoach {
    public static void main(String[] args) throws FileNotFoundException {
        var keyboard = new Scanner(System.in);
        var diskScanner = new Scanner(new File("D:\\Java Coding Nafi\\Programs Written By Nafi - Programing Language JAVA\\src\\DataFiles\\Filenames2.txt"));
        var fileNames = new ArrayList<String>();
        for (int count = 0; diskScanner.hasNextLine(); count++) {
            fileNames.add(count, diskScanner.nextLine());
        }
        diskScanner.close();
        for (int count = 0; count < fileNames.size(); count++) {
            var coach = new Coach();
            coach.getData(new File(fileNames.get(count)));
            coach.display(false,count);
        }
        System.out.println("\nWhich coach have picked to choose? ");
        int a = keyboard.nextInt();
        var bus = new Coach();
        bus.getData(new File(fileNames.get(a)));
        System.out.println("Your coach has been booked!");
    }
}