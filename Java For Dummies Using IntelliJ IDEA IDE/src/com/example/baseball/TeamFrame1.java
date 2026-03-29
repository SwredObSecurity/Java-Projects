//Java For Dummies Listing 10-5(1): Using the Code from Listing 10-4
package com.example.baseball;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.GridLayout;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class TeamFrame1 extends JFrame {
    public static void main(String [] args) throws IOException{
        //Java For Dummies Listing 10-5(2): Running the Code from Listing 10-5(1)
        new TeamFrame1();
    }

    public TeamFrame1() throws IOException {
        PlayerPlus player;
        var hankeesData = new Scanner(new File("D:\\Java Coding Nafi\\Java For Dummies Using IntelliJ IDEA IDE\\src\\com\\example\\baseball\\names.txt"));

        for (int num = 1; num <=9; num++){
            player = new PlayerPlus(hankeesData.nextLine(), hankeesData.nextDouble());
            hankeesData.nextLine();

            addPlayerInfo(player);
        }

        add(new JLabel());
        add(new JLabel("----"));
        add(new JLabel("    Team Batting Average:"));
        add(new JLabel(PlayerPlus.findTeamAverageString()));

        setTitle("The Hankees");
        setLayout(new GridLayout(12,2,20,6));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }
    void addPlayerInfo(PlayerPlus player) {
        add(new JLabel("    "+player.getName()));
        add(new JLabel(player.getAverageString()));
    }
}
