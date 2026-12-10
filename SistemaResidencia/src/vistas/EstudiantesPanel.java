/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vistas;

import Logica.AsignacionHabitacion;
import Logica.Carrera;
import Logica.Estudiante;
import Logica.Habitacion;
import Logica.Modulo;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import org.netbeans.lib.awtextra.AbsoluteConstraints;

/**
 *
 * @author alond
 */
public class EstudiantesPanel extends javax.swing.JPanel {

    // ---- Campos que se agregan por codigo (la BD los exige y el formulario no los tenia) ----
    // txtMatricula = idEstudiante (la BD NO lo genera solo, lo escribe el usuario)
    private javax.swing.JTextField txtMatricula;
    private javax.swing.JTextField txtCorreo;
    // Selectores que reemplazan a los campos de texto Carrera / Modulo / Habitacion,
    // para que siempre se guarden ids validos (llaves foraneas).
    private javax.swing.JComboBox<Object> cmbCarrera;
    private javax.swing.JComboBox<Opcion> cmbModulo;
    private javax.swing.JComboBox<Opcion> cmbHabitacion;

    /** Elemento de un selector: muestra un texto y guarda el objeto de la BD. */
    private static class Opcion {

        final Object valor;
        final String texto;

        Opcion(Object valor, String texto) {
            this.valor = valor;
            this.texto = texto;
        }

        @Override
        public String toString() {
            return texto;
        }
    }

    private static final String SIN_ASIGNAR = "(Sin asignar)";

    /**
     * Creates new form EstudiantesPanel
     */
    public EstudiantesPanel() {
        initComponents();
         setPreferredSize(new java.awt.Dimension(400, 700));
        prepararCampos();
        cargarSelectores();
    }

    // Reutiliza las posiciones del formulario original, y agrega Matricula y Correo
    // en una segunda columna a la derecha.
    private void prepararCampos() {
        jTextField5.setVisible(false); // Carrera (ahora selector)
        jTextField7.setVisible(false); // Modulo (ahora selector)
        jTextField6.setVisible(false); // Habitacion (ahora selector)

        cmbCarrera = new javax.swing.JComboBox<>();
        cmbCarrera.setEditable(true);
        cmbCarrera.setToolTipText("Elige una carrera o escribe una nueva");
        add(cmbCarrera, new AbsoluteConstraints(20, 350, 170, 30));

        cmbModulo = new javax.swing.JComboBox<>();
        add(cmbModulo, new AbsoluteConstraints(20, 430, 170, 30));
        cmbModulo.addActionListener(e -> cargarHabitaciones());

        cmbHabitacion = new javax.swing.JComboBox<>();
        add(cmbHabitacion, new AbsoluteConstraints(20, 520, 170, 30));

        javax.swing.JLabel lblMatricula = new javax.swing.JLabel("Matrícula");
        add(lblMatricula, new AbsoluteConstraints(210, 90, 150, 30));
        txtMatricula = new javax.swing.JTextField();
        add(txtMatricula, new AbsoluteConstraints(210, 120, 170, 30));

        javax.swing.JLabel lblCorreo = new javax.swing.JLabel("Correo institucional");
        add(lblCorreo, new AbsoluteConstraints(210, 160, 170, 30));
        txtCorreo = new javax.swing.JTextField();
        add(txtCorreo, new AbsoluteConstraints(210, 190, 170, 30));
    }

    private void cargarSelectores() {
        try {
            cmbCarrera.removeAllItems();
            for (Carrera c : Servicios.carreras.listar()) {
                cmbCarrera.addItem(c);
            }
            cmbCarrera.setSelectedIndex(-1);

            cmbModulo.removeAllItems();
            cmbModulo.addItem(new Opcion(null, SIN_ASIGNAR));
            for (Modulo m : Servicios.modulos.listar()) {
                cmbModulo.addItem(new Opcion(m, etiqueta(m)));
            }
        } catch (SQLException | RuntimeException ex) {
            Servicios.mostrarError(this, ex);
        }
        cargarHabitaciones();
    }

    // Las habitaciones disponibles dependen del modulo elegido.
    private void cargarHabitaciones() {
        cmbHabitacion.removeAllItems();
        cmbHabitacion.addItem(new Opcion(null, SIN_ASIGNAR));
        Modulo modulo = moduloElegido();
        if (modulo == null) {
            return;
        }
        try {
            for (Habitacion h : Servicios.habitaciones.listarPorModulo(modulo.getIdModulo())) {
                cmbHabitacion.addItem(new Opcion(h, etiqueta(h)));
            }
        } catch (SQLException | RuntimeException ex) {
            Servicios.mostrarError(this, ex);
        }
    }

    // Textos que se muestran tanto en los selectores como en la tabla.
    private static String etiqueta(Modulo m) {
        return m.toString() + (m.isActivo() ? "" : " [inactivo]");
    }

    private static String etiqueta(Habitacion h) {
        return h.toString() + (h.isActivo() ? "" : " [inactiva]");
    }

    private Modulo moduloElegido() {
        Opcion o = (Opcion) cmbModulo.getSelectedItem();
        return (o == null) ? null : (Modulo) o.valor;
    }

    private Habitacion habitacionElegida() {
        Opcion o = (Opcion) cmbHabitacion.getSelectedItem();
        return (o == null) ? null : (Habitacion) o.valor;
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
        jTextField3 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jTextField7 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jScrollBar1 = new javax.swing.JScrollBar();

        setBackground(new java.awt.Color(255, 255, 255));
        setForeground(new java.awt.Color(255, 255, 255));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Registre el Estudiante");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, 190, 60));

        jLabel2.setText("Nombre");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 150, 30));
        add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 170, 30));

        jLabel3.setText("Apellido");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 100, 30));
        add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, 170, 30));

        jLabel4.setText("Cedula");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 100, 30));

        jTextField3.addActionListener(this::jTextField3ActionPerformed);
        add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 170, 30));

        jLabel6.setText("Carrera");
        add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 70, 30));
        add(jTextField5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 350, 170, 30));

        jLabel7.setText("Modulo");
        add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, 120, 30));

        jTextField6.addActionListener(this::jTextField6ActionPerformed);
        add(jTextField6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 520, 170, 30));

        jButton1.setBackground(new java.awt.Color(0, 153, 51));
        jButton1.setText("Grabar ");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 630, 100, 40));
        add(jTextField7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 430, 170, 30));

        jLabel8.setText("Habitacion");
        add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 480, 120, 30));
        add(jScrollBar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 230, 0, 190));
    }// </editor-fold>//GEN-END:initComponents

    // Boton "Grabar": guarda un estudiante NUEVO en la base de datos.
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Estudiante e = leerFormulario();
        if (e == null) {
            return;
        }
        try {
            validarAsignacion(e.getIdEstudiante());
            int idCarrera = resolverCarrera();
            if (idCarrera <= 0) {
                return; // el usuario cancelo la creacion de la carrera
            }
            e.setIdCarrera(idCarrera);

            Servicios.estudiantes.registrar(e);
            sincronizarAsignacion(e.getIdEstudiante());

            recargarTabla();
            javax.swing.JOptionPane.showMessageDialog(this, "Estudiante agregado con éxito");
            limpiar();
            cargarSelectores(); // por si se creo una carrera nueva
        } catch (SQLException | RuntimeException ex) {
            Servicios.mostrarError(this, ex);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    // Boton "Actualizar" del menu: modifica al estudiante seleccionado en la tabla.
    public void actualizar(int matricula) {
        Estudiante e = leerFormulario();
        if (e == null) {
            return;
        }
        if (e.getIdEstudiante() != matricula) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "La matrícula no se puede cambiar. Para otra matrícula registre un estudiante nuevo.",
                    "Revisa los datos", javax.swing.JOptionPane.WARNING_MESSAGE);
            txtMatricula.setText(String.valueOf(matricula));
            return;
        }
        try {
            validarAsignacion(matricula);
            int idCarrera = resolverCarrera();
            if (idCarrera <= 0) {
                return;
            }
            e.setIdCarrera(idCarrera);

            if (!Servicios.estudiantes.modificar(e)) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "El estudiante ya no existe en la base de datos.");
                return;
            }
            sincronizarAsignacion(matricula);

            recargarTabla();
            javax.swing.JOptionPane.showMessageDialog(this, "Estudiante actualizado con éxito");
            cargarSelectores();
        } catch (SQLException | RuntimeException ex) {
            Servicios.mostrarError(this, ex);
        }
    }

    // ---------------------------------------------------------------------
    //  Lectura y validacion del formulario
    // ---------------------------------------------------------------------

    // Devuelve el estudiante con los datos escritos (sin idCarrera), o null si hay un error.
    private Estudiante leerFormulario() {
        String matricula = txtMatricula.getText().trim();
        String nombre = jTextField1.getText().trim();
        String apellido = jTextField2.getText().trim();
        String cedula = jTextField3.getText().trim();
        String correo = txtCorreo.getText().trim();
        String carrera = textoCarrera();

        if (matricula.isEmpty() || nombre.isEmpty() || apellido.isEmpty()
                || cedula.isEmpty() || correo.isEmpty() || carrera.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Complete todos los campos.", "Campos vacíos",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return null;
        }

        int id;
        try {
            id = Integer.parseInt(matricula);
            if (id <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "La matrícula debe ser un número mayor que 0.", "Revisa los datos",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return null;
        }

        if (moduloElegido() != null && habitacionElegida() == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elija también la habitación del módulo (o deje el módulo sin asignar).",
                    "Revisa los datos", javax.swing.JOptionPane.WARNING_MESSAGE);
            return null;
        }

        Estudiante e = new Estudiante();
        e.setIdEstudiante(id);
        e.setNombre(nombre);
        e.setApellido(apellido);
        e.setCedula(cedula);
        e.setCorreoInstitucional(correo);
        return e;
    }

    private String textoCarrera() {
        Object item = cmbCarrera.getEditor().getItem();
        return item == null ? "" : item.toString().trim();
    }

    // Convierte el texto de la carrera en un idCarrera. Si la carrera no existe,
    // pregunta si se quiere crear (la BD guarda las carreras en su propia tabla).
    private int resolverCarrera() throws SQLException {
        String nombre = textoCarrera();
        int maxId = 0;
        for (Carrera c : Servicios.carreras.listar()) {
            if (c.getNombreCarrera().equalsIgnoreCase(nombre)) {
                return c.getIdCarrera();
            }
            maxId = Math.max(maxId, c.getIdCarrera());
        }

        int r = javax.swing.JOptionPane.showConfirmDialog(this,
                "La carrera \"" + nombre + "\" no existe. ¿Desea crearla?",
                "Carrera nueva", javax.swing.JOptionPane.YES_NO_OPTION);
        if (r != javax.swing.JOptionPane.YES_OPTION) {
            return -1;
        }
        Carrera nueva = new Carrera(maxId + 1, nombre);
        Servicios.carreras.registrar(nueva);
        return nueva.getIdCarrera();
    }

    // ---------------------------------------------------------------------
    //  Modulo / habitacion  ->  tabla asignacion_habitacion
    // ---------------------------------------------------------------------

    // La habitacion elegida no puede estar llena (se revisa ANTES de guardar al estudiante).
    private void validarAsignacion(int idEstudiante) throws SQLException {
        Habitacion hab = habitacionElegida();
        if (hab == null) {
            return;
        }
        int ocupantes = 0;
        for (AsignacionHabitacion a : Servicios.asignaciones.listarPorHabitacion(hab.getIdHabitacion())) {
            if (esActiva(a) && a.getIdEstudiante() != idEstudiante) {
                ocupantes++;
            }
        }
        if (ocupantes >= hab.getCapacidad()) {
            throw new IllegalArgumentException("La " + hab + " ya está llena (capacidad: "
                    + hab.getCapacidad() + ").");
        }
    }

    private static boolean esActiva(AsignacionHabitacion a) {
        return Servicios.ESTADO_ASIGNACION_ACTIVA.equalsIgnoreCase(a.getEstadoAsignacion());
    }

    // Asignacion vigente del estudiante (la activa con id mas alto) o null.
    private static AsignacionHabitacion asignacionActiva(int idEstudiante) throws SQLException {
        AsignacionHabitacion actual = null;
        for (AsignacionHabitacion a : Servicios.asignaciones.listarPorEstudiante(idEstudiante)) {
            if (esActiva(a) && (actual == null
                    || a.getIdAsignacionHabitacion() > actual.getIdAsignacionHabitacion())) {
                actual = a;
            }
        }
        return actual;
    }

    // Deja la tabla asignacion_habitacion de acuerdo con lo elegido en pantalla.
    private void sincronizarAsignacion(int idEstudiante) throws SQLException {
        Modulo modulo = moduloElegido();
        Habitacion hab = habitacionElegida();
        AsignacionHabitacion actual = asignacionActiva(idEstudiante);

        if (modulo == null || hab == null) {
            // "Sin asignar": si tenia una habitacion, se finaliza esa asignacion.
            if (actual != null) {
                java.sql.Date hoy = java.sql.Date.valueOf(LocalDate.now());
                actual.setEstadoAsignacion(Servicios.ESTADO_ASIGNACION_FINALIZADA);
                actual.setFechaFindate(hoy.before(actual.getFechaInicio()) ? actual.getFechaInicio() : hoy);
                Servicios.asignaciones.modificar(actual);
            }
            return;
        }

        if (actual == null) {
            LocalDate hoy = LocalDate.now();
            Servicios.asignaciones.registrar(new AsignacionHabitacion(
                    java.sql.Date.valueOf(hoy),
                    java.sql.Date.valueOf(hoy.plusMonths(Servicios.MESES_ASIGNACION)),
                    Servicios.ESTADO_ASIGNACION_ACTIVA,
                    idEstudiante, modulo.getIdModulo(), hab.getIdHabitacion()));
        } else if (actual.getIdModulo() != modulo.getIdModulo()
                || actual.getIdHabitacion() != hab.getIdHabitacion()) {
            actual.setIdModulo(modulo.getIdModulo());
            actual.setIdHabitacion(hab.getIdHabitacion());
            Servicios.asignaciones.modificar(actual);
        }
    }

    // ---------------------------------------------------------------------
    //  Tabla de estudiantes (vive en MenuPrincipal) y utilidades del formulario
    // ---------------------------------------------------------------------

    // Vuelve a cargar la tabla de estudiantes desde la base de datos.
    public static void recargarTabla() {
        javax.swing.table.DefaultTableModel modelo = MenuPrincipal.modeloEstudiantes;
        modelo.setRowCount(0);
        try {
            Map<Integer, Carrera> carreras = new HashMap<>();
            for (Carrera c : Servicios.carreras.listar()) {
                carreras.put(c.getIdCarrera(), c);
            }
            Map<Integer, Modulo> modulos = new HashMap<>();
            for (Modulo m : Servicios.modulos.listar()) {
                modulos.put(m.getIdModulo(), m);
            }
            Map<Integer, Habitacion> habitaciones = new HashMap<>();
            for (Habitacion h : Servicios.habitaciones.listar()) {
                habitaciones.put(h.getIdHabitacion(), h);
            }
            Map<Integer, AsignacionHabitacion> activas = new HashMap<>();
            for (AsignacionHabitacion a : Servicios.asignaciones.listar()) {
                if (esActiva(a)) {
                    activas.merge(a.getIdEstudiante(), a, (x, y)
                            -> x.getIdAsignacionHabitacion() >= y.getIdAsignacionHabitacion() ? x : y);
                }
            }

            for (Estudiante e : Servicios.estudiantes.listar()) {
                if (!e.isActivo()) {
                    continue; // los "eliminados" (desactivados) no se muestran
                }
                Carrera carrera = carreras.get(e.getIdCarrera());
                AsignacionHabitacion asig = activas.get(e.getIdEstudiante());
                Modulo modulo = (asig == null) ? null : modulos.get(asig.getIdModulo());
                Habitacion hab = (asig == null) ? null : habitaciones.get(asig.getIdHabitacion());

                modelo.addRow(new Object[]{
                    e.getIdEstudiante(), e.getNombre(), e.getApellido(), e.getCedula(),
                    e.getCorreoInstitucional(),
                    carrera == null ? "-" : carrera.getNombreCarrera(),
                    modulo == null ? "-" : etiqueta(modulo),
                    hab == null ? "-" : etiqueta(hab)
                });
            }
        } catch (SQLException | RuntimeException ex) {
            Servicios.mostrarError(null, ex);
        }
    }

    // Llena el formulario con una fila de la tabla:
    // {matricula, nombre, apellido, cedula, correo, carrera, modulo, habitacion}
    public void setDatos(Object[] d) {
        txtMatricula.setText(d[0].toString());
        jTextField1.setText(d[1].toString());
        jTextField2.setText(d[2].toString());
        jTextField3.setText(d[3].toString());
        txtCorreo.setText(d[4].toString());
        cmbCarrera.getEditor().setItem(d[5].toString());
        seleccionar(cmbModulo, d[6].toString());     // al elegir modulo se cargan sus habitaciones
        seleccionar(cmbHabitacion, d[7].toString());
    }

    private static void seleccionar(javax.swing.JComboBox<Opcion> combo, String texto) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).texto.equals(texto)) {
                combo.setSelectedIndex(i);
                return;
            }
        }
        combo.setSelectedIndex(0); // (Sin asignar)
    }

    public void limpiar() {
        txtMatricula.setText("");
        jTextField1.setText(""); jTextField2.setText(""); jTextField3.setText("");
        txtCorreo.setText("");
        cmbCarrera.setSelectedIndex(-1);
        cmbCarrera.getEditor().setItem("");
        cmbModulo.setSelectedIndex(0);
    }

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jTextField6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField6ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollBar jScrollBar1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    // End of variables declaration//GEN-END:variables
}
