package demo;

public class App {
    public static void main(String[] args) {
        // Creamos la instancia para acceder a tus métodos del CRUD
        ClientesT crud = new ClientesT();

        // Para probar solo una función las otras tres deben estar comentadas, y así sucesivamente para cada prueba.

        // -----------------------------------------------------------------
        // PRUEBA 1: LEER (Listar todos los clientes)
        // -----------------------------------------------------------------
        System.out.println("Ejecutando Prueba: Listar Clientes...");
        crud.listarClientes();


        // -----------------------------------------------------------------
        // PRUEBA 2: CREAR (Insertar un nuevo cliente)
        // -----------------------------------------------------------------
        // System.out.println("Ejecutando Prueba: Insertar Cliente...");
        // crud.insertarCliente("RODACOL", "6013459231", "rodacol@hotmail.com");


        // -----------------------------------------------------------------
        // PRUEBA 3: ACTUALIZAR (Modificar un cliente existente)
        // Nota: El número lleva una 'L' al final (ej: 2L) porque el ID es tipo long
        // -----------------------------------------------------------------
        // 
        // System.out.println("Ejecutando Prueba: Actualizar Cliente...");
        // crud.actualizarCliente(9019882909L, "RODACOL SAS Editado", "3218645679", "rodacolsas@gmail.com");


        // -----------------------------------------------------------------
        // PRUEBA 4: ELIMINAR (Borrar un cliente por su ID)
        // -----------------------------------------------------------------
        // System.out.println("Ejecutando Prueba: Eliminar Cliente...");
        // crud.eliminarCliente(9019882909L);

    }
}
