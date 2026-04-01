package modelo;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase DAO (Data Access Object) para la entidad Persona.
 * Contiene todos los métodos que interactúan con la base de datos:
 * insertar, consultar, actualizar y eliminar registros.
 *
 * Separar esta lógica del resto del sistema permite que los cambios
 * en la base de datos no afecten a las demás capas.
 *
 * @author Roy Ramirez
 */
public class PersonaDAO {

    /**
     * Inserta una nueva persona en la base de datos.
     *
     * @param persona objeto con los datos a registrar
     * @return true si el registro fue exitoso
     */
    public boolean guardar(Persona persona) {
        String consulta = "INSERT INTO personas (nombre_usuario, nombre, apellido, telefono, correo, clave) "
                        + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(consulta)) {

            ps.setString(1, persona.getNombreUsuario());
            ps.setString(2, persona.getNombre());
            ps.setString(3, persona.getApellido());
            ps.setString(4, persona.getTelefono());
            ps.setString(5, persona.getCorreo());
            ps.setString(6, persona.getClave());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al guardar persona: " + e.getMessage());
            return false;
        }
    }

    /**
     * Verifica las credenciales de acceso de una persona.
     *
     * @param nombreUsuario nombre de usuario ingresado
     * @param clave         contraseña ingresada
     * @return objeto Persona si las credenciales son correctas, null si no
     */
    public Persona validarAcceso(String nombreUsuario, String clave) {
        String consulta = "SELECT id, nombre_usuario, nombre, apellido, telefono, correo, clave "
                        + "FROM personas WHERE nombre_usuario = ? AND clave = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(consulta)) {

            ps.setString(1, nombreUsuario);
            ps.setString(2, clave);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Persona p = new Persona();
                    p.setId(rs.getInt("id"));
                    p.setNombreUsuario(rs.getString("nombre_usuario"));
                    p.setNombre(rs.getString("nombre"));
                    p.setApellido(rs.getString("apellido"));
                    p.setTelefono(rs.getString("telefono"));
                    p.setCorreo(rs.getString("correo"));
                    p.setClave(rs.getString("clave"));
                    return p;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al validar acceso: " + e.getMessage());
        }

        return null;
    }

    /**
     * Obtiene la lista completa de personas registradas.
     *
     * @return lista de objetos Persona
     */
    public List<Persona> obtenerTodos() {
        List<Persona> lista = new ArrayList<>();
        String consulta = "SELECT id, nombre_usuario, nombre, apellido, telefono, correo, clave FROM personas";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(consulta);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Persona p = new Persona();
                p.setId(rs.getInt("id"));
                p.setNombreUsuario(rs.getString("nombre_usuario"));
                p.setNombre(rs.getString("nombre"));
                p.setApellido(rs.getString("apellido"));
                p.setTelefono(rs.getString("telefono"));
                p.setCorreo(rs.getString("correo"));
                p.setClave(rs.getString("clave"));
                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener personas: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Elimina una persona de la base de datos usando su nombre de usuario.
     *
     * @param nombreUsuario nombre de usuario a eliminar
     * @return true si la eliminación fue exitosa
     */
    public boolean eliminar(String nombreUsuario) {
        String consulta = "DELETE FROM personas WHERE nombre_usuario = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(consulta)) {

            ps.setString(1, nombreUsuario);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar persona: " + e.getMessage());
            return false;
        }
    }

    /**
     * Busca una persona por su nombre de usuario.
     *
     * @param nombreUsuario nombre de usuario a buscar
     * @return objeto Persona si existe, null si no
     */
    public Persona buscarPorUsuario(String nombreUsuario) {
        String consulta = "SELECT id, nombre_usuario, nombre, apellido, telefono, correo, clave "
                        + "FROM personas WHERE nombre_usuario = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(consulta)) {

            ps.setString(1, nombreUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Persona p = new Persona();
                    p.setId(rs.getInt("id"));
                    p.setNombreUsuario(rs.getString("nombre_usuario"));
                    p.setNombre(rs.getString("nombre"));
                    p.setApellido(rs.getString("apellido"));
                    p.setTelefono(rs.getString("telefono"));
                    p.setCorreo(rs.getString("correo"));
                    p.setClave(rs.getString("clave"));
                    return p;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar persona: " + e.getMessage());
        }

        return null;
    }

    /**
     * Actualiza los datos de una persona existente.
     * Se identifica por el ID del registro original.
     *
     * @param original    persona original (para obtener el ID)
     * @param actualizada persona con los nuevos datos
     * @return true si la actualización fue exitosa
     */
    public boolean actualizar(Persona original, Persona actualizada) {
        String consulta = "UPDATE personas SET nombre_usuario = ?, nombre = ?, apellido = ?, "
                        + "telefono = ?, correo = ?, clave = ? WHERE id = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(consulta)) {

            ps.setString(1, actualizada.getNombreUsuario());
            ps.setString(2, actualizada.getNombre());
            ps.setString(3, actualizada.getApellido());
            ps.setString(4, actualizada.getTelefono());
            ps.setString(5, actualizada.getCorreo());
            ps.setString(6, actualizada.getClave());
            ps.setInt(7, original.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar persona: " + e.getMessage());
            return false;
        }
    }

    /**
     * Verifica si ya existe una persona con el mismo nombre de usuario o correo.
     * Se usa para evitar duplicados al registrar.
     *
     * @param nombreUsuario nombre de usuario a verificar
     * @param correo        correo electrónico a verificar
     * @return true si ya existe alguno de los dos
     */
    public boolean existeDuplicado(String nombreUsuario, String correo) {
        String consulta = "SELECT id FROM personas WHERE nombre_usuario = ? OR correo = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(consulta)) {

            ps.setString(1, nombreUsuario);
            ps.setString(2, correo);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("Error al verificar duplicado: " + e.getMessage());
            return false;
        }
    }

    /**
     * Verifica si otro registro (distinto al actual) ya usa el mismo
     * nombre de usuario o correo. Se usa al actualizar para evitar conflictos.
     *
     * @param idActual      ID del registro que se está editando
     * @param nombreUsuario nombre de usuario nuevo
     * @param correo        correo nuevo
     * @return true si ya existe conflicto con otro registro
     */
    public boolean existeConflictoAlActualizar(int idActual, String nombreUsuario, String correo) {
        String consulta = "SELECT id FROM personas WHERE (nombre_usuario = ? OR correo = ?) AND id <> ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(consulta)) {

            ps.setString(1, nombreUsuario);
            ps.setString(2, correo);
            ps.setInt(3, idActual);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("Error al verificar conflicto: " + e.getMessage());
            return false;
        }
    }
}
