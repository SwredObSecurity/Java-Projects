import java.util.Scanner;

public class KeepingMoreKidsQuiet {
    public static void main(String[]args) {
        var keyboard = new Scanner(System.in);
        int gumballs;
        int kids;
        int gumballsPerKid;

        System.out.print("How many gumballs? How many kids?");
        gumballs = keyboard.nextInt();
        kids = keyboard.nextInt();

        gumballsPerKid = gumballs / kids;
        System.out.println("Each kid gets "+gumballsPerKid+" gumballs.");

        keyboard.close();
    }
}
