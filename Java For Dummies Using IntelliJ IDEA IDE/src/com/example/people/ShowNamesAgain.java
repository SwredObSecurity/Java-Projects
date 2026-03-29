//Java For Dummies Listing 12-2: Iterating through a Collection
package com.example.people;
import static java.lang.System.out;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import java.io.File;

public class ShowNamesAgain{
    public static void main(String [] args) throws IOException {
        var people = new ArrayList<String>();
        var diskScanner = new Scanner(new File("D:\\Java Coding Nafi\\Java For Dummies Using IntelliJ IDEA IDE\\src\\com\\example\\people\\names.txt"));

        while (diskScanner.hasNext()) {
            people.add(diskScanner.nextLine());
        }

        people.removeFirst();  //Was written as people.remove(0); but turned into people.removeFirst(); as it was simpler
        people.add(2, "Jim Newton");

        Iterator<String> iterator = people.iterator();
        while (iterator.hasNext()) {
            out.println(iterator.next());
        }

        diskScanner.close();
    }
}