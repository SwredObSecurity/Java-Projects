package Calculator.JOptionPane;
import javax.swing.JOptionPane;

public class JOptionPaneCalculator {
    public static void main(String[] args) {
            double num1 = 0, num2 = 0;
            boolean varIsNotNull;
            String DoMore;
            do {
                JOptionPane.showMessageDialog(null, """
                                \s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\s\sInstructions
                             
                                Input the 1st number in the next Dialogue
                                Input the Operation in the next Dialogue
                                Input the 2nd number in the next Dialogue
                                The next Dialogue shows the answer to the equation
                                Then a Dialogue asks whether you want to use the calculator again
                                Understood?""");
                JOptionPane.showMessageDialog(null, """
                        The answer we give to an equation may not be accurate\s\s\s
                        Understood?""");
                String num1Str = JOptionPane.showInputDialog("Input the 1st number of the equation");
                if (num1Str == null){
                    cancel();
                }
                while (num1Str.isEmpty()) {
                    num1Str = JOptionPane.showInputDialog("""
                                Input the 1st number of the equation
                                Cannot be empty!!!""");
                    if (num1Str == null){
                        cancel();
                    }
                }
                String op = JOptionPane.showInputDialog("Enter the operation of the equation (+,-,*,/)");
                if (op == null) {
                    cancel();
                }
                while (op.isEmpty()) {
                    op = JOptionPane.showInputDialog("""
                            Enter the operation of the equation (+,-,*,/)
                            Cannot be empty!!!""");
                    if (op == null) {
                        cancel();
                    }
                }
                String num2Str = JOptionPane.showInputDialog("Input the 2nd number of the equation");
                if (num2Str == null) {
                    cancel();
                }
                while (num2Str.isEmpty()) {
                    num2Str = JOptionPane.showInputDialog("""
                                Input the 2nd number of the equation
                                Cannot be empty""");
                    if (num2Str == null) {
                        cancel();
                    }
                }
                varIsNotNull = ((num1Str != null)&& (!num1Str.isEmpty())) && ((num2Str != null)&& (!num2Str.isEmpty()));
                if (varIsNotNull) {
                    num1 = Double.parseDouble(num1Str);
                    num2 = Double.parseDouble(num2Str);
                }

                double ans = 0;
                String ansStr = ".";
                if (varIsNotNull) {
                    switch (op) {
                        case "/" -> ans = num1 / num2;
                        case "*" -> ans = num1 * num2;
                        case "+" -> ans = num1 + num2;
                        case "-" -> ans = num1 - num2;
                        default -> ansStr = null;
                    }
                }

                if (ansStr != null) {
                    if (varIsNotNull) {
                        ansStr = "The answer is: " + ans;
                        JOptionPane.showMessageDialog(null, ansStr);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Error: Invalid input try again.");
                }
                DoMore = JOptionPane.showInputDialog("Use Calculator again (y/n)");
                if (DoMore == null) {
                    cancel();
                }
                while (DoMore.isEmpty()) {
                    DoMore = JOptionPane.showInputDialog("""
                               Use Calculator again (y/n)
                               Cannot be empty!!!""");
                    if (DoMore == null) {
                        cancel();
                    }
                }
            } while (DoMore.equalsIgnoreCase("y"));
    }
    public static void cancel() {
        System.exit(0);
    }
}