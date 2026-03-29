package TimesTablesGame.JOptionPane;
import javax.swing.JOptionPane;
import java.util.Random;

public class JOPTimeTableGame {
    public static void main(String[] args) {
        var randomNo = new Random();
        int No1,No2,reply;
        String DoMore = "";
        do {
            try {
                for (int count = 0; count < 10; count++) {
                    No1 = randomNo.nextInt(12) + 1;
                    No2 = randomNo.nextInt(12) + 1;
                    String replyStr;
                    do {
                        replyStr = JOptionPane.showInputDialog("What is " + No1 + " times " + No2 + " ?");
                        if (replyStr == null) {
                            System.exit(0);
                        }
                    } while (replyStr.isEmpty());
                    reply = Integer.parseInt(replyStr);


                    if (reply == No1 * No2) {
                        JOptionPane.showMessageDialog(null, "Correct");
                    } else {
                        JOptionPane.showMessageDialog(null, "Wrong! The correct answer is: " + No1 * No2);
                    }
                }
                do {
                    DoMore = JOptionPane.showInputDialog("Do you want to do 10 more? (y/n)");
                    if (DoMore == null) {
                        System.exit(0);
                    }
                } while (DoMore.isEmpty());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,"Error: "+e.getMessage());
            }
        } while (DoMore.equalsIgnoreCase("y"));
    }
}