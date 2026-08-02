package demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/tienda_clientes";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "";

    public static Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el driver de MySQL");
            System.out.println("Detalle: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            System.out.println("Error: No se pudo conectar a la base de datos");
            System.out.println("Detalle: " + e.getMessage());
            return null;
        }
    }
}
