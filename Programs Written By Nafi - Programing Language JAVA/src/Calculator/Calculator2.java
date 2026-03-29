package Calculator;
import static java.lang.System.out;
import static java.math.RoundingMode.HALF_UP;
import java.math.MathContext;
import java.math.BigDecimal;
import java.util.*;

public class Calculator2 {

    public static void main(String[]args) {

        var keyboard = new Scanner(System.in);

        do {
            out.print("""
            How many digits should the entire answer have?\s""");
            var roundUpTo = keyboard.nextInt();
            out.println("""
            Enter your equation with gaps separating each character.
            You must not put a space between digits and point if it is a decimal number.
            And only use these compatible operations: *, +, -, /.\s
            Example: 4.3 - 2.3 .""");


            MathContext mc = new MathContext(roundUpTo, HALF_UP);
            BigDecimal ans;
            var num1 = new BigDecimal(keyboard.nextDouble());
            char op = keyboard.next().charAt(0);
            var num2 = new BigDecimal(keyboard.nextDouble());

            if (op != '*' && op != '/' && op != '-' && op != '+') {
                out.println("I don't understand the operation.");
            }

            if (op == '/') {
                ans = num1.divide(num2, mc);
                out.println("The answer is: "+ans);
            }

            if (op == '*') {
                ans = num1.multiply(num2, mc);
                out.println("The answer is : "+ans);

            }

            if (op == '-') {
                ans = num1.subtract(num2, mc);
                out.println("The answer is : "+ans);
            }

            if (op == '+') {
                ans = num1.add(num2, mc);
                out.println("The answer is : "+ans);
            }

            out.println("Do you want to use the calculator again? (y/n)");
        } while (keyboard.findWithinHorizon(".", 0).charAt(0) == 'y');
    }
}