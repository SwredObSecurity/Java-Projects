//Java For Dummies Listing 15-4: Another Class Implements the Interfaces
package com.example.data;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;

public class Table implements Displayable, Summarizable{
    Scanner diskFile;
    ArrayList<String> lines = new ArrayList<>();

    public Table(String fileName) {
        try {
            diskFile = new Scanner(new File(fileName));

        } catch (FileNotFoundException e) {
            String A = e.getMessage(); //I had to store the message in a variable because of a warning
        }
        if (diskFile != null) { // This If Statement was written by IntelliJ for warning was produced
            while (diskFile.hasNextLine()) {
                lines.add(diskFile.nextLine());
            }
        } // This If Statement was written by IntelliJ
    }
    @Override
    public void display() {
        for (String line : lines) {
            System.out.println(line);
        }
    }

    @Override
    public String summarize() {
        return lines.getFirst(); //return lines.get(0); was turned into return lines.getFirst();
    }
}