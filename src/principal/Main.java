package principal;

import controlador.ControladorAcceso;
import modelo.PersonaDAO;
import vista.VentanaAcceso;

/**
 * Punto de entrada del Sistema de Gestión de Usuarios.
 * Inicializa el DAO, crea la ventana de acceso y
 * asigna su controlador para iniciar la aplicación.
 *
 * @author Roy Ramirez
 */
public class Main {

    /**
     * Método principal. Inicia la aplicación en el hilo de eventos de Swing.
     *
     * @param args argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            PersonaDAO dao = new PersonaDAO();
            VentanaAcceso ventana = new VentanaAcceso();
            new ControladorAcceso(ventana, dao);
            ventana.setVisible(true);
        });
    }
}
