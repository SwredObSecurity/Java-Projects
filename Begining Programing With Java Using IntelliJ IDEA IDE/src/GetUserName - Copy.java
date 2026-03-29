import java.util.Scanner;

/*
 * This code works correctly!
 */
public class GetUserName {
    public static void main(String[]args) {
        var keyboard = new Scanner(System.in);
        char symbol;

        symbol = keyboard.findWithinHorizon(".", 0).charAt(0);

        while (symbol != '@') {
            System.out.print(symbol);
            symbol = keyboard.findWithinHorizon(".", 0).charAt(0);
        }

        System.out.println();
        keyboard.close();
    }

}
