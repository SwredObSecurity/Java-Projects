import java.util.Scanner;
public class MakeChange {
    public static void main(String[]args) {
        var keyboard = new Scanner(System.in);
        int quarters, dimes, nickels, cents;
        int whatsleft, total;

        System.out.print("How many cents do you have?");
        total=keyboard.nextInt();

        quarters = total / 25;
        whatsleft = total % 25;

        dimes = whatsleft / 10;
        whatsleft = whatsleft % 10;

        nickels = whatsleft / 5;
        whatsleft = whatsleft % 5;

        cents = whatsleft;

        System.out.println();
        System.out.println("From " + total +" cents you get");
        System.out.println(quarters +" quarters");
        System.out.println(dimes +" dimes");
        System.out.println(nickels +" nickels");
        System.out.println(cents +" cents");

        keyboard.close();
    }
}
