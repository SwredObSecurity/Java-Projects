package Calculator;
import java.util.Scanner;
import static java.lang.System.out;

public class Calculator3 {

    public static void main(String[] args) {
        var keyboard = new Scanner(System.in);

        do {
            out.println("Enter your equation with gaps separating each character. You must not put a space between digits and point if it is a decimal number. And only use these compatible operations: *, +, -, /. Example: 4.3 - 2.3 .");

            String equation = keyboard.nextLine();  // Read the entire equation as a string

            // Check if the input contains spaces between characters
            if (!equation.contains(" ")) {
                out.println("Please use spaces.");
                continue;  // Skip this iteration if the input is invalid
            }

            // Split the input by spaces
            String[] parts = equation.split(" ");
            if (parts.length != 3) {
                out.println("Invalid input format. Please use the correct format: number operator number.");
                continue;
            }

            // Parse the numbers and operator
            double num1;
            double num2;
            char op = parts[1].charAt(0);

            try {
                num1 = Double.parseDouble(parts[0]);
                num2 = Double.parseDouble(parts[2]);
            } catch (NumberFormatException e) {
                out.println("Invalid number format.");
                continue;
            }

            // Ensure the operator is one of the allowed ones
            if (op != '*' && op != '/' && op != '-' && op != '+') {
                out.println("Please use a valid operation: *, +, -, or /.");
                continue;  // Skip to the next iteration if the operator is not valid
            }

            double ans;

            // Perform the operation based on the operator
            switch (op) {
                case '/':
                    if (num2 == 0) {
                        out.println("Cannot divide by zero.");
                    } else {
                        ans = num1 / num2;
                        out.println("The answer is: " + ans);
                    }
                    break;
                case '*':
                    ans = num1 * num2;
                    out.println("The answer is: " + ans);
                    break;
                case '-':
                    ans = num1 - num2;
                    out.println("The answer is: " + ans);
                    break;
                case '+':
                    ans = num1 + num2;
                    out.println("The answer is: " + ans);
                    break;
            }

            out.println("Do you want to use the calculator again? (y/n)");
        } while (keyboard.next().charAt(0) == 'y');
    }
}
