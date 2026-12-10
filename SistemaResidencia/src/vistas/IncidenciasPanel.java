/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vistas;

import Logica.Habitacion;
import Logica.Incidencia;
import Logica.ZonaComun;
import java.sql.SQLException;

/**
 *
 * @author alond
 */
public class IncidenciasPanel extends javax.swing.JPanel {
public static final javax.swing.table.DefaultTableModel modeloIncidencias =
        new javax.swing.table.DefaultTableModel(
            new String[]{"ID", "Título", "Reporte", "Estado", "Fecha apertura", "Fecha cierre"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };

    private javax.swing.JTable tblIncidencias;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.table.TableRowSorter<javax.swing.table.DefaultTableModel> sorter;

    // Campos que la BD exige y el formulario no tenia:
    //  - titulo (maximo 10 caracteres, lo valida GestorIncidencia)
    //  - tipo de incidencia
    //  - ubicacion: una habitacion O una zona comun
    private javax.swing.JTextField txtTitulo;
    private javax.swing.JComboBox<String> cmbTipo;
    private javax.swing.JComboBox<Ubicacion> cmbUbicacion;

    /** Elemento del selector de ubicacion: una habitacion o una zona comun. */
    private static class Ubicacion {

        final Integer idHabitacion;
        final Integer idZonaComun;
        final String texto;

        Ubicacion(Integer idHabitacion, Integer idZonaComun, String texto) {
            this.idHabitacion = idHabitacion;
            this.idZonaComun = idZonaComun;
            this.texto = texto;
        }

        @Override
        public String toString() {
            return texto;
        }
    }

    /**
     * Creates new form IncidenciasPanel
     */
    public IncidenciasPanel() {
        initComponents();

        // Segunda columna: titulo, tipo y ubicacion de la incidencia.
        add(new javax.swing.JLabel("Título (máx. 10 letras)"),
            new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 330, 160, 40));
        txtTitulo = new javax.swing.JTextField();
        add(txtTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 370, 150, 28));

        add(new javax.swing.JLabel("Tipo de incidencia"),
            new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 400, 150, 30));
        cmbTipo = new javax.swing.JComboBox<>(new String[]{
            "Mantenimiento", "Limpieza", "Seguridad", "Disciplina", "Otro"});
        cmbTipo.setEditable(true);
        add(cmbTipo, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 430, 150, 28));

        add(new javax.swing.JLabel("Habitación / zona común"),
            new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 470, 160, 30));
        cmbUbicacion = new javax.swing.JComboBox<>();
        add(cmbUbicacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 500, 160, 28));

        jTextField2.setText(Servicios.hoy());
        jTextField2.setToolTipText("Formato DD/MM/AAAA");
        jTextField1.setToolTipText("Formato DD/MM/AAAA");

        add(new javax.swing.JLabel("Buscar:"),
            new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 640, 60, 28));
        txtBuscar = new javax.swing.JTextField();
        add(txtBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 640, 270, 28));

        txtBuscar.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
        });

        tblIncidencias = new javax.swing.JTable(modeloIncidencias);
        sorter = new javax.swing.table.TableRowSorter<>(modeloIncidencias);
        tblIncidencias.setRowSorter(sorter);
        add(new javax.swing.JScrollPane(tblIncidencias),
            new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 680, 330, 150));

        setPreferredSize(new java.awt.Dimension(360, 850));
        cargarUbicaciones();
        recargarTabla();
    }

    // Habitaciones y zonas comunes activas, para elegir donde ocurrio la incidencia.
    private void cargarUbicaciones() {
        cmbUbicacion.removeAllItems();
        cmbUbicacion.addItem(new Ubicacion(null, null, "Seleccione..."));
        try {
            for (Habitacion h : Servicios.habitaciones.listar()) {
                if (h.isActivo()) {
                    cmbUbicacion.addItem(new Ubicacion(h.getIdHabitacion(), null,
                        h + " (Módulo " + h.getIdModulo() + ")"));
                }
            }
            for (ZonaComun z : Servicios.zonasComunes.listar()) {
                if (z.isActivo()) {
                    cmbUbicacion.addItem(new Ubicacion(null, z.getIdZonaComun(),
                        "Zona: " + z + " (Módulo " + z.getIdModulo() + ")"));
                }
            }
        } catch (SQLException | RuntimeException ex) {
            Servicios.mostrarError(this, ex);
        }
    }

    // Carga las incidencias desde la base de datos.
    private void recargarTabla() {
        modeloIncidencias.setRowCount(0);
        try {
            for (Incidencia i : Servicios.incidencias.listar()) {
                modeloIncidencias.addRow(new Object[]{
                    i.getIdIncidencias(), i.getTitulo(), i.getIncidenciasDescription(),
                    i.getEstado(), Servicios.formatearFecha(i.getFechaRegistro()),
                    Servicios.formatearFecha(i.getFecha_cierre())});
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
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel2 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Incidencias");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 20, 140, 40));

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 330, 210));

        jLabel2.setText("Reporte:");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 76, 190, 20));

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Opciones", "Pendiente", "En Proceso \t", "Aprobado" }));
        jComboBox1.addActionListener(this::jComboBox1ActionPerformed);
        add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, 100, -1));

        jLabel3.setText("Estado de la insidencia ");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 330, 150, 40));

        jLabel4.setText("Fecha de Cierre ");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 470, 130, 30));
        add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 500, 140, 30));

        jLabel5.setText("Fecha de Apertura ");
        add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 400, 130, 30));
        add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 430, 140, 30));

        jButton1.setBackground(new java.awt.Color(0, 102, 0));
        jButton1.setText("Guardar");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 570, 100, 50));
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    // Boton "Guardar": registra la incidencia en la base de datos.
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String reporte = jTextArea1.getText().trim();
        String apertura = jTextField2.getText().trim();
        String cierre = jTextField1.getText().trim();
        String titulo = txtTitulo.getText().trim();
        Object tipoItem = cmbTipo.getEditor().getItem();
        String tipo = tipoItem == null ? "" : tipoItem.toString().trim();
        Ubicacion ubicacion = (Ubicacion) cmbUbicacion.getSelectedItem();

        if (reporte.isEmpty() || apertura.isEmpty() || jComboBox1.getSelectedIndex() == 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Complete el reporte, el estado y la fecha de apertura.");
            return;
        }
        if (titulo.isEmpty() || tipo.isEmpty()
                || ubicacion == null || (ubicacion.idHabitacion == null && ubicacion.idZonaComun == null)) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Complete el título, el tipo de incidencia y la habitación o zona común.");
            return;
        }
        if (titulo.length() > 10) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "El título no puede superar los 10 caracteres.");
            return;
        }
        if (cierre.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Escriba la fecha de cierre (DD/MM/AAAA).");
            return;
        }
        if (Sesion.getUsuario() == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "Debe iniciar sesión para registrar incidencias.");
            return;
        }

        try {
            Incidencia inc = new Incidencia();
            inc.setIdIncidencias(siguienteId());
            inc.setIdUsuario(Sesion.getUsuario().getIdUsuario()); // quien reporta
            inc.setIdEstudiante(null);
            inc.setIdHabitacion(ubicacion.idHabitacion);
            inc.setIdZonaComun(ubicacion.idZonaComun);
            inc.setTitulo(titulo);
            inc.setIncidenciasDescription(reporte);
            inc.setTipoIncidencia(tipo);
            inc.setEstado(jComboBox1.getSelectedItem().toString().trim());
            inc.setFechaRegistro(Servicios.parsearFecha(apertura, "fecha de apertura"));
            inc.setFecha_cierre(Servicios.parsearFecha(cierre, "fecha de cierre"));

            Servicios.incidencias.registrar(inc);

            jTextArea1.setText("");
            jTextField1.setText("");
            jTextField2.setText(Servicios.hoy());
            txtTitulo.setText("");
            cmbUbicacion.setSelectedIndex(0);
            jComboBox1.setSelectedIndex(0);
            recargarTabla();
            javax.swing.JOptionPane.showMessageDialog(this, "Incidencia guardada con éxito");
        } catch (SQLException | RuntimeException ex) {
            Servicios.mostrarError(this, ex);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    // La tabla incidencias NO genera su id sola (el DAO lo inserta), asi que se calcula aqui.
    private int siguienteId() throws SQLException {
        int max = 0;
        for (Incidencia i : Servicios.incidencias.listar()) {
            max = Math.max(max, i.getIdIncidencias());
        }
        return max + 1;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
