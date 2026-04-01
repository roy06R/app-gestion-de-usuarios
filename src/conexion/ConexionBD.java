package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de gestionar la conexión con la base de datos MySQL.
 * Centraliza los datos de conexión para que el resto del sistema
 * no tenga que conocer los detalles técnicos de la base de datos.
 *
 * @author Roy Ramirez
 */
public class ConexionBD {

    // Dirección de la base de datos
    private static final String URL = "jdbc:mysql://localhost:3306/gestion_usuarios";

    // Usuario de MySQL
    private static final String USUARIO = "root";

    // Contraseña de MySQL — cambiar antes de ejecutar
    private static final String CLAVE = "CAMBIAR_POR_SU_CONTRASENA";

    /**
     * Devuelve una conexión activa con la base de datos.
     *
     * @return objeto Connection listo para usar
     * @throws SQLException si no se puede establecer la conexión
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
