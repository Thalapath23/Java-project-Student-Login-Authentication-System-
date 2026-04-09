package com.studentlogin.dao;

import com.studentlogin.model.Student;
import com.studentlogin.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    public boolean registerStudent(Student student) {
        String query = "INSERT INTO students (name, email, username, password) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getUsername());
            pstmt.setString(4, student.getPassword());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("SQL Error during registration: " + e.getMessage());
            return false;
        }
    }

    public Student validateLogin(String username, String password) {
        String query = "SELECT * FROM students WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("username"),
                            rs.getString("password"));
                }
            }
        } catch (SQLException e) {
            System.out.println("SQL Error during login: " + e.getMessage());
        }
        return null;
    }

    public boolean updatePassword(String username, String newPassword) {
        String query = "UPDATE students SET password = ? WHERE username = ?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, newPassword);
            pstmt.setString(2, username);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("SQL Error during password update: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteStudent(String username) {
        String query = "DELETE FROM students WHERE username = ?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, username);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("SQL Error during account deletion: " + e.getMessage());
            return false;
        }
    }
}
