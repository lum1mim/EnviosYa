package com.hachimakidev.envioya.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:ORCL";
    private static final String USER = "usuario_desarrollador";
    private static final String PASS = "123456";

    public static Connection tenerConexion() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void main(String[] args) {
        try (Connection c = tenerConexion()){
            System.out.println("Conxion Exitosa!!! ");
        } catch (SQLException e) {
            System.out.println("Error al realizar la conexion" + e.getMessage());
        }
    }
}

