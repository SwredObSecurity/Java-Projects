//Java For Dummies Listing 4-8: Assignment Operators

import static java.lang.System.out;

public class UseAssignmentOperators {
    public static void main(String[] args) {
        int numberOfBunnies = 27, numberExtra = 53;

        numberOfBunnies += 1;
        out.println(numberOfBunnies);

        numberOfBunnies += 5;
        out.println(numberOfBunnies);

        numberOfBunnies += numberExtra;
        out.println(numberOfBunnies);

        numberOfBunnies *= 2;
        out.println(numberOfBunnies);

        out.println(numberOfBunnies -= 7);

        out.println(numberOfBunnies = 100);
    }
}