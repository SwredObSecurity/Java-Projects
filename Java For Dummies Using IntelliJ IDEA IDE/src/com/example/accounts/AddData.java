package com.example.accounts;

import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class AddData {
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:AccountDatabase.db");
             Statement statement = conn.createStatement()) {
            statement.executeUpdate("""
                    insert into ACCOUNTS values
                    ('Barry Burd' '222 Cyber Lane' 55.63""");
            statement.executeUpdate("""
                    insert into ACCOUNTS values
                    ('Joe Dow' '111 Ludite Street' 55.63""");
            JOptionPane.showMessageDialog(null,"Rows Added");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}