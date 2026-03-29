import java.util.Scanner;
import static java.lang.System.out;

public class StateYourTerms {

    public static void main(String[]args) {
        var keyboard = new Scanner(System.in);
        String month;
        int numberOfDays = 0;
        boolean isLeapYear;

        out.print("Which Month");
        month = keyboard.next();

        switch (month) {
            case "January", "March", "May", "July", "August", "October", "December" -> numberOfDays = 31;
            case "April", "June", "September", "November" -> numberOfDays = 30;
            case "February" -> {
                out.print("Leap year (True/False)?");
                isLeapYear = keyboard.nextBoolean();
                if (isLeapYear) {
                    numberOfDays = 29;
                } else {
                    numberOfDays = 28;
                }
            }
        }
        out.print(numberOfDays);
        out.println(" days.");

        keyboard.close();
    }
}