package usernames;

import java.io.FileNotFoundException;
import static java.lang.System.out;
import java.util.Scanner;
import java.io.File;

public class VacanciesInReverse {

        public static void main(String[] args) throws FileNotFoundException {
            var diskScanner = new Scanner(new File("occupancy"));
            var guestsIn = new int[10];

            for (int roomNum = 0; roomNum < 10; roomNum++) {
                guestsIn[roomNum] = diskScanner.nextInt();
            }

            for (int roomNum = 0; roomNum >= 0; roomNum--) {
                if (guestsIn[roomNum] == 0) {
                    out.print("Room ");
                    out.print(roomNum);
                    out.print(" is vacant.");
                }
            }
            diskScanner.close();
        }
    }