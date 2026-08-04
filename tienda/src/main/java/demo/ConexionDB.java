package demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * La clase ConexionDB se encarga de gestionar y proporcionar las conexiones 
 * físicas hacia la base de datos MySQL.
 * <p>
 * Centraliza las credenciales de acceso y la carga del controlador (driver) JDBC 
 * necesario para establecer la comunicación con el servidor de base de datos.
 * </p>
 * 
 * @author TuNombre O Empresa
 * @version 1.0
 */
public class ConexionDB {
    /** URL de conexión que define el protocolo JDBC, el servidor local, el puerto 3306 y el esquema 'tienda_clientes'. */
    private static final String URL = "jdbc:mysql://localhost:3306/tienda_clientes";
    
    /** Nombre de usuario administrador por defecto para la autenticación en MySQL. */
    private static final String USUARIO = "root";
    
    /** Contraseña del usuario de la base de datos (actualmente vacía para entorno de desarrollo). */
    private static final String PASSWORD = "";

    /**
     * Establece y devuelve una conexión activa con la base de datos configurada.
     * <p>
     * Este método carga dinámicamente el driver oficial de MySQL en memoria 
     * antes de intentar realizar la apertura del canal de comunicación.
     * </p>
     * 
     * @return Un objeto {@link Connection} si la conexión es exitosa; 
     *         {@code null} si ocurre un error de controladores o de credenciales.
     */
    public static Connection conectar() {
        try {
            // Registra manualmente el controlador de MySQL para garantizar su disponibilidad
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Intenta obtener la conexión con los parámetros definidos
            return DriverManager.getConnection(URL, USUARIO, PASSWORD);

        } catch (ClassNotFoundException e) {
            // Se ejecuta si la biblioteca de MySQL (conector JAR) no está agregada al proyecto
            System.out.println("Error: No se encontró el driver de MySQL");
            System.out.println("Detalle: " + e.getMessage());
            return null;


        } catch (SQLException e) {
            // Se ejecuta si el servidor está apagado, la base de datos no existe o el usuario/clave están mal
            System.out.println("Error: No se pudo conectar a la base de datos");
            System.out.println("Detalle: " + e.getMessage());
            return null;
        }
    }
}
