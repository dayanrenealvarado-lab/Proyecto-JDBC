package demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ClientesT {
    
    //1. Leer todos los clientes de la base de datos y mostrarlos en consola//   
    public void listarClientes() {
        String sql = "SELECT id_cliente, nombre, telefono, email FROM clientes";
        
        try (
            Connection conexion = ConexionDB.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);
            ResultSet resultado = sentencia.executeQuery()
        ) {
            System.out.println("Listar Clientes:");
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

    //2. Insertar un nuevo cliente en la base de datos//
    public void insertarCliente(String nombre, String telefono, String email) {
        String sql = "INSERT INTO clientes (nombre, telefono, email) VALUES (?, ?, ?)";
        Connection conexion = ConexionDB.conectar();
        if (conexion == null) {
            System.out.println("No se pudo abrir la conexión a la base de datos.");
            return;
        }

        try (
            PreparedStatement sentencia = conexion.prepareStatement(sql)
        ) {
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

    //3. Actualizar un cliente existente en la base de datos//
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
            sentencia.setString(1, nuevoNombre);
            sentencia.setString(2, nuevoTelefono);
            sentencia.setString(3, nuevoEmail);
            sentencia.setLong(4, idCliente);

            int filasAfectadas = sentencia.executeUpdate();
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

    //4. Eliminar un cliente de la base de datos//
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
