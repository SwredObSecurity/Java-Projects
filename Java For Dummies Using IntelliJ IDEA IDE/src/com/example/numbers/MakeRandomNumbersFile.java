//Java For Dummies Listing 11-7: Generate a File of Numbers
package com.example.numbers;
import java.io.PrintStream;
import java.io.IOException;
import java.util.Random;

public class MakeRandomNumbersFile {
    public static void main(String [] args) throws IOException{

        var generator = new Random();

        if (args.length < 2) {
            System.out.println("Usage: MakeRandomNumbersFile filename number");
            System.exit(1);
        }

        var printOut = new PrintStream(args[0]);
        int numLines = Integer.parseInt(args[1]);

        for (int count = 1;count <= numLines;count++) {
            printOut.println(generator.nextInt(10)+1);
        }

        printOut.close();
    }
}