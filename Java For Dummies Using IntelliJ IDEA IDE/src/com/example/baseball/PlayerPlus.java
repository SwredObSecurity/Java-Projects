//Java For Dummies Listing 10-4: Creating a Team Batting Average
package com.example.baseball;
import java.text.DecimalFormat;

public class PlayerPlus extends Player{
    private static int playerCount = 0;
    private static double totalOfAverAges = .000;
    private static DecimalFormat decFormat = new DecimalFormat();

    static {
      decFormat.setMaximumIntegerDigits(0);
      decFormat.setMaximumFractionDigits(3);
      decFormat.setMinimumFractionDigits(3);
    }

    public PlayerPlus(String name, double average) {
        super(name, average);
        playerCount++;
        totalOfAverAges += average;
    }

    public static double findTeamAverage() {
        return totalOfAverAges / playerCount;
    }

    public static String findTeamAverageString(){
        return decFormat.format(totalOfAverAges / playerCount);
    }
}