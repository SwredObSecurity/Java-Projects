package com.example.accounts;

import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DropTable {
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:AccountDatabase.db");
             Statement statement = conn.createStatement()) {
            statement.executeUpdate("drop table ACCOUNTS");
            JOptionPane.showMessageDialog(null,"ACCOUNTS table dropped");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }
    }
}