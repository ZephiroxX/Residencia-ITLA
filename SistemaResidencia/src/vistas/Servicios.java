package vistas;

import Dao.*;
import Logica.*;
import persistencia.*;
import java.awt.Component;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;

/**
 * Punto unico donde la capa grafica obtiene la capa de logica (los Gestores).
 *
 * Arquitectura en 3 capas:
 *   vistas (presentacion)  ->  Logica (Gestores)  ->  Dao / persistencia (SQL Server)
 *
 * Las ventanas NUNCA hablan con la base de datos directamente: siempre pasan
 * por un Gestor, y cada Gestor recibe su DAO (inyeccion de dependencias).
 */
public final class Servicios {

    // Valores que la interfaz usa cuando la ventana no pide el dato.
    public static final String ESTADO_ASIGNACION_ACTIVA = "Activa";
    public static final String ESTADO_ASIGNACION_FINALIZADA = "Finalizada";
    /** Duracion por defecto (en meses) de una asignacion de habitacion nueva. */
    public static final int MESES_ASIGNACION = 12;
    public static final String TIPO_TELEFONO_USUARIO = "Movil";

    private static final DateTimeFormatter FORMATO_VISTA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Gestores (campos no finales para poder sustituirlos en pruebas).
    public static GestorUsuario usuarios;
    public static GestorTelefonoUsuario telefonosUsuario;
    public static GestorRol roles;
    public static GestorCarrera carreras;
    public static GestorEstudiante estudiantes;
    public static GestorModulo modulos;
    public static GestorHabitacion habitaciones;
    public static GestorZonaComun zonasComunes;
    public static GestorAsignacionHabitacion asignaciones;
    public static GestorIncidencia incidencias;

    static {
        DAOUsuario daoUsuario = new DAOUsuarioImpl();
        DAOTelefonoUsuario daoTelefonoUsuario = new DAOTelefonoUsuarioImpl();
        DAORol daoRol = new DAORolImpl();
        DAOCarrera daoCarrera = new DAOCarreraImpl();
        DAOEstudiante daoEstudiante = new DAOEstudianteImpl();
        DAOModulo daoModulo = new DAOModuloImpl();
        DAOHabitacion daoHabitacion = new DAOHabitacionImpl();
        DAOZonaComun daoZonaComun = new DAOZonaComunImpl();
        DAOAsignacionHabitacion daoAsignacion = new DAOAsignacionHabitacionImpl();
        DAOIncidencia daoIncidencia = new DAOIncidenciaImpl();

        usuarios = new GestorUsuario(daoUsuario);
        telefonosUsuario = new GestorTelefonoUsuario(daoTelefonoUsuario);
        roles = new GestorRol(daoRol);
        carreras = new GestorCarrera(daoCarrera);
        estudiantes = new GestorEstudiante(daoEstudiante, daoCarrera);
        modulos = new GestorModulo(daoModulo);
        habitaciones = new GestorHabitacion(daoHabitacion, daoModulo);
        zonasComunes = new GestorZonaComun(daoZonaComun, daoModulo);
        asignaciones = new GestorAsignacionHabitacion(daoAsignacion, daoEstudiante, daoHabitacion, daoModulo);
        incidencias = new GestorIncidencia(daoIncidencia, daoUsuario, daoEstudiante, daoHabitacion, daoZonaComun);
    }

    private Servicios() {
    }

    // ------------------------------------------------------------------
    // Mensajes de error
    // ------------------------------------------------------------------

    /**
     * Muestra un error de forma amigable: los errores de validacion de la
     * logica (IllegalArgumentException) salen como advertencia; los errores de
     * SQL como problema con la base de datos.
     */
    public static void mostrarError(Component padre, Exception ex) {
        if (ex instanceof IllegalArgumentException) {
            JOptionPane.showMessageDialog(padre, ex.getMessage(),
                    "Revisa los datos", JOptionPane.WARNING_MESSAGE);
        } else if (ex instanceof SQLException) {
            java.util.logging.Logger.getLogger(Servicios.class.getName())
                    .log(java.util.logging.Level.SEVERE, "Error de base de datos", ex);
            JOptionPane.showMessageDialog(padre,
                    "No se pudo completar la operacion con la base de datos.\n"
                    + "Verifica que SQL Server este encendido y que los datos de\n"
                    + "persistencia/Conexion.java sean correctos.\n\nDetalle: " + ex.getMessage(),
                    "Error de base de datos", JOptionPane.ERROR_MESSAGE);
        } else {
            java.util.logging.Logger.getLogger(Servicios.class.getName())
                    .log(java.util.logging.Level.SEVERE, "Error inesperado", ex);
            JOptionPane.showMessageDialog(padre, "Ocurrio un error: " + ex,
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ------------------------------------------------------------------
    // Fechas
    // ------------------------------------------------------------------

    /** Acepta dd/MM/yyyy o yyyy-MM-dd. Lanza IllegalArgumentException si no es valida. */
    public static java.sql.Date parsearFecha(String texto, String nombreCampo) {
        String t = texto == null ? "" : texto.trim();
        try {
            if (t.matches("\\d{4}-\\d{1,2}-\\d{1,2}")) {
                return java.sql.Date.valueOf(LocalDate.parse(t, DateTimeFormatter.ofPattern("yyyy-M-d")));
            }
            if (t.matches("\\d{1,2}/\\d{1,2}/\\d{4}")) {
                return java.sql.Date.valueOf(LocalDate.parse(t, DateTimeFormatter.ofPattern("d/M/yyyy")));
            }
        } catch (DateTimeParseException ex) {
            // cae al mensaje de abajo
        }
        throw new IllegalArgumentException(
                "La " + nombreCampo + " no es valida. Usa el formato DD/MM/AAAA (ej. 25/12/2026).");
    }

    public static String formatearFecha(java.sql.Date fecha) {
        return fecha == null ? "-" : fecha.toLocalDate().format(FORMATO_VISTA);
    }

    public static String hoy() {
        return LocalDate.now().format(FORMATO_VISTA);
    }
}
