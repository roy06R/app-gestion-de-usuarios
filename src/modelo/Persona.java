package modelo;

/**
 * Clase que representa a una persona registrada en el sistema.
 * Contiene los atributos necesarios para identificar y gestionar
 * cada registro en la base de datos.
 *
 * Se aplica encapsulamiento: los atributos son privados
 * y se acceden a través de métodos get y set.
 *
 * @author Roy Ramirez
 */
public class Persona {

    private int id;
    private String nombreUsuario;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;
    private String clave;

    /**
     * Constructor vacío para crear una Persona sin datos iniciales.
     */
    public Persona() {
    }

    /**
     * Constructor completo para inicializar una Persona con todos sus datos.
     *
     * @param id           identificador único
     * @param nombreUsuario nombre de usuario para iniciar sesión
     * @param nombre       nombre real
     * @param apellido     apellido real
     * @param telefono     número de teléfono
     * @param correo       correo electrónico
     * @param clave        contraseña de acceso
     */
    public Persona(int id, String nombreUsuario, String nombre, String apellido,
                   String telefono, String correo, String clave) {
        this.id = id;
        this.nombreUsuario = nombreUsuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.clave = clave;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }
}
