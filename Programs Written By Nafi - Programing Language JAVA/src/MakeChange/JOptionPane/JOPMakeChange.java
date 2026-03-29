package MakeChange.JOptionPane;
import javax.swing.JOptionPane;

public class JOPMakeChange {
    public static void main(String[] args) {
        String DoMore;
        do {
            String replyStr = JOptionPane.showInputDialog("How many pounds do you have?");
            while (replyStr.isEmpty()) {
                replyStr = JOptionPane.showInputDialog("How many pounds do you have?\nCannot be empty");
            }
            double reply = Double.parseDouble(replyStr);
            int total = (int) (100 * reply);

            int n50 = total / 5000;
            int whatIsLeft = total % 5000;

            int n20 = whatIsLeft / 2000;
            whatIsLeft = whatIsLeft % 2000;

            int n10 = whatIsLeft / 1000;
            whatIsLeft = whatIsLeft % 1000;

            int n5 = whatIsLeft / 500;
            whatIsLeft = whatIsLeft % 500;

            int c200 = whatIsLeft / 200;
            whatIsLeft = whatIsLeft % 200;

            int c100 = whatIsLeft / 100;
            whatIsLeft = whatIsLeft % 100;

            int c50 = whatIsLeft / 50;
            whatIsLeft = whatIsLeft % 50;

            int c20 = whatIsLeft / 20;
            whatIsLeft = whatIsLeft % 20;

            int c10 = whatIsLeft / 10;
            whatIsLeft = whatIsLeft % 10;

            int c5 = whatIsLeft / 5;
            whatIsLeft = whatIsLeft % 5;

            int c2 = whatIsLeft / 2;
            whatIsLeft = whatIsLeft % 2;

            int c1 = whatIsLeft;

            JOptionPane.showMessageDialog(null, "From £" + reply + " you get:\n"
                    + n50 + " £50 notes\n"
                    + n20 + " £20 notes\n"
                    + n10 + " £10 notes\n"
                    + n5 + " £05 notes\n"
                    + c200 + " £02 coins\n"
                    + c100 + " £01 coins\n"
                    + c50 + " 50p coins\n"
                    + c20 + " 20p coins\n"
                    + c10 + " 10p coins\n"
                    + c5 + " 05p coins\n"
                    + c2 + " 02p coins\n"
                    + c1 + " 01p coins\n");
            do {
                DoMore = JOptionPane.showInputDialog("Want use again? (y/n)");
            } while (DoMore.isEmpty());
        } while (DoMore.equalsIgnoreCase("y"));
    }
}
