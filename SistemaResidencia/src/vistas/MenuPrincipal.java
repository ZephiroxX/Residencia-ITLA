/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vistas;



/**
 *
 * @author alond
 */
public class MenuPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MenuPrincipal.class.getName());

    // Columnas: la matrícula es el id del estudiante en la base de datos.
    // Los datos se cargan desde la BD con EstudiantesPanel.recargarTabla().
    public static final javax.swing.table.DefaultTableModel modeloEstudiantes =
        new javax.swing.table.DefaultTableModel(
            new String[]{"Matrícula", "Nombre", "Apellido", "Cédula", "Correo institucional",
                "Carrera", "Módulo", "Habitación"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };

    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlTabla;
    private javax.swing.JTable tblEstudiantes;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.table.TableRowSorter<javax.swing.table.DefaultTableModel> sorter;
    private EstudiantesPanel panelEst;

    public MenuPrincipal() {
        initComponents();
        jPanel1.setBackground(java.awt.Color.WHITE);

        pnlForm = new javax.swing.JPanel(new java.awt.BorderLayout());
        pnlForm.setBackground(java.awt.Color.WHITE);

        tblEstudiantes = new javax.swing.JTable(modeloEstudiantes);
        sorter = new javax.swing.table.TableRowSorter<>(modeloEstudiantes);
        tblEstudiantes.setRowSorter(sorter);

        txtBuscar = new javax.swing.JTextField();
        txtBuscar.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
        });

        javax.swing.JPanel pnlBuscar = new javax.swing.JPanel(new java.awt.BorderLayout(5, 0));
        pnlBuscar.setBackground(java.awt.Color.WHITE);
        pnlBuscar.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        pnlBuscar.add(new javax.swing.JLabel("Buscar:"), java.awt.BorderLayout.WEST);
        pnlBuscar.add(txtBuscar, java.awt.BorderLayout.CENTER);

        javax.swing.JScrollPane sp = new javax.swing.JScrollPane(tblEstudiantes);
        sp.setPreferredSize(new java.awt.Dimension(500, 150));

        javax.swing.JButton btnActualizar = new javax.swing.JButton("Actualizar");
        javax.swing.JButton btnEliminar = new javax.swing.JButton("Eliminar");
        btnActualizar.addActionListener(e -> actualizarEstudiante());
        btnEliminar.addActionListener(e -> eliminarEstudiante());

        javax.swing.JPanel pnlBotones = new javax.swing.JPanel(new java.awt.FlowLayout());
        pnlBotones.setBackground(java.awt.Color.WHITE);
        pnlBotones.add(btnActualizar);
        pnlBotones.add(btnEliminar);

        pnlTabla = new javax.swing.JPanel(new java.awt.BorderLayout());
        pnlTabla.add(pnlBuscar, java.awt.BorderLayout.NORTH);
        pnlTabla.add(sp, java.awt.BorderLayout.CENTER);
        pnlTabla.add(pnlBotones, java.awt.BorderLayout.SOUTH);
        pnlTabla.setVisible(false);
        
        tblEstudiantes.getSelectionModel().addListSelectionListener(e -> {
            int vf = tblEstudiantes.getSelectedRow();
            if (!e.getValueIsAdjusting() && vf >= 0 && panelEst != null) {
                int f = tblEstudiantes.convertRowIndexToModel(vf);
                Object[] fila = new Object[modeloEstudiantes.getColumnCount()];
                for (int i = 0; i < fila.length; i++) fila[i] = modeloEstudiantes.getValueAt(f, i);
                panelEst.setDatos(fila);
            }
        });

        jPanel1.setLayout(new java.awt.BorderLayout());
        jPanel1.add(pnlForm, java.awt.BorderLayout.CENTER);
        jPanel1.add(pnlTabla, java.awt.BorderLayout.SOUTH);
        jPanel1.setPreferredSize(new java.awt.Dimension(520, 680));

        agregarBotonHabitaciones();
        mostrarUsuarioActual();
        pack();
        setLocationRelativeTo(null);
    }

    // Se agregan por codigo (fuera de initComponents) para no perderlos si se edita el .form
    private void agregarBotonHabitaciones() {
        javax.swing.JButton btnHabitaciones = new javax.swing.JButton("Habitaciones");
        btnHabitaciones.addActionListener(e -> mostrar(new HabitacionesPanel()));
        pnlLateral.add(btnHabitaciones,
            new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 180, -1));
    }

    private void mostrarUsuarioActual() {
        if (Sesion.getUsuario() != null) {
            javax.swing.JLabel lblUsuario = new javax.swing.JLabel(
                "Usuario: " + Sesion.getUsuario().getNombres());
            lblUsuario.setForeground(java.awt.Color.WHITE);
            pnlLateral.add(lblUsuario,
                new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 465, 180, 20));
        }
    }

    private void mostrar(javax.swing.JPanel panel) {
        panelEst = (panel instanceof EstudiantesPanel) ? (EstudiantesPanel) panel : null;
        pnlTabla.setVisible(panelEst != null);
        pnlForm.removeAll();
        pnlForm.add(new javax.swing.JScrollPane(panel), java.awt.BorderLayout.CENTER);
        pnlForm.revalidate();
        pnlForm.repaint();
        if (panelEst != null) {
            txtBuscar.setText("");
            EstudiantesPanel.recargarTabla();
        }
    }

    private void filtrar() {
        String t = txtBuscar.getText().trim();
        if (t.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(javax.swing.RowFilter.regexFilter(
                "(?i)" + java.util.regex.Pattern.quote(t)));
        }
    }

    // Devuelve la matricula (id) del estudiante seleccionado en la tabla, o -1 si no hay.
    private int matriculaSeleccionada() {
        int f = tblEstudiantes.getSelectedRow();
        if (f < 0) return -1;
        f = tblEstudiantes.convertRowIndexToModel(f);
        return Integer.parseInt(modeloEstudiantes.getValueAt(f, 0).toString());
    }

    private void actualizarEstudiante() {
        int matricula = matriculaSeleccionada();
        if (matricula < 0 || panelEst == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Abra \"Estudiante\" y seleccione una fila de la tabla.");
            return;
        }
        panelEst.actualizar(matricula);
    }

    private void eliminarEstudiante() {
        int matricula = matriculaSeleccionada();
        if (matricula < 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla.");
            return;
        }
        int r = javax.swing.JOptionPane.showConfirmDialog(this,
            "¿Eliminar este estudiante?", "Confirmar", javax.swing.JOptionPane.YES_NO_OPTION);
        if (r == javax.swing.JOptionPane.YES_OPTION) {
            try {
                // En la BD no se borra el registro: se desactiva (para no romper sus relaciones).
                Servicios.estudiantes.desactivar(matricula);
                EstudiantesPanel.recargarTabla();
                if (panelEst != null) panelEst.limpiar();
                javax.swing.JOptionPane.showMessageDialog(this, "Estudiante eliminado con éxito");
            } catch (RuntimeException | java.sql.SQLException ex) {
                Servicios.mostrarError(this, ex);
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlLateral = new javax.swing.JPanel();
        btnEstudiantes = new javax.swing.JButton();
        btnModulos = new javax.swing.JButton();
        btnIncidencias = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlLateral.setBackground(new java.awt.Color(20, 40, 90));
        pnlLateral.setPreferredSize(new java.awt.Dimension(200, 500));
        pnlLateral.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnEstudiantes.setText(" Estudiante");
        btnEstudiantes.addActionListener(this::btnEstudiantesActionPerformed);
        pnlLateral.add(btnEstudiantes, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 180, -1));

        btnModulos.setText("Módulos");
        btnModulos.addActionListener(this::btnModulosActionPerformed);
        pnlLateral.add(btnModulos, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 180, -1));

        btnIncidencias.setText("Incidencias");
        btnIncidencias.addActionListener(this::btnIncidenciasActionPerformed);
        pnlLateral.add(btnIncidencias, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, 180, -1));

        btnSalir.setBackground(new java.awt.Color(204, 204, 255));
        btnSalir.setText("Salir");
        btnSalir.addActionListener(this::btnSalirActionPerformed);
        pnlLateral.add(btnSalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 410, 100, 40));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Menú");
        pnlLateral.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, 82, -1));
        pnlLateral.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 200, 10));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 679, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 515, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlLateral, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlLateral, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        // TODO add your handling code here:
        Sesion.cerrar();
        new LoginView().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnIncidenciasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIncidenciasActionPerformed
        // TODO add your handling code here:
        mostrar(new IncidenciasPanel());
    }//GEN-LAST:event_btnIncidenciasActionPerformed

    private void btnModulosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModulosActionPerformed
        // TODO add your handling code here:
        mostrar (new ModulosPanel());
    }//GEN-LAST:event_btnModulosActionPerformed

    private void btnEstudiantesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstudiantesActionPerformed
        // TODO add your handling code here:
        mostrar(new EstudiantesPanel());
    }//GEN-LAST:event_btnEstudiantesActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEstudiantes;
    private javax.swing.JButton btnIncidencias;
    private javax.swing.JButton btnModulos;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JPanel pnlLateral;
    // End of variables declaration//GEN-END:variables
 }
