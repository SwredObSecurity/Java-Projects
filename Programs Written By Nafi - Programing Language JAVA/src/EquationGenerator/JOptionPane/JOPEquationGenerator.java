package EquationGenerator.JOptionPane;
import javax.swing.JOptionPane;
import java.util.Random;

public class JOPEquationGenerator {
    public static void main(String [] args) {
        JOptionPane.showMessageDialog(null, """
                / means divide    +  means add   -  means  minus   *  means multiply
                DO YOU UNDERSTAND?""");
        var myRandom = new Random();
        int ans = 0, reply = 0;
        char opChr;
        String equation = "";
        String doMore;
            do {
                try {
                    for (int times = 0; times < 10; times++) {
                        int opInt = myRandom.nextInt(4) + 1;

                        if (opInt == 1) {
                            int No1 = myRandom.nextInt(1000);
                            int No2 = myRandom.nextInt(1000);
                            ans = No1 + No2;
                            opChr = '+';
                            equation = No1 + " " + opChr + " " + No2 + " ";
                        }
                        if (opInt == 2) {
                            int No1 = myRandom.nextInt(1000) + 1;
                            int No2 = myRandom.nextInt(1000) + 1;
                            ans = No1 - No2;
                            opChr = '-';
                            equation = No1 + " " + opChr + " " + No2 + " ";
                        }
                        if (opInt == 3) {
                            int No1 = myRandom.nextInt(30) + 1;
                            int No2 = myRandom.nextInt(30) + 1;
                            ans = No2 * No1;
                            opChr = '*';
                            equation = No2 + " " + opChr + " " + No1 + " ";
                        }
                        if (opInt == 4) {
                            int No1 = myRandom.nextInt(30);
                            int No2 = myRandom.nextInt(30);
                            if (No1 % No2 == 0 && No2 % No1 == 0 && No1 != 0 && No2 != 0) {
                                if (No2 > No1) {
                                    ans = No2 / No1;
                                    opChr = '/';
                                    equation = No2 + " " + opChr + " " + No1 + " ";
                                } else {
                                    ans = No1 / No2;
                                    opChr = '/';
                                    equation = No1 + " " + opChr + " " + No2 + " ";
                                }
                            } else {
                                equation = "There has been a generation problem on our side";
                            }
                        }
                        if (!(equation.equals("There has been a generation problem on our side"))) {
                            String replyStr;
                            do {
                                replyStr = JOptionPane.showInputDialog("What is " + equation + " ?");
                                if (replyStr == null) {
                                    System.exit(0);
                                }
                            } while (replyStr.isEmpty());
                                reply = Integer.parseInt(replyStr);
                        } else {
                            JOptionPane.showMessageDialog(null, "Error : "+equation);
                        }
                        if (!(equation.equals("There has been a generation problem on our side"))) {
                            if (reply == ans) {
                                JOptionPane.showMessageDialog(null, "Correct!");
                            } else {
                                JOptionPane.showMessageDialog(null, "Wrong! The correct answer to the equation: " + equation + " is " + ans + ".");
                            }
                        }
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Error : "+e.getLocalizedMessage());
                }
                do {
                    doMore = JOptionPane.showInputDialog("Do you want to do 10 more? (y/n)");
                    if (doMore == null) {
                        System.exit(0);
                    }
                } while (doMore.isEmpty());
            } while (doMore.equalsIgnoreCase("y"));
    }
}
