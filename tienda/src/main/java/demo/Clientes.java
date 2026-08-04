package demo;

/**
 * La clase Clientes representa la entidad modelo que mapea los datos 
 * de un cliente en el sistema.
 * <p>
 * Se utiliza para encapsular la información de los clientes y transferir 
 * estos datos entre las capas de control y la base de datos.
 * </p>
 * 
 * @author TuNombre O Empresa
 * @version 1.0
 */
public class Clientes {
    
    /** Identificador único del cliente en la base de datos. */
    private int id;
    
    /** Nombre del cliente. */
    private String nombre;
    
    /** Número de teléfono del cliente. */
    private String telefono;
    
    /** Dirección de correo electrónico del cliente. */
    private String email;

    /**
     * Constructor completo para instanciar un cliente que ya existe en la base de datos.
     * Use este constructor cuando realice lecturas (consultas) donde el ID ya ha sido generado.
     * 
     * @param id       El identificador único asignado al cliente.
     * @param nombre   El nombre completo del cliente.
     * @param telefono El número de teléfono de contacto.
     * @param email    La dirección de correo electrónico.
     */
    public Clientes(int id, String nombre, String telefono, String email) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    /**
     * Constructor sin ID, ideal para preparar nuevos registros.
     * Use este constructor antes de insertar un cliente en la base de datos, 
     * donde el ID suele ser autoincremental.
     * 
     * @param nombre   El nombre completo del cliente.
     * @param telefono El número de teléfono de contacto.
     * @param email    La dirección de correo electrónico.
     */
    public Clientes(String nombre, String telefono, String email) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    /**
     * Obtiene el identificador único del cliente.
     * 
     * @return El ID del cliente como un valor entero.
     */
    public int getId() {
        return id;
    }

    /**
     * Obtiene el nombre completo del cliente.
     * 
     * @return Una cadena de texto con el nombre del cliente.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el número de teléfono del cliente.
     * 
     * @return Una cadena de texto con el teléfono del cliente.
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Obtiene la dirección de correo electrónico del cliente.
     * 
     * @return Una cadena de texto con el email del cliente.
     */
    public String getEmail() {
        return email;
    }
}
