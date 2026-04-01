package vista;

import java.util.logging.Logger;

/**
 * Ventana de acceso al sistema.
 * El usuario ingresa su nombre de usuario y contraseña para entrar.
 * También puede ir al registro si aún no tiene cuenta.
 *
 * Forma parte de la capa Vista dentro del patrón MVC.
 *
 * @author Roy Ramirez
 */
public class VentanaAcceso extends javax.swing.JFrame {

    private static final Logger logger = Logger.getLogger(VentanaAcceso.class.getName());

    /**
     * Crea la ventana y la centra en la pantalla.
     */
    public VentanaAcceso() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelFondo = new javax.swing.JPanel();
        panelFormulario = new javax.swing.JPanel();
        lblSistema = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        separador = new javax.swing.JSeparator();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblClave = new javax.swing.JLabel();
        txtClave = new javax.swing.JPasswordField();
        btnEntrar = new javax.swing.JButton();
        lblRegistro = new javax.swing.JLabel();
        btnNuevaCuenta = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema de Gestión de Usuarios");
        setResizable(false);

        // Fondo general gris muy claro
        panelFondo.setBackground(new java.awt.Color(245, 245, 245));

        // Panel central blanco con borde suave
        panelFormulario.setBackground(new java.awt.Color(255, 255, 255));
        panelFormulario.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 210, 210)));

        // Título principal
        lblSistema.setFont(new java.awt.Font("Tahoma", 1, 20));
        lblSistema.setForeground(new java.awt.Color(30, 30, 30));
        lblSistema.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSistema.setText("GESTIÓN DE USUARIOS");

        // Subtítulo secundario
        lblSubtitulo.setFont(new java.awt.Font("Tahoma", 0, 12));
        lblSubtitulo.setForeground(new java.awt.Color(120, 120, 120));
        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitulo.setText("Ingrese sus credenciales para continuar");

        separador.setForeground(new java.awt.Color(200, 200, 200));

        // Labels de campos
        lblUsuario.setFont(new java.awt.Font("Tahoma", 1, 12));
        lblUsuario.setForeground(new java.awt.Color(60, 60, 60));
        lblUsuario.setText("Usuario");

        lblClave.setFont(new java.awt.Font("Tahoma", 1, 12));
        lblClave.setForeground(new java.awt.Color(60, 60, 60));
        lblClave.setText("Contraseña");

        // Campos de texto
        txtUsuario.setFont(new java.awt.Font("Tahoma", 0, 13));
        txtUsuario.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(new java.awt.Color(190, 190, 190)),
            javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6)
        ));

        txtClave.setFont(new java.awt.Font("Tahoma", 0, 13));
        txtClave.setBorder(javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(new java.awt.Color(190, 190, 190)),
            javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6)
        ));

        // Botón principal
        btnEntrar.setBackground(new java.awt.Color(30, 90, 160));
        btnEntrar.setFont(new java.awt.Font("Tahoma", 1, 13));
        btnEntrar.setForeground(new java.awt.Color(255, 255, 255));
        btnEntrar.setText("Ingresar");
        btnEntrar.setBorderPainted(false);
        btnEntrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEntrar.setFocusPainted(false);

        // Texto y botón de registro
        lblRegistro.setFont(new java.awt.Font("Tahoma", 0, 12));
        lblRegistro.setForeground(new java.awt.Color(120, 120, 120));
        lblRegistro.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblRegistro.setText("¿No tienes cuenta?");

        btnNuevaCuenta.setBackground(new java.awt.Color(245, 245, 245));
        btnNuevaCuenta.setFont(new java.awt.Font("Tahoma", 0, 12));
        btnNuevaCuenta.setForeground(new java.awt.Color(30, 90, 160));
        btnNuevaCuenta.setText("Crear cuenta");
        btnNuevaCuenta.setBorderPainted(false);
        btnNuevaCuenta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnNuevaCuenta.setFocusPainted(false);

        // Layout del formulario
        javax.swing.GroupLayout panelFormularioLayout = new javax.swing.GroupLayout(panelFormulario);
        panelFormulario.setLayout(panelFormularioLayout);
        panelFormularioLayout.setHorizontalGroup(
            panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormularioLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSistema, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSubtitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(separador)
                    .addComponent(lblUsuario)
                    .addComponent(txtUsuario)
                    .addComponent(lblClave)
                    .addComponent(txtClave)
                    .addComponent(btnEntrar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelFormularioLayout.createSequentialGroup()
                        .addComponent(lblRegistro)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnNuevaCuenta)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(40, 40, 40))
        );
        panelFormularioLayout.setVerticalGroup(
            panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormularioLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(lblSistema)
                .addGap(6, 6, 6)
                .addComponent(lblSubtitulo)
                .addGap(16, 16, 16)
                .addComponent(separador, javax.swing.GroupLayout.PREFERRED_SIZE, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(lblUsuario)
                .addGap(4, 4, 4)
                .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(lblClave)
                .addGap(4, 4, 4)
                .addComponent(txtClave, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(btnEntrar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRegistro)
                    .addComponent(btnNuevaCuenta))
                .addGap(28, 28, 28))
        );

        // Layout del fondo
        javax.swing.GroupLayout panelFondoLayout = new javax.swing.GroupLayout(panelFondo);
        panelFondo.setLayout(panelFondoLayout);
        panelFondoLayout.setHorizontalGroup(
            panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFondoLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(panelFormulario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40))
        );
        panelFondoLayout.setVerticalGroup(
            panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFondoLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(panelFormulario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // -------------------------------------------------------------------------
    // Métodos getter: permiten que el controlador acceda a los componentes
    // de esta vista sin romper la separación entre capas.
    // -------------------------------------------------------------------------

    public javax.swing.JTextField getTxtUsuario() { return txtUsuario; }
    public javax.swing.JPasswordField getTxtClave() { return txtClave; }
    public javax.swing.JButton getBtnEntrar() { return btnEntrar; }
    public javax.swing.JButton getBtnNuevaCuenta() { return btnNuevaCuenta; }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panelFondo;
    private javax.swing.JPanel panelFormulario;
    private javax.swing.JLabel lblSistema;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JSeparator separador;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JTextField txtUsuario;
    private javax.swing.JLabel lblClave;
    private javax.swing.JPasswordField txtClave;
    private javax.swing.JButton btnEntrar;
    private javax.swing.JLabel lblRegistro;
    private javax.swing.JButton btnNuevaCuenta;
    // End of variables declaration//GEN-END:variables
}
