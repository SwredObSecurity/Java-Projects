import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[]args) {
        var keyboard = new Scanner(System.in);
        double celsius, fahreinheit;

        System.out.println("Enter the Celsius Temperature:");
        celsius = keyboard.nextDouble();

        fahreinheit = 9.0 / 5.0 * celsius + 32.0;

        System.out.println("Room Temperature?");
        System.out.println(fahreinheit == 69.8);

        keyboard.close();
    }
}
