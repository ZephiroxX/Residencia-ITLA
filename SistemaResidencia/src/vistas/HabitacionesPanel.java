/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vistas;

import Logica.Habitacion;
import Logica.Modulo;
import java.sql.SQLException;

/**
 *
 * @author alond
 */
public class HabitacionesPanel extends javax.swing.JPanel {
    // La columna ID es el idHabitacion de la base de datos (se usa para actualizar).
    public static final javax.swing.table.DefaultTableModel modeloHabitaciones =
        new javax.swing.table.DefaultTableModel(
            new String[]{"ID", "Módulo", "Piso", "Letra", "Capacidad", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };

    private javax.swing.JTable tblHabitaciones;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.table.TableRowSorter<javax.swing.table.DefaultTableModel> sorter;
    private java.awt.CheckboxGroup grupoEstado = new java.awt.CheckboxGroup();

    // Campos que la BD exige y el formulario no tenia: modulo y letra de la habitacion.
    private javax.swing.JComboBox<ItemModulo> cmbModulo;
    private javax.swing.JTextField txtLetra;

    /** Elemento del selector de modulos. */
    private static class ItemModulo {

        final Modulo modulo;

        ItemModulo(Modulo modulo) {
            this.modulo = modulo;
        }

        @Override
        public String toString() {
            return modulo.toString() + (modulo.isActivo() ? "" : " [inactivo]");
        }
    }

    /**
     * Creates new form HabitacionesPanel
     */
    public HabitacionesPanel() {
        initComponents();

        checkbox1.setCheckboxGroup(grupoEstado);
        checkbox2.setCheckboxGroup(grupoEstado);

        // En la BD este campo es la capacidad de la habitacion.
        jLabel3.setText("Capacidad");

        // Segunda columna: Modulo y Letra de la habitacion.
        add(new javax.swing.JLabel("Módulo"),
            new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 130, 30));
        cmbModulo = new javax.swing.JComboBox<>();
        add(cmbModulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 130, 130, 30));
        add(new javax.swing.JLabel("Letra"),
            new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 180, 130, 20));
        txtLetra = new javax.swing.JTextField();
        add(txtLetra, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 202, 130, 30));

        javax.swing.JButton btnActualizar = new javax.swing.JButton("Actualizar");
        btnActualizar.addActionListener(e -> actualizarHabitacion());
        add(btnActualizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, 100, 50));

        add(new javax.swing.JLabel("Buscar:"),
            new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 470, 60, 28));
        txtBuscar = new javax.swing.JTextField();
        add(txtBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 470, 230, 28));

        txtBuscar.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
        });

        tblHabitaciones = new javax.swing.JTable(modeloHabitaciones);
        sorter = new javax.swing.table.TableRowSorter<>(modeloHabitaciones);
        tblHabitaciones.setRowSorter(sorter);
        add(new javax.swing.JScrollPane(tblHabitaciones),
            new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 510, 290, 150));

        tblHabitaciones.getSelectionModel().addListSelectionListener(e -> {
            int vf = tblHabitaciones.getSelectedRow();
            if (!e.getValueIsAdjusting() && vf >= 0) {
                int f = tblHabitaciones.convertRowIndexToModel(vf);
                seleccionarModulo(Integer.parseInt(modeloHabitaciones.getValueAt(f, 1).toString()));
                jTextField1.setText(modeloHabitaciones.getValueAt(f, 2).toString());
                txtLetra.setText(modeloHabitaciones.getValueAt(f, 3).toString());
                jTextField2.setText(modeloHabitaciones.getValueAt(f, 4).toString());
                if ("Activo".equals(modeloHabitaciones.getValueAt(f, 5))) {
                    grupoEstado.setSelectedCheckbox(checkbox1);
                } else {
                    grupoEstado.setSelectedCheckbox(checkbox2);
                }
            }
        });

        setPreferredSize(new java.awt.Dimension(340, 700));
        cargarModulos();
        recargarTabla();
    }

    private void cargarModulos() {
        cmbModulo.removeAllItems();
        try {
            for (Modulo m : Servicios.modulos.listar()) {
                cmbModulo.addItem(new ItemModulo(m));
            }
        } catch (SQLException | RuntimeException ex) {
            Servicios.mostrarError(this, ex);
        }
        cmbModulo.setSelectedIndex(-1);
    }

    private void seleccionarModulo(int idModulo) {
        for (int i = 0; i < cmbModulo.getItemCount(); i++) {
            if (cmbModulo.getItemAt(i).modulo.getIdModulo() == idModulo) {
                cmbModulo.setSelectedIndex(i);
                return;
            }
        }
        cmbModulo.setSelectedIndex(-1);
    }

    // Carga las habitaciones desde la base de datos.
    private void recargarTabla() {
        modeloHabitaciones.setRowCount(0);
        try {
            for (Habitacion h : Servicios.habitaciones.listar()) {
                modeloHabitaciones.addRow(new Object[]{
                    h.getIdHabitacion(), h.getIdModulo(), h.getPiso(), h.getLetraHabitacion(),
                    h.getCapacidad(), h.isActivo() ? "Activo" : "Inactivo"});
            }
        } catch (SQLException | RuntimeException ex) {
            Servicios.mostrarError(this, ex);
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

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        checkbox1 = new java.awt.Checkbox();
        checkbox2 = new java.awt.Checkbox();
        jButton1 = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Habitaciones");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, 170, -1));

        jLabel2.setText("Piso");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 120, 30));

        jTextField1.addActionListener(this::jTextField1ActionPerformed);
        add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 140, 30));

        jLabel3.setText("Habitacion");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 180, 130, 20));
        add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 202, 150, 30));

        jLabel4.setText("Activo / Inactivo");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, -1, -1));

        checkbox1.setLabel("Activo");
        add(checkbox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 290, 130, 40));

        checkbox2.setLabel("Inactivo");
        add(checkbox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 100, 40));

        jButton1.setBackground(new java.awt.Color(0, 153, 0));
        jButton1.setText("Guardar");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 390, 90, 50));
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    // Boton "Guardar": registra una habitacion NUEVA.
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Habitacion hab = leerFormulario();
        if (hab == null) {
            return;
        }
        try {
            int id = Servicios.habitaciones.registrar(hab);
            aplicarEstado(id);
            limpiarFormulario();
            recargarTabla();
            javax.swing.JOptionPane.showMessageDialog(this, "Habitación guardada con éxito");
        } catch (SQLException | RuntimeException ex) {
            Servicios.mostrarError(this, ex);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    // Boton "Actualizar": modifica la habitacion seleccionada en la tabla.
    private void actualizarHabitacion() {
        int vf = tblHabitaciones.getSelectedRow();
        if (vf < 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Seleccione una fila de la tabla para actualizar.");
            return;
        }
        int f = tblHabitaciones.convertRowIndexToModel(vf);
        int idHabitacion = Integer.parseInt(modeloHabitaciones.getValueAt(f, 0).toString());

        Habitacion hab = leerFormulario();
        if (hab == null) {
            return;
        }
        hab.setIdHabitacion(idHabitacion);

        try {
            if (!Servicios.habitaciones.modificar(hab)) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "La habitación ya no existe en la base de datos.");
                return;
            }
            aplicarEstado(idHabitacion);
            limpiarFormulario();
            tblHabitaciones.clearSelection();
            recargarTabla();
            javax.swing.JOptionPane.showMessageDialog(this, "Habitación actualizada con éxito");
        } catch (SQLException | RuntimeException ex) {
            Servicios.mostrarError(this, ex);
        }
    }

    // Lee y valida el formulario. Devuelve null (y avisa) si hay algun error.
    private Habitacion leerFormulario() {
        String piso = jTextField1.getText().trim();
        String capacidad = jTextField2.getText().trim();
        String letra = txtLetra.getText().trim();
        ItemModulo item = (ItemModulo) cmbModulo.getSelectedItem();

        if (piso.isEmpty() || capacidad.isEmpty() || letra.isEmpty() || item == null
                || grupoEstado.getSelectedCheckbox() == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Complete todos los campos.");
            return null;
        }

        int p;
        int c;
        try {
            p = Integer.parseInt(piso);
            c = Integer.parseInt(capacidad);
            // El piso puede ser 0 (planta baja); el rango maximo lo valida GestorHabitacion.
            if (p < 0 || c <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "El piso debe ser un número (0 o más) y la capacidad un número mayor que 0.");
            return null;
        }
        return new Habitacion(item.modulo.getIdModulo(), letra, p, c);
    }

    // El estado Activo/Inactivo se guarda con activar()/desactivar() (columna "activo").
    private void aplicarEstado(int idHabitacion) throws SQLException {
        if (checkbox1.getState()) {
            Servicios.habitaciones.activar(idHabitacion);
        } else {
            Servicios.habitaciones.desactivar(idHabitacion);
        }
    }

    private void limpiarFormulario() {
        jTextField1.setText("");
        jTextField2.setText("");
        txtLetra.setText("");
        cmbModulo.setSelectedIndex(-1);
        grupoEstado.setSelectedCheckbox(null);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private java.awt.Checkbox checkbox1;
    private java.awt.Checkbox checkbox2;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
