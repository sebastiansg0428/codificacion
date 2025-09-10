package com.mycompany.codificacion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Codificacion {

    public static void main(String[] args) {
        String url ="jdbc:mysql://localhost:3306/evidencia_dos";
        String usuario = "root";
        String contraseña = "";
        
        try {
            Connection conn = DriverManager.getConnection(url, usuario, contraseña);
            Statement stmt = conn.createStatement();
            
            stmt.execute("""
                         CREATE TABLE IF NOT EXISTS usuarios
                         (id INT AUTO_INCREMENT PRIMARY KEY, 
                         nombres VARCHAR (50),
                         apellidos VARCHAR (50));
                         """);
            
            
            
            
            stmt.execute("INSERT INTO `usuarios` (`id`, `nombres`, `apellidos`) VALUES (NULL, 'Pedro Sebastian ', 'Sanchez Guadir');");
            System.out.println("Usuario ingresado a la base de datos");
            
            obtener_usuarios(stmt);
            
            stmt.executeUpdate("UPDATE `usuarios` SET `nombres` = 'Jacob', `apellidos` = 'Sanchez Bolaños';");
            System.out.println("Usuarios Actualizados En La Base De Datos");
            
            obtener_usuarios(stmt);
            
            stmt.execute("DELETE FROM `usuarios` WHERE `nombres` = 'Jacob';");
            System.out.println("Usuarios Eliminados De La Base De Datos");
            
            obtener_usuarios(stmt);
            
            
        } catch (SQLException ex) {
            Logger.getLogger(Codificacion.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
    }
    
    private static void obtener_usuarios(Statement stmt) throws SQLException{
            ResultSet rs =stmt.executeQuery("SELECT * FROM `usuarios`");
            while(rs.next()){
                int id = rs.getInt ("id");
                String nombres = rs.getString("nombres");
                String apellidos = rs.getString ("apellidos");
                System.out.println ("Id: " + id + " Nombres: " + nombres + " Apellidos: " + apellidos);
            } 
    }
}
