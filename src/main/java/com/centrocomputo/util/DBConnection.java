package com.centrocomputo.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL  =
        "jdbc:mysql://localhost:3306/centrocomputo?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "123456";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            System.out.println("ERROR DE CONEXIÓN A MySQL");
            e.printStackTrace();
            return null;
        }
    }
}