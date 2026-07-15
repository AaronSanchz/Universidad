package org.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/universidad";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "Mipollo13$";

    public static Connection conectar() {
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexion correcta a MySQL.");
        } catch (SQLException err) {
            System.out.println("Error al conectar con MySQL: " + err.getMessage());
        }
        return conexion;
    }
}
