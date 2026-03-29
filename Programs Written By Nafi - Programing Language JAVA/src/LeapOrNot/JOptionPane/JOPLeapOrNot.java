package LeapOrNot.JOptionPane;

import javax.swing.JOptionPane;

public class JOPLeapOrNot {
    public static void main(String[] args) {
        String yearStr = JOptionPane.showInputDialog("What year is it?");
        while (yearStr == null || yearStr.isEmpty()) {
            yearStr = JOptionPane.showInputDialog("""
                    What year is it?
                    Cannot be empty!!!""");
        }
        int year = Integer.parseInt(yearStr);
        if (year % 4 == 0) {
            JOptionPane.showMessageDialog(null, "It is a leap year");
        } else {
            JOptionPane.showMessageDialog(null, "It is not a leap year");
        }
    }
}