package com.sportsmeet;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sportsmeet",
                "root",
                System.getenv("DB_PASSWORD")
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}

