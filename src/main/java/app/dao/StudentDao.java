package app.dao;

import app.model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {

    private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String USER = "root";
    private static final String PASSWORD = "Rinku@mysql9508";

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();

        String sql = "SELECT DISTINCT name, email FROM students"; // DISTINCT avoids duplicates

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String name = rs.getString("name");
                String email = rs.getString("email");
                list.add(new Student(name, email));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
