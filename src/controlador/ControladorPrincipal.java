package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Persona;
import modelo.PersonaDAO;
import vista.VentanaAcceso;
import vista.VentanaEditar;
import vista.VentanaPrincipal;
import vista.VentanaRegistro;

/**
 * Controlador de la ventana principal del sistema.
 * Gestiona la carga de datos en la tabla y las acciones
 * de agregar, editar, eliminar y cerrar sesión.
 *
 * @author Roy Ramirez
 */
public class ControladorPrincipal implements ActionListener {

    private VentanaPrincipal vista;
    private PersonaDAO dao;
    private Persona personaActiva;

    /**
     * Crea el controlador, configura la tabla y carga los datos.
     *
     * @param vista          referencia a la ventana principal
     * @param dao            acceso a los datos de personas
     * @param personaActiva  persona que inició sesión
     */
    public ControladorPrincipal(VentanaPrincipal vista, PersonaDAO dao, Persona personaActiva) {
        this.vista = vista;
        this.dao = dao;
        this.personaActiva = personaActiva;

        this.vista.getBtnAgregar().addActionListener(this);
        this.vista.getBtnEditar().addActionListener(this);
        this.vista.getBtnEliminar().addActionListener(this);
        this.vista.getBtnSalir().addActionListener(this);

        vista.estilizarTabla();
        vista.mostrarUsuarioActivo(personaActiva.getNombreUsuario());
        cargarTabla();
    }

    /**
     * Maneja los clics de los botones de la vista.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnAgregar()) {
            abrirRegistro();
        }
        if (e.getSource() == vista.getBtnEditar()) {
            abrirEdicion();
        }
        if (e.getSource() == vista.getBtnEliminar()) {
            eliminarSeleccionado();
        }
        if (e.getSource() == vista.getBtnSalir()) {
            cerrarSesion();
        }
    }

    /**
     * Carga todos los registros de personas en la tabla.
     */
    public void cargarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) vista.getTablaPersonas().getModel();
        modelo.setRowCount(0);

        List<Persona> lista = dao.obtenerTodos();
        for (Persona p : lista) {
            modelo.addRow(new Object[]{
                p.getNombre(),
                p.getApellido(),
                p.getTelefono(),
                p.getCorreo(),
                p.getNombreUsuario()
            });
        }
    }

    /**
     * Abre la ventana de registro y recarga la tabla al cerrar.
     */
    private void abrirRegistro() {
        VentanaRegistro ventanaRegistro = new VentanaRegistro();
        new ControladorRegistro(ventanaRegistro, dao);

        ventanaRegistro.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                cargarTabla();
            }
        });

        ventanaRegistro.setVisible(true);
    }

    /**
     * Abre la ventana de edición con los datos del registro seleccionado.
     */
    private void abrirEdicion() {
        int fila = vista.getTablaPersonas().getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(vista,
                "Seleccione un registro para editar.",
                "Sin selección",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombreUsuario = (String) vista.getTablaPersonas().getValueAt(fila, 4);
        Persona persona = dao.buscarPorUsuario(nombreUsuario);

        if (persona == null) {
            JOptionPane.showMessageDialog(vista,
                "No se pudo cargar el registro seleccionado.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        VentanaEditar ventanaEditar = new VentanaEditar();
        new ControladorEditar(ventanaEditar, dao, persona);

        ventanaEditar.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                cargarTabla();
            }
        });

        ventanaEditar.setVisible(true);
    }

    /**
     * Elimina el registro seleccionado tras confirmación del usuario.
     */
    private void eliminarSeleccionado() {
        int fila = vista.getTablaPersonas().getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(vista,
                "Seleccione un registro para eliminar.",
                "Sin selección",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombreUsuario = (String) vista.getTablaPersonas().getValueAt(fila, 4);

        int confirmacion = JOptionPane.showConfirmDialog(vista,
            "¿Está seguro de que desea eliminar al usuario \"" + nombreUsuario + "\"?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);

        if (confirmacion == JOptionPane.YES_OPTION) {
            if (dao.eliminar(nombreUsuario)) {
                JOptionPane.showMessageDialog(vista,
                    "Registro eliminado correctamente.",
                    "Eliminado",
                    JOptionPane.INFORMATION_MESSAGE);
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(vista,
                    "No se pudo eliminar el registro.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Cierra la sesión actual y regresa a la ventana de acceso.
     */
    private void cerrarSesion() {
        int confirmacion = JOptionPane.showConfirmDialog(vista,
            "¿Desea cerrar la sesión?",
            "Cerrar sesión",
            JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            VentanaAcceso ventanaAcceso = new VentanaAcceso();
            new ControladorAcceso(ventanaAcceso, dao);
            ventanaAcceso.setVisible(true);
            vista.dispose();
        }
    }
}
