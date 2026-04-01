package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.Persona;
import modelo.PersonaDAO;
import vista.VentanaEditar;

/**
 * Controlador de la ventana de edición.
 * Carga los datos actuales del registro y guarda los cambios
 * después de validar que los nuevos datos sean correctos.
 *
 * @author Roy Ramirez
 */
public class ControladorEditar implements ActionListener {

    private VentanaEditar vista;
    private PersonaDAO dao;
    private Persona personaOriginal;

    /**
     * Crea el controlador, carga los datos y registra los eventos.
     *
     * @param vista           referencia a la ventana de edición
     * @param dao             acceso a los datos de personas
     * @param personaOriginal registro a editar
     */
    public ControladorEditar(VentanaEditar vista, PersonaDAO dao, Persona personaOriginal) {
        this.vista = vista;
        this.dao = dao;
        this.personaOriginal = personaOriginal;

        this.vista.getBtnGuardar().addActionListener(this);
        this.vista.getBtnCancelar().addActionListener(this);

        cargarDatos();
    }

    /**
     * Rellena los campos con los datos actuales del registro.
     */
    private void cargarDatos() {
        vista.getTxtUsuario().setText(personaOriginal.getNombreUsuario());
        vista.getTxtNombre().setText(personaOriginal.getNombre());
        vista.getTxtApellido().setText(personaOriginal.getApellido());
        vista.getTxtTelefono().setText(personaOriginal.getTelefono());
        vista.getTxtCorreo().setText(personaOriginal.getCorreo());
        vista.getTxtClave().setText(personaOriginal.getClave());
    }

    /**
     * Maneja los clics de los botones de la vista.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnGuardar()) {
            guardarCambios();
        }
        if (e.getSource() == vista.getBtnCancelar()) {
            vista.dispose();
        }
    }

    /**
     * Valida los datos modificados y los guarda en la base de datos.
     */
    private void guardarCambios() {
        String usuario  = vista.getTxtUsuario().getText().trim();
        String nombre   = vista.getTxtNombre().getText().trim();
        String apellido = vista.getTxtApellido().getText().trim();
        String telefono = vista.getTxtTelefono().getText().trim();
        String correo   = vista.getTxtCorreo().getText().trim();
        String clave    = new String(vista.getTxtClave().getPassword()).trim();

        if (usuario.isEmpty())  { mostrarAviso("Debe ingresar el nombre de usuario."); return; }
        if (nombre.isEmpty())   { mostrarAviso("Debe ingresar el nombre."); return; }
        if (apellido.isEmpty()) { mostrarAviso("Debe ingresar el apellido."); return; }
        if (telefono.isEmpty()) { mostrarAviso("Debe ingresar el teléfono."); return; }
        if (correo.isEmpty())   { mostrarAviso("Debe ingresar el correo electrónico."); return; }
        if (clave.isEmpty())    { mostrarAviso("Debe ingresar la contraseña."); return; }

        if (dao.existeConflictoAlActualizar(personaOriginal.getId(), usuario, correo)) {
            mostrarAviso("El usuario o el correo ya pertenecen a otro registro.");
            return;
        }

        Persona actualizada = new Persona();
        actualizada.setNombreUsuario(usuario);
        actualizada.setNombre(nombre);
        actualizada.setApellido(apellido);
        actualizada.setTelefono(telefono);
        actualizada.setCorreo(correo);
        actualizada.setClave(clave);

        if (dao.actualizar(personaOriginal, actualizada)) {
            JOptionPane.showMessageDialog(vista,
                "Datos actualizados correctamente.",
                "Actualización exitosa",
                JOptionPane.INFORMATION_MESSAGE);
            vista.dispose();
        } else {
            JOptionPane.showMessageDialog(vista,
                "No se pudieron guardar los cambios.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Muestra un mensaje de advertencia. */
    private void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(vista, mensaje, "Dato requerido", JOptionPane.WARNING_MESSAGE);
    }
}
