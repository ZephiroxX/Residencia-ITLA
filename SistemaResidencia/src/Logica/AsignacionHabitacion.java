package Logica;

import java.sql.Date;

public class AsignacionHabitacion {

    private int idAsignacionHabitacion;
    private Date fechaInicio;
    private Date fechaFindate;
    private String estadoAsignacion;
    private int idEstudiante;
    private int idModulo;
    private int idHabitacion;

    //Constructor para registrar una asignacion nueva
    public AsignacionHabitacion(Date fechaInicio, Date fechaFindate, String estadoAsignacion, int idEstudiante, int idModulo, int idHabitacion) {
        this.fechaInicio = fechaInicio;
        this.fechaFindate = fechaFindate;
        this.estadoAsignacion = estadoAsignacion;
        this.idEstudiante = idEstudiante;
        this.idModulo = idModulo;
        this.idHabitacion = idHabitacion;
    }

    //Constructor para representar una asignacion existente
    public AsignacionHabitacion(int idAsignacionHabitacion, Date fechaInicio, Date fechaFindate, String estadoAsignacion, int idEstudiante, int idModulo, int idHabitacion) {
        this.idAsignacionHabitacion = idAsignacionHabitacion;
        this.fechaInicio = fechaInicio;
        this.fechaFindate = fechaFindate;
        this.estadoAsignacion = estadoAsignacion;
        this.idEstudiante = idEstudiante;
        this.idModulo = idModulo;
        this.idHabitacion = idHabitacion;
    }

    public int getIdAsignacionHabitacion() {
        return idAsignacionHabitacion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public Date getFechaFindate() {
        return fechaFindate;
    }

    public String getEstadoAsignacion() {
        return estadoAsignacion;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public int getIdModulo() {
        return idModulo;
    }

    public int getIdHabitacion() {
        return idHabitacion;
    }

    public void setIdAsignacionHabitacion(int idAsignacionHabitacion) {
        this.idAsignacionHabitacion = idAsignacionHabitacion;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setFechaFindate(Date fechaFindate) {
        this.fechaFindate = fechaFindate;
    }

    public void setEstadoAsignacion(String estadoAsignacion) {
        this.estadoAsignacion = estadoAsignacion;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public void setIdModulo(int idModulo) {
        this.idModulo = idModulo;
    }

    public void setIdHabitacion(int idHabitacion) {
        this.idHabitacion = idHabitacion;
    }

    @Override
    public String toString() {
        return "Asignacion " + idAsignacionHabitacion
                + " - Estudiante " + idEstudiante
                + " - Habitacion " + idHabitacion;
    }
}
