package com.studentlogin.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://127.0.0.1:3306/student_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&enabledTLSProtocols=TLSv1.2";
    private static final String USER = "root";
    private static final String PASSWORD = "Ar@vind2500"; 

    /**
     * Establishes and returns a database connection.
     * 
     * @return Connection object
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
     
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
