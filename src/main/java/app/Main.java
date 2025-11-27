package app;

import app.util.DBConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        // Try-with-resources to automatically close Connection, Statement, and
        // ResultSet
        try (Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM students")) { // Table name updated

            // Iterate through the result set
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                                ", Name: " + rs.getString("name") +
                                ", Email: " + rs.getString("email") // Column name updated
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
