package com.legalagencit.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private String url = "jdbc:mysql://localhost:3306/legalagencit";
    private String usuario = "root"; 
    private String password = ""; 
    private Connection conexion = null;

    public Connection conectar() {
        try {
            // Cargar driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(url, usuario, password);
            System.out.println("Conexión exitosa a LegalAgenCit");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return conexion;
    }
}