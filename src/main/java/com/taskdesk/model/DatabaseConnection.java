package com.taskdesk.model;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;

public class DatabaseConnection {
    private static final String DB_URL="jdbc:postgresql://localhost:5432/taskdesk";
    private static final String DB_USERNAME=System.getenv("DB_USERNAME");
    private static final String DB_PASSWORD=System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL,DB_USERNAME,DB_PASSWORD);
    }
}
