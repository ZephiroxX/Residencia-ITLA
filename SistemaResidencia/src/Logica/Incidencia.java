package Logica;

import java.sql.Date;

public class Incidencia {

    private int idIncidencias;
    private int idUsuario;
    private Integer idEstudiante;
    private Integer idHabitacion;
    private Integer idZonaComun;
    private String titulo;
    private String incidenciasDescription;
    private String tipoIncidencia;
    private String estado;
    private Date fechaRegistro;
    private Date fecha_cierre;

    //Constructor vacio
    public Incidencia() {
    }

    //Constructor para representar una incidencia
    public Incidencia(int idIncidencias, int idUsuario,
            Integer idEstudiante, Integer idHabitacion,
            Integer idZonaComun, String titulo,
            String incidenciasDescription, String tipoIncidencia,
            String estado, Date fechaRegistro, Date fecha_cierre) {

        this.idIncidencias = idIncidencias;
        this.idUsuario = idUsuario;
        this.idEstudiante = idEstudiante;
        this.idHabitacion = idHabitacion;
        this.idZonaComun = idZonaComun;
        this.titulo = titulo;
        this.incidenciasDescription = incidenciasDescription;
        this.tipoIncidencia = tipoIncidencia;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
        this.fecha_cierre = fecha_cierre;
    }

    public int getIdIncidencias() {
        return idIncidencias;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public Integer getIdEstudiante() {
        return idEstudiante;
    }

    public Integer getIdHabitacion() {
        return idHabitacion;
    }

    public Integer getIdZonaComun() {
        return idZonaComun;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getIncidenciasDescription() {
        return incidenciasDescription;
    }

    public String getTipoIncidencia() {
        return tipoIncidencia;
    }

    public String getEstado() {
        return estado;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public Date getFecha_cierre() {
        return fecha_cierre;
    }

    public void setIdIncidencias(int idIncidencias) {
        this.idIncidencias = idIncidencias;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public void setIdEstudiante(Integer idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public void setIdHabitacion(Integer idHabitacion) {
        this.idHabitacion = idHabitacion;
    }

    public void setIdZonaComun(Integer idZonaComun) {
        this.idZonaComun = idZonaComun;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setIncidenciasDescription(String incidenciasDescription) {
        this.incidenciasDescription = incidenciasDescription;
    }

    public void setTipoIncidencia(String tipoIncidencia) {
        this.tipoIncidencia = tipoIncidencia;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public void setFecha_cierre(Date fecha_cierre) {
        this.fecha_cierre = fecha_cierre;
    }

    @Override
    public String toString() {
        return "Incidencia " + idIncidencias
                + " - " + titulo
                + " - Estado: " + estado;
    }
}
