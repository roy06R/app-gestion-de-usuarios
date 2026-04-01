package vista;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.util.logging.Logger;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

/**
 * Ventana principal del sistema.
 * Muestra la lista de personas registradas y permite
 * agregar, editar, eliminar registros y cerrar la sesión.
 *
 * Forma parte de la capa Vista dentro del patrón MVC.
 *
 * @author Roy Ramirez
 */
public class VentanaPrincipal extends javax.swing.JFrame {

    private static final Logger logger = Logger.getLogger(VentanaPrincipal.class.getName());

    /**
     * Crea la ventana y la centra en la pantalla.
     */
    public VentanaPrincipal() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelPrincipal = new javax.swing.JPanel();
        panelEncabezado = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblUsuarioActivo = new javax.swing.JLabel();
        btnSalir = new javax.swing.JButton();
        separador = new javax.swing.JSeparator();
        panelContenido = new javax.swing.JPanel();
        panelBotones = new javax.swing.JPanel();
        btnAgregar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        scrollTabla = new javax.swing.JScrollPane();
        tablaPersonas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema de Gestión de Usuarios");
        setResizable(false);

        // Panel principal fondo gris claro
        panelPrincipal.setBackground(new java.awt.Color(245, 245, 245));

        // Panel encabezado azul oscuro
        panelEncabezado.setBackground(new java.awt.Color(30, 60, 100));

        lblTitulo.setFont(new java.awt.Font("Tahoma", 1, 16));
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Sistema de Gestión de Usuarios");

        lblUsuarioActivo.setFont(new java.awt.Font("Tahoma", 0, 12));
        lblUsuarioActivo.setForeground(new java.awt.Color(200, 215, 235));
        lblUsuarioActivo.setText("Bienvenido");

        btnSalir.setBackground(new java.awt.Color(180, 40, 40));
        btnSalir.setFont(new java.awt.Font("Tahoma", 0, 12));
        btnSalir.setForeground(new java.awt.Color(255, 255, 255));
        btnSalir.setText("Cerrar sesión");
        btnSalir.setBorderPainted(false);
        btnSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSalir.setFocusPainted(false);

        javax.swing.GroupLayout panelEncabezadoLayout = new javax.swing.GroupLayout(panelEncabezado);
        panelEncabezado.setLayout(panelEncabezadoLayout);
        panelEncabezadoLayout.setHorizontalGroup(
            panelEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelEncabezadoLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addComponent(lblUsuarioActivo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, Short.MAX_VALUE, Short.MAX_VALUE)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        panelEncabezadoLayout.setVerticalGroup(
            panelEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelEncabezadoLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panelEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addGroup(panelEncabezadoLayout.createSequentialGroup()
                        .addComponent(lblTitulo)
                        .addGap(2, 2, 2)
                        .addComponent(lblUsuarioActivo))
                    .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        separador.setForeground(new java.awt.Color(200, 200, 200));

        // Panel contenido blanco
        panelContenido.setBackground(new java.awt.Color(255, 255, 255));
        panelContenido.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(210, 210, 210)));

        // Panel de botones de acción
        panelBotones.setBackground(new java.awt.Color(250, 250, 250));
        panelBotones.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(220, 220, 220)));

        btnAgregar.setBackground(new java.awt.Color(30, 90, 160));
        btnAgregar.setFont(new java.awt.Font("Tahoma", 1, 12));
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("+ Agregar");
        btnAgregar.setBorderPainted(false);
        btnAgregar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAgregar.setFocusPainted(false);

        btnEditar.setBackground(new java.awt.Color(70, 130, 70));
        btnEditar.setFont(new java.awt.Font("Tahoma", 1, 12));
        btnEditar.setForeground(new java.awt.Color(255, 255, 255));
        btnEditar.setText("Editar");
        btnEditar.setBorderPainted(false);
        btnEditar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEditar.setFocusPainted(false);

        btnEliminar.setBackground(new java.awt.Color(180, 40, 40));
        btnEliminar.setFont(new java.awt.Font("Tahoma", 1, 12));
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.setBorderPainted(false);
        btnEliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEliminar.setFocusPainted(false);

        javax.swing.GroupLayout panelBotonesLayout = new javax.swing.GroupLayout(panelBotones);
        panelBotones.setLayout(panelBotonesLayout);
        panelBotonesLayout.setHorizontalGroup(
            panelBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBotonesLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panelBotonesLayout.setVerticalGroup(
            panelBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBotonesLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(panelBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8))
        );

        // Tabla
        tablaPersonas.setFont(new java.awt.Font("Tahoma", 0, 13));
        tablaPersonas.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {},
            new String[] { "Nombre", "Apellido", "Teléfono", "Correo", "Usuario" }
        ));
        tablaPersonas.setGridColor(new java.awt.Color(230, 230, 230));
        tablaPersonas.setRowHeight(26);
        tablaPersonas.setSelectionBackground(new java.awt.Color(30, 90, 160));
        tablaPersonas.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tablaPersonas.setShowHorizontalLines(true);
        tablaPersonas.setShowVerticalLines(false);
        scrollTabla.setViewportView(tablaPersonas);
        scrollTabla.setBorder(null);

        javax.swing.GroupLayout panelContenidoLayout = new javax.swing.GroupLayout(panelContenido);
        panelContenido.setLayout(panelContenidoLayout);
        panelContenidoLayout.setHorizontalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBotones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTabla)
        );
        panelContenidoLayout.setVerticalGroup(
            panelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelContenidoLayout.createSequentialGroup()
                .addComponent(panelBotones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(scrollTabla, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout panelPrincipalLayout = new javax.swing.GroupLayout(panelPrincipal);
        panelPrincipal.setLayout(panelPrincipalLayout);
        panelPrincipalLayout.setHorizontalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelEncabezado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(separador)
            .addGroup(panelPrincipalLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(panelContenido, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );
        panelPrincipalLayout.setVerticalGroup(
            panelPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPrincipalLayout.createSequentialGroup()
                .addComponent(panelEncabezado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(separador, javax.swing.GroupLayout.PREFERRED_SIZE, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(panelContenido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Aplica el estilo visual a la tabla: encabezado, colores alternos y alineación.
     */
    public void estilizarTabla() {
        // Renderer de filas
        DefaultTableCellRenderer renderFila = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tabla, Object valor,
                    boolean seleccionado, boolean enfocado, int fila, int columna) {
                Component celda = super.getTableCellRendererComponent(tabla, valor, seleccionado, enfocado, fila, columna);
                setHorizontalAlignment(SwingConstants.LEFT);
                if (seleccionado) {
                    celda.setBackground(tabla.getSelectionBackground());
                    celda.setForeground(tabla.getSelectionForeground());
                } else {
                    celda.setBackground(fila % 2 == 0 ? Color.WHITE : new Color(248, 250, 253));
                    celda.setForeground(new Color(40, 40, 40));
                }
                return celda;
            }
        };

        for (int i = 0; i < tablaPersonas.getColumnCount(); i++) {
            tablaPersonas.getColumnModel().getColumn(i).setCellRenderer(renderFila);
        }

        // Encabezado
        JTableHeader encabezado = tablaPersonas.getTableHeader();
        encabezado.setReorderingAllowed(false);
        encabezado.setPreferredSize(new java.awt.Dimension(encabezado.getWidth(), 30));

        DefaultTableCellRenderer renderEncabezado = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tabla, Object valor,
                    boolean seleccionado, boolean enfocado, int fila, int columna) {
                Component celda = super.getTableCellRendererComponent(tabla, valor, seleccionado, enfocado, fila, columna);
                setHorizontalAlignment(SwingConstants.LEFT);
                celda.setBackground(new Color(30, 60, 100));
                celda.setForeground(Color.WHITE);
                celda.setFont(new Font("Tahoma", Font.BOLD, 12));
                setBorder(new EmptyBorder(5, 8, 5, 8));
                return celda;
            }
        };
        encabezado.setDefaultRenderer(renderEncabezado);

        // Anchos de columnas
        tablaPersonas.getColumnModel().getColumn(0).setPreferredWidth(110);
        tablaPersonas.getColumnModel().getColumn(1).setPreferredWidth(110);
        tablaPersonas.getColumnModel().getColumn(2).setPreferredWidth(90);
        tablaPersonas.getColumnModel().getColumn(3).setPreferredWidth(180);
        tablaPersonas.getColumnModel().getColumn(4).setPreferredWidth(100);

        tablaPersonas.setIntercellSpacing(new java.awt.Dimension(0, 0));
        tablaPersonas.setShowVerticalLines(false);
        tablaPersonas.setShowHorizontalLines(true);
        scrollTabla.setViewportBorder(null);
    }

    /**
     * Muestra el nombre del usuario activo en el encabezado.
     *
     * @param nombreUsuario nombre a mostrar
     */
    public void mostrarUsuarioActivo(String nombreUsuario) {
        lblUsuarioActivo.setText("Bienvenido, " + nombreUsuario);
    }

    // -------------------------------------------------------------------------
    // Getters para que el controlador acceda a los componentes de la vista.
    // -------------------------------------------------------------------------

    public javax.swing.JTable getTablaPersonas() { return tablaPersonas; }
    public javax.swing.JButton getBtnAgregar() { return btnAgregar; }
    public javax.swing.JButton getBtnEditar() { return btnEditar; }
    public javax.swing.JButton getBtnEliminar() { return btnEliminar; }
    public javax.swing.JButton getBtnSalir() { return btnSalir; }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panelPrincipal;
    private javax.swing.JPanel panelEncabezado;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUsuarioActivo;
    private javax.swing.JButton btnSalir;
    private javax.swing.JSeparator separador;
    private javax.swing.JPanel panelContenido;
    private javax.swing.JPanel panelBotones;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTable tablaPersonas;
    // End of variables declaration//GEN-END:variables
}
