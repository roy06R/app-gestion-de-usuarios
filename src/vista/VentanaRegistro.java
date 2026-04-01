package vista;

import java.util.logging.Logger;

/**
 * Ventana para registrar una nueva persona en el sistema.
 * Muestra un formulario con todos los campos requeridos
 * y valida que los datos estén completos antes de guardar.
 *
 * Forma parte de la capa Vista dentro del patrón MVC.
 *
 * @author Roy Ramirez
 */
public class VentanaRegistro extends javax.swing.JFrame {

    private static final Logger logger = Logger.getLogger(VentanaRegistro.class.getName());

    /**
     * Crea la ventana y la centra en la pantalla.
     */
    public VentanaRegistro() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelFondo = new javax.swing.JPanel();
        panelFormulario = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        separador = new javax.swing.JSeparator();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblApellido = new javax.swing.JLabel();
        txtApellido = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblClave = new javax.swing.JLabel();
        txtClave = new javax.swing.JPasswordField();
        lblConfirmar = new javax.swing.JLabel();
        txtConfirmar = new javax.swing.JPasswordField();
        btnGuardar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registro de nueva cuenta");
        setResizable(false);

        panelFondo.setBackground(new java.awt.Color(245, 245, 245));

        panelFormulario.setBackground(new java.awt.Color(255, 255, 255));
        panelFormulario.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 210, 210)));

        lblTitulo.setFont(new java.awt.Font("Tahoma", 1, 18));
        lblTitulo.setForeground(new java.awt.Color(30, 30, 30));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("NUEVA CUENTA");

        separador.setForeground(new java.awt.Color(200, 200, 200));

        java.awt.Font fuenteLabel = new java.awt.Font("Tahoma", 1, 12);
        java.awt.Color colorLabel = new java.awt.Color(60, 60, 60);
        javax.swing.border.Border bordeCampo = javax.swing.BorderFactory.createCompoundBorder(
            javax.swing.BorderFactory.createLineBorder(new java.awt.Color(190, 190, 190)),
            javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6)
        );
        java.awt.Font fuenteCampo = new java.awt.Font("Tahoma", 0, 13);

        lblUsuario.setFont(fuenteLabel);
        lblUsuario.setForeground(colorLabel);
        lblUsuario.setText("Nombre de usuario");

        txtUsuario.setFont(fuenteCampo);
        txtUsuario.setBorder(bordeCampo);

        lblNombre.setFont(fuenteLabel);
        lblNombre.setForeground(colorLabel);
        lblNombre.setText("Nombre");

        txtNombre.setFont(fuenteCampo);
        txtNombre.setBorder(bordeCampo);

        lblApellido.setFont(fuenteLabel);
        lblApellido.setForeground(colorLabel);
        lblApellido.setText("Apellido");

        txtApellido.setFont(fuenteCampo);
        txtApellido.setBorder(bordeCampo);

        lblTelefono.setFont(fuenteLabel);
        lblTelefono.setForeground(colorLabel);
        lblTelefono.setText("Teléfono");

        txtTelefono.setFont(fuenteCampo);
        txtTelefono.setBorder(bordeCampo);

        lblCorreo.setFont(fuenteLabel);
        lblCorreo.setForeground(colorLabel);
        lblCorreo.setText("Correo electrónico");

        txtCorreo.setFont(fuenteCampo);
        txtCorreo.setBorder(bordeCampo);

        lblClave.setFont(fuenteLabel);
        lblClave.setForeground(colorLabel);
        lblClave.setText("Contraseña");

        txtClave.setFont(fuenteCampo);
        txtClave.setBorder(bordeCampo);

        lblConfirmar.setFont(fuenteLabel);
        lblConfirmar.setForeground(colorLabel);
        lblConfirmar.setText("Confirmar contraseña");

        txtConfirmar.setFont(fuenteCampo);
        txtConfirmar.setBorder(bordeCampo);

        btnGuardar.setBackground(new java.awt.Color(30, 90, 160));
        btnGuardar.setFont(new java.awt.Font("Tahoma", 1, 13));
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Registrar");
        btnGuardar.setBorderPainted(false);
        btnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGuardar.setFocusPainted(false);

        btnCancelar.setBackground(new java.awt.Color(230, 230, 230));
        btnCancelar.setFont(new java.awt.Font("Tahoma", 0, 13));
        btnCancelar.setForeground(new java.awt.Color(60, 60, 60));
        btnCancelar.setText("Cancelar");
        btnCancelar.setBorderPainted(false);
        btnCancelar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCancelar.setFocusPainted(false);

        javax.swing.GroupLayout panelFormularioLayout = new javax.swing.GroupLayout(panelFormulario);
        panelFormulario.setLayout(panelFormularioLayout);
        panelFormularioLayout.setHorizontalGroup(
            panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormularioLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(separador)
                    .addComponent(lblUsuario)
                    .addComponent(txtUsuario)
                    .addComponent(lblNombre)
                    .addComponent(txtNombre)
                    .addComponent(lblApellido)
                    .addComponent(txtApellido)
                    .addComponent(lblTelefono)
                    .addComponent(txtTelefono)
                    .addComponent(lblCorreo)
                    .addComponent(txtCorreo)
                    .addComponent(lblClave)
                    .addComponent(txtClave)
                    .addComponent(lblConfirmar)
                    .addComponent(txtConfirmar)
                    .addGroup(panelFormularioLayout.createSequentialGroup()
                        .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(40, 40, 40))
        );
        panelFormularioLayout.setVerticalGroup(
            panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormularioLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblTitulo)
                .addGap(14, 14, 14)
                .addComponent(separador, javax.swing.GroupLayout.PREFERRED_SIZE, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(lblUsuario)
                .addGap(4, 4, 4)
                .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblNombre)
                .addGap(4, 4, 4)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblApellido)
                .addGap(4, 4, 4)
                .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblTelefono)
                .addGap(4, 4, 4)
                .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblCorreo)
                .addGap(4, 4, 4)
                .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblClave)
                .addGap(4, 4, 4)
                .addComponent(txtClave, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblConfirmar)
                .addGap(4, 4, 4)
                .addComponent(txtConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );

        javax.swing.GroupLayout panelFondoLayout = new javax.swing.GroupLayout(panelFondo);
        panelFondo.setLayout(panelFondoLayout);
        panelFondoLayout.setHorizontalGroup(
            panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFondoLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(panelFormulario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        panelFondoLayout.setVerticalGroup(
            panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFondoLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(panelFormulario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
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
    // Getters para que el controlador acceda a los componentes de la vista.
    // -------------------------------------------------------------------------

    public javax.swing.JTextField getTxtUsuario() { return txtUsuario; }
    public javax.swing.JTextField getTxtNombre() { return txtNombre; }
    public javax.swing.JTextField getTxtApellido() { return txtApellido; }
    public javax.swing.JTextField getTxtTelefono() { return txtTelefono; }
    public javax.swing.JTextField getTxtCorreo() { return txtCorreo; }
    public javax.swing.JPasswordField getTxtClave() { return txtClave; }
    public javax.swing.JPasswordField getTxtConfirmar() { return txtConfirmar; }
    public javax.swing.JButton getBtnGuardar() { return btnGuardar; }
    public javax.swing.JButton getBtnCancelar() { return btnCancelar; }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panelFondo;
    private javax.swing.JPanel panelFormulario;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JSeparator separador;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JTextField txtUsuario;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JLabel lblApellido;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JLabel lblClave;
    private javax.swing.JPasswordField txtClave;
    private javax.swing.JLabel lblConfirmar;
    private javax.swing.JPasswordField txtConfirmar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnCancelar;
    // End of variables declaration//GEN-END:variables
}
