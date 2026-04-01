package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.Persona;
import modelo.PersonaDAO;
import vista.VentanaRegistro;

/**
 * Controlador de la ventana de registro.
 * Valida los datos del formulario y guarda la nueva persona
 * en la base de datos si todo es correcto.
 *
 * @author Roy Ramirez
 */
public class ControladorRegistro implements ActionListener {

    private VentanaRegistro vista;
    private PersonaDAO dao;

    /**
     * Crea el controlador y registra los eventos de los botones.
     *
     * @param vista referencia a la ventana de registro
     * @param dao   acceso a los datos de personas
     */
    public ControladorRegistro(VentanaRegistro vista, PersonaDAO dao) {
        this.vista = vista;
        this.dao = dao;

        this.vista.getBtnGuardar().addActionListener(this);
        this.vista.getBtnCancelar().addActionListener(this);
    }

    /**
     * Maneja los clics de los botones de la vista.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnGuardar()) {
            registrar();
        }
        if (e.getSource() == vista.getBtnCancelar()) {
            vista.dispose();
        }
    }

    /**
     * Valida todos los campos del formulario y registra la nueva persona.
     */
    private void registrar() {
        String usuario   = vista.getTxtUsuario().getText().trim();
        String nombre    = vista.getTxtNombre().getText().trim();
        String apellido  = vista.getTxtApellido().getText().trim();
        String telefono  = vista.getTxtTelefono().getText().trim();
        String correo    = vista.getTxtCorreo().getText().trim();
        String clave     = new String(vista.getTxtClave().getPassword()).trim();
        String confirmar = new String(vista.getTxtConfirmar().getPassword()).trim();

        if (usuario.isEmpty())  { mostrarAviso("Debe ingresar el nombre de usuario."); return; }
        if (nombre.isEmpty())   { mostrarAviso("Debe ingresar el nombre."); return; }
        if (apellido.isEmpty()) { mostrarAviso("Debe ingresar el apellido."); return; }
        if (telefono.isEmpty()) { mostrarAviso("Debe ingresar el teléfono."); return; }
        if (correo.isEmpty())   { mostrarAviso("Debe ingresar el correo electrónico."); return; }
        if (clave.isEmpty())    { mostrarAviso("Debe ingresar la contraseña."); return; }
        if (confirmar.isEmpty()){ mostrarAviso("Debe confirmar la contraseña."); return; }

        if (!clave.equals(confirmar)) {
            mostrarAviso("Las contraseñas no coinciden.");
            return;
        }

        if (dao.existeDuplicado(usuario, correo)) {
            mostrarAviso("El usuario o el correo ya están registrados.");
            return;
        }

        Persona nueva = new Persona();
        nueva.setNombreUsuario(usuario);
        nueva.setNombre(nombre);
        nueva.setApellido(apellido);
        nueva.setTelefono(telefono);
        nueva.setCorreo(correo);
        nueva.setClave(clave);

        if (dao.guardar(nueva)) {
            JOptionPane.showMessageDialog(vista,
                "Cuenta creada correctamente.",
                "Registro exitoso",
                JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            vista.dispose();
        } else {
            JOptionPane.showMessageDialog(vista,
                "No se pudo crear la cuenta. Intente nuevamente.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Muestra un mensaje de advertencia. */
    private void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(vista, mensaje, "Dato requerido", JOptionPane.WARNING_MESSAGE);
    }

    /** Limpia todos los campos del formulario. */
    private void limpiarCampos() {
        vista.getTxtUsuario().setText("");
        vista.getTxtNombre().setText("");
        vista.getTxtApellido().setText("");
        vista.getTxtTelefono().setText("");
        vista.getTxtCorreo().setText("");
        vista.getTxtClave().setText("");
        vista.getTxtConfirmar().setText("");
    }
}
