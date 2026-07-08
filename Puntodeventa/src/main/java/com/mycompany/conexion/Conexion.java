package com.mycompany.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Datos de la conexión
    private static final String URL =
            "jdbc:mysql://localhost:3306/softwings?useSSL=false&serverTimezone=UTC";

    private static final String USER = "root";

    private static final String PASSWORD = "";

    public static Connection conectar() {

        Connection conexion = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conexion = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Conexión exitosa.");

        } catch (ClassNotFoundException e) {

            System.out.println("No se encontró el Driver.");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Error al conectar.");
            e.printStackTrace();

        }

        return conexion;

    }

}