//Java For Dummies Listing 10-2: Using the Player Class
package com.example.baseball;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.GridLayout;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class TeamFrame extends JFrame {
    public static void main(String[] args) throws IOException {
        //Java For Dummies Listing 10-3: Displaying A Frame
        new TeamFrame();
    }

    public TeamFrame() throws IOException {
        Player player;
        var hankeesData = new Scanner(new File("D:\\Java Coding Nafi\\Java For Dummies Using IntelliJ IDEA IDE\\src\\com\\example\\baseball\\names.txt"));

        for (int num = 1; num <= 9; num++) {
            player = new Player(hankeesData.nextLine(), hankeesData.nextDouble());
            hankeesData.nextLine();
            addPlayerInfo(player);
        }

        setTitle("The Hankees");
        setLayout(new GridLayout(12,2,20,6));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    void addPlayerInfo(Player player) {
        add(new JLabel("    "+player.getName()));
        add(new JLabel(player.getAverageString()));
    }
}