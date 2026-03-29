/*
 *Before you compile this code,
 *you must fill in the blanks.
 */

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class _____________ {

    public static void main(String[]args) throws FileNotFoundException {

        var diskScanner = new Scanner(new File("__________"));

        ______ = diskScanner.nextInt();
        ______ = diskScanner.nextDouble();
        ______ = diskScanner.nextLine();
        ______ = diskScanner.findWithinHorizon(".", 0).charAt(0);

//Etc

        diskScanner.close();
    }
}