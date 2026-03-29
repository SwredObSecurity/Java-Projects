package TimesTablesGame;
import static java.lang.System.out;
import static java.lang.System.in;
import java.util.Scanner;
import java.util.Random;

public class TimeTableGame {
    public static void main(String[] args) {
        var keyboard = new Scanner(in);
        var randomNo = new Random();
        int No1,No2,reply;
        char DoMore;
        do {
            for (int times = 0; times < 10; times++) {
                No1 = randomNo.nextInt(12)+1;
                No2 = randomNo.nextInt(12)+1;
                out.print("What is "+No1+" times "+No2+" ? ");
                reply = keyboard.nextInt();

                if (reply == No1*No2) {
                    out.println("Correct!");
                } else {
                    out.println("Wrong! The correct answer is: "+No1*No2);
                }
            }
            out.println("Do you want to do 10 more? (y/n)");
            DoMore = keyboard.findWithinHorizon(".", 0).charAt(0);
        } while (DoMore == 'y');

        keyboard.close();
    }
}