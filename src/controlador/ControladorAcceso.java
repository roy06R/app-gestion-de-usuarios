package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.Persona;
import modelo.PersonaDAO;
import vista.VentanaAcceso;
import vista.VentanaRegistro;
import vista.VentanaPrincipal;

/**
 * Controlador de la ventana de acceso al sistema.
 * Se encarga de validar las credenciales ingresadas
 * y abrir la ventana principal si el acceso es correcto.
 *
 * Implementa ActionListener para responder a los eventos
 * de los botones de la vista.
 *
 * @author Roy Ramirez
 */
public class ControladorAcceso implements ActionListener {

    private VentanaAcceso vista;
    private PersonaDAO dao;

    /**
     * Crea el controlador y registra los eventos de los botones.
     *
     * @param vista referencia a la ventana de acceso
     * @param dao   acceso a los datos de personas
     */
    public ControladorAcceso(VentanaAcceso vista, PersonaDAO dao) {
        this.vista = vista;
        this.dao = dao;

        this.vista.getBtnEntrar().addActionListener(this);
        this.vista.getBtnNuevaCuenta().addActionListener(this);
    }

    /**
     * Maneja los clics de los botones de la vista.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnEntrar()) {
            procesarAcceso();
        }
        if (e.getSource() == vista.getBtnNuevaCuenta()) {
            abrirRegistro();
        }
    }

    /**
     * Valida los campos y verifica las credenciales en la base de datos.
     * Si son correctas, abre la ventana principal.
     */
    private void procesarAcceso() {
        String usuario = vista.getTxtUsuario().getText().trim();
        String clave = new String(vista.getTxtClave().getPassword()).trim();

        if (usuario.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(vista,
                "Por favor ingrese su usuario y contraseña.",
                "Campos requeridos",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        Persona persona = dao.validarAcceso(usuario, clave);

        if (persona != null) {
            VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
            ControladorPrincipal controladorPrincipal = new ControladorPrincipal(ventanaPrincipal, dao, persona);
            ventanaPrincipal.setVisible(true);
            vista.dispose();
        } else {
            JOptionPane.showMessageDialog(vista,
                "Usuario o contraseña incorrectos.",
                "Acceso denegado",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Abre la ventana de registro de nueva cuenta.
     */
    private void abrirRegistro() {
        VentanaRegistro ventanaRegistro = new VentanaRegistro();
        new ControladorRegistro(ventanaRegistro, dao);
        ventanaRegistro.setVisible(true);
    }
}
