package com.mycompany.puntodeventa;

import com.mycompany.conexion.Conexion;
import java.sql.Connection;

public class PruebaConexion {

    public static void main(String[] args) {

        Connection cn = Conexion.conectar();

        if (cn != null) {

            System.out.println("La conexión con MySQL fue exitosa.");

        } else {

            System.out.println("No se pudo conectar.");

        }

    }

}