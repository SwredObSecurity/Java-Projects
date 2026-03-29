package EquationGenerator;
import static java.lang.System.out;
import static java.lang.System.in;
import java.util.Scanner;
import java.util.Random;

public class EquationGenerator {
    public static void main(String [] args) {
        out.println("/ means divide    +  means add   -  means  minus   *  means multiply");
        out.print("DO YOU UNDERSTAND?");
        var keyboard = new Scanner(in);
        var myRandom = new Random();
        keyboard.nextLine();
        int ans = 0, reply = 0;
        char opChr;
        String equation = "";
        char doMore;
        do {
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
                        equation = "There has been a problem on our side";
                    }
                }
                if (!(equation.equals("There has been a problem on our side"))) {
                        out.print("What is " + equation + "? ");
                        reply = keyboard.nextInt();

                } else {
                    out.println(equation);
                }
                if (!(equation.equals("There has been a problem on our side"))) {
                    if (reply == ans) {
                        out.println("Correct!");
                    } else {
                        out.println("Wrong! The correct answer to the equation: " + equation + " is " + ans + ".");
                    }
                }
            }
            out.println("Do you want to do 10 more? (y/n) ");
            doMore = keyboard.findWithinHorizon(".", 0).charAt(0);
        } while (doMore == 'y');

        keyboard.close();
    }
}
