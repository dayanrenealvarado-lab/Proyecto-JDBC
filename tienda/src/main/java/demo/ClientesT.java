package demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * La clase ClientesT gestiona las operaciones CRUD (Crear, Leer, Actualizar, Eliminar)
 * de la tabla de clientes en la base de datos.
 * <p>
 * Utiliza JDBC para la comunicación y depende de la clase {@link ConexionDB} 
 * para obtener las conexiones activas.
 * </p>
 * 
 * @author TuNombre O Empresa
 * @version 1.0
 */
public class ClientesT {

    /**
     * Consulta y muestra en la consola la lista de todos los clientes 
     * registrados en la base de datos.
     * <p>
     * Utiliza un bloque try-with-resources para garantizar el cierre automático
     * de la conexión, la sentencia y el conjunto de resultados.
     * </p>
     */  
    public void listarClientes() {
        String sql = "SELECT id_cliente, nombre, telefono, email FROM clientes";
        
        try (
            Connection conexion = ConexionDB.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);
            ResultSet resultado = sentencia.executeQuery()
        ) {
            System.out.println("Listar Clientes:");
            // Recorre cada fila devuelta por la base de datos
            while (resultado.next()) {
                long id = resultado.getLong("id_cliente");
                String nombre = resultado.getString("nombre");
                String telefono = resultado.getString("telefono");
                String email = resultado.getString("email");

                System.out.println(id + " | " + nombre + " | " + telefono + " | " + email);
            }
        } catch (SQLException e) {
            System.out.println("Error en la consulta de clientes");
            System.out.println("Detalle:" + e.getMessage());
        }
    }

    /**
     * Inserta un nuevo registro de cliente en la base de datos.
     * 
     * @param nombre   El nombre completo del cliente.
     * @param telefono El número de teléfono de contacto del cliente.
     * @param email    La dirección de correo electrónico del cliente.
     * (El ID se ignora ya que la base de datos lo genera de forma autoincremental).
     */
    public void insertarCliente(String nombre, String telefono, String email) {
        String sql = "INSERT INTO clientes (nombre, telefono, email) VALUES (?, ?, ?)";
        Connection conexion = ConexionDB.conectar();

        // Valida que la conexión se haya establecido correctamente antes de continuar
        if (conexion == null) {
            System.out.println("No se pudo abrir la conexión a la base de datos.");
            return;
        }

        try (
            PreparedStatement sentencia = conexion.prepareStatement(sql)
        ) {
            // Asigna los valores a los parámetros de la consulta SQL
            sentencia.setString(1, nombre);
            sentencia.setString(2, telefono);
            sentencia.setString(3, email);

            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Cliente insertado correctamente");
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar cliente");
            System.out.println("Detalle:" + e.getMessage());
        }
    }

    /**
     * Modifica los datos de un cliente existente identificado por su ID.
     * 
     * @param idCliente     El identificador único del cliente que se va a actualizar.
     * @param nuevoNombre   El nuevo nombre que se asignará al cliente.
     * @param nuevoTelefono El nuevo número de teléfono que se asignará al cliente.
     * @param nuevoEmail    El nuevo correo electrónico que se asignará al cliente.
     */
    public void actualizarCliente(long idCliente, String nuevoNombre, String nuevoTelefono, String nuevoEmail) {
        String sql = "UPDATE clientes SET nombre = ?, telefono = ?, email = ? WHERE id_cliente = ?";
        Connection conexion = ConexionDB.conectar();
        if (conexion == null) {
            System.out.println("No se pudo abrir la conexion a la base de datos.");
            return;
        }

        try (
            PreparedStatement sentencia = conexion.prepareStatement(sql)
        ) { 
            // Mapeo de variables a los marcadores de posición '?' de la consulta SQL
            sentencia.setString(1, nuevoNombre);
            sentencia.setString(2, nuevoTelefono);
            sentencia.setString(3, nuevoEmail);
            sentencia.setLong(4, idCliente);

            int filasAfectadas = sentencia.executeUpdate();
            // Verifica si el ID existía y sufrió modificaciones
            if (filasAfectadas > 0) {
                System.out.println("Cliente actualizado correctamente");
            } else { 
                System.out.println("No se encontró ningún cliente con el ID: " + idCliente);
            }    
        } catch (SQLException e) {
            System.out.println("Error al actualizar cliente");
            System.out.println("Detalle:" + e.getMessage());
        }    
    }

    /**
     * Elimina de forma permanente un cliente de la base de datos según su ID.
     * 
     * @param idCliente El identificador único del cliente que se desea eliminar.
     */
    public void eliminarCliente(long idCliente) {
        String sql = "DELETE FROM clientes WHERE id_cliente = ?";
        Connection conexion = ConexionDB.conectar();
        if (conexion == null) {
            System.out.println("No se pudo abrir la conexión a la base de datos.");
            return;
        }

        try (
            PreparedStatement sentencia = conexion.prepareStatement(sql)
        ) {
            sentencia.setLong(1, idCliente);

            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Cliente eliminado correctamente");
            } else {
                System.out.println("No se encontró ningún cliente con el ID: " + idCliente);
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar cliente");
            System.out.println("Detalle:" + e.getMessage());
        }
    }
}   
