package com.example.accounts;

import javax.swing.JOptionPane;
import java.text.NumberFormat;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class GetData {
    public static void main(String[] args) {
        var currency = NumberFormat.getCurrencyInstance();

        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:AccountDatabase.db");
             Statement statement = conn.createStatement();
             ResultSet resultSet = statement.executeQuery("select * from "+"ACCOUNTS")) {
            while (resultSet.next()) {
                JOptionPane.showMessageDialog(null,resultSet.getString("NAME")+
                ", "+resultSet.getString("ADDRESS")+", "+currency.format(resultSet.getFloat("BALANCE"))+"\n");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }
    }
}