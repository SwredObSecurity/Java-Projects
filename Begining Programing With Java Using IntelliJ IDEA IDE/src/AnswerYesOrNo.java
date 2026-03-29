import java.util.Random;
import java.util.Scanner;
import java.util.Random;
public class AnswerYesOrNo {
    public static void main(String[]args) {
        Scanner keyboard = new Scanner(System.in);
        Random myRandom = new Random();
        int randomNumber;

        System.out.println("Type in your question child:");
        keyboard.nextLine();

        randomNumber = myRandom.nextInt(10)+1;

        if (randomNumber > 5) {
            System.out.println("Yes, isn't it obvious?");
        } else {
            System.out.println("No,and don't ask again.");
        }
        keyboard.close();
    }
}
