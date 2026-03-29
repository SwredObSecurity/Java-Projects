/*
 * Running this piece of code is harder than any other Java Program as you are talking to a
 * database.
 *
 * To talk to a database you need a database driver. The free driver is named:"The SQLite
 * JDBC Driver". When you install Java you don't get this driver you need a seperate file
 * named sqlite-jdbc.jar.
 *
 * Even after you've downloaded a copy of the sqlite-jdbc.jar your IDE might not know where
 * you've put the file int the computers hard drive. Instead, you need to tell your IDE where
 * it is.
 *
 * IntelliJ IDEA : Chose File -> Project Structure. In the resulting dialog box select Libraries.
 * Click on the plus icon (+) and in the resulting drop-down box select Java. Then, navigate to
 * the sqlite-jdbc.jar file on your computer's hard drive.
 */
package com.example.accounts;

import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
    public static void main(String[] args) {
        final String connection = "jdbc:sqlite:AccountDatabase.db";

        try (Connection conn = DriverManager.getConnection(connection);
             Statement statement = conn.createStatement()) {
            statement.executeUpdate("""
                    create table ACCOUNTS
                    (NAME VARCHAR(32) NOT NULL PRIMARY KEY
                    ADDRESS VARCHAR(32)
                    BALANCE FLOAT)""");

            JOptionPane.showMessageDialog(null,"ACCOUNTS table created");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }
    }
}