package Calculator;
import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        do {

            // taking input from the user using the Scanner
            // class
            System.out.print("Enter the first and the Second number : ");
            double a = keyboard.nextDouble();
            double b = keyboard.nextDouble();

            // selecting the operand for the calculations
            System.out.print("""
            Choose and Enter the type of operation
            you want to perform (+, -, *, /, %)\s""");
            char op = keyboard.findWithinHorizon(".", 0).charAt(0);
            double ans = 0;
            // addition
            if (op == '+') {
                ans = a + b;
                // subtraction
            }
            else if (op == '-') {
                ans = a - b;
                // multiplication
            }
            else if (op == '*') {
                ans = a * b;
                // modulo
            }
            else if (op == '%') {
                ans = a % b;
                // division
            }
            else if (op == '/') {
                ans = a / b;
            }

            // printing the final result
            System.out.println("Your answer is : " + ans);
            System.out.print("\nDo another? ");
        } while (keyboard.findWithinHorizon(".", 0).charAt(0) == 'y');

    }
}
