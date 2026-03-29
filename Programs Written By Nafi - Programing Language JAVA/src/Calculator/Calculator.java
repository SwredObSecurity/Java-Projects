package Calculator;
import java.util.Scanner;
import static java.lang.System.out;

public class Calculator {

    public static void main(String[]args) {

        var keyboard = new Scanner(System.in);
        double a;
        double b;
        double ans = 0;
        boolean add;
        boolean subtract;
        boolean divide;
        boolean multiply;

        out.println("Type two numbers that you would want to add, subtract, divide, or times with a gap separating them.");

        a = keyboard.nextDouble();
        b = keyboard.nextDouble();

        out.println("Are you going to add these numbers? Write true or false.");
        add = keyboard.nextBoolean();

        if (add) {
            ans = a + b;
        }

        out.println("Are you going to subtract these numbers? Write true or false.");
        subtract = keyboard.nextBoolean();

        if (subtract) {
            ans = a - b;
        }

        out.println("Are you going to divide these numbers? Write true or false.");
        divide = keyboard.nextBoolean();

        if (divide) {
            ans = a / b;
        }

        out.println("Are you going to multiply these numbers? Write true or false.");
        multiply = keyboard.nextBoolean();

        if (multiply) {
            ans = a * b;
        }

        out.println("The answer to the equation is "+ans+".");
    }
}