package Logica;

import Dao.DAOIncidencia;
import Dao.DAOUsuario;
import Dao.DAOEstudiante;
import Dao.DAOHabitacion;
import Dao.DAOZonaComun;
import java.sql.SQLException;
import java.util.List;

public class GestorIncidencia {

    private DAOIncidencia daoIncidencia;
    private DAOUsuario daoUsuario;
    private DAOEstudiante daoEstudiante;
    private DAOHabitacion daoHabitacion;
    private DAOZonaComun daoZonaComun;

    public GestorIncidencia(DAOIncidencia daoIncidencia, DAOUsuario daoUsuario, DAOEstudiante daoEstudiante, DAOHabitacion daoHabitacion, DAOZonaComun daoZonaComun) {

        this.daoIncidencia = daoIncidencia;
        this.daoUsuario = daoUsuario;
        this.daoEstudiante = daoEstudiante;
        this.daoHabitacion = daoHabitacion;
        this.daoZonaComun = daoZonaComun;
    }

    //Obtiene un usuario y comprueba que exista y este activo
    private Usuario obtenerUsuarioActivo(int idUsuario)
            throws SQLException {

        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El id del usuario debe ser valido");
        }

        Usuario usuario = daoUsuario.buscarPorId(idUsuario);

        if (usuario == null) {
            throw new IllegalArgumentException("El usuario indicado no existe");
        }

        if (!usuario.isActivo()) {
            throw new IllegalArgumentException("El usuario se encuentra desactivado");
        }

        return usuario;
    }

    //Comprueba que el estudiante exista
    private Estudiante obtenerEstudiante(int idEstudiante)
            throws SQLException {

        if (idEstudiante <= 0) {
            throw new IllegalArgumentException("El id del estudiante debe ser valido");
        }

        Estudiante estudiante = daoEstudiante.buscarPorId(idEstudiante);

        if (estudiante == null) {
            throw new IllegalArgumentException("El estudiante indicado no existe");
        }

        return estudiante;
    }

    //Comprueba que la habitacion exista
    private Habitacion obtenerHabitacion(int idHabitacion) throws SQLException {

        if (idHabitacion <= 0) {
            throw new IllegalArgumentException("El id de la habitacion debe ser valido");
        }

        Habitacion habitacion = daoHabitacion.buscarPorId(idHabitacion);

        if (habitacion == null) {
            throw new IllegalArgumentException("La habitacion indicada no existe");
        }

        return habitacion;
    }

    //Comprueba que la zona comun exista
    private ZonaComun obtenerZonaComun(int idZonaComun) throws SQLException {

        if (idZonaComun <= 0) {
            throw new IllegalArgumentException("El id de la zona comun debe ser valido");
        }

        ZonaComun zona = daoZonaComun.buscarPorId(idZonaComun);

        if (zona == null) {
            throw new IllegalArgumentException("La zona comun indicada no existe");
        }

        return zona;
    }

    //Valida los datos de la incidencia
    private void validarDatos(Incidencia incidencia) throws SQLException {

        if (incidencia == null) {
            throw new IllegalArgumentException("La incidencia no puede ser nula");
        }

        if (incidencia.getIdIncidencias() <= 0) {
            throw new IllegalArgumentException("El id de la incidencia debe ser valido");
        }

        //Comprueba el usuario  que registra la incidencia
        obtenerUsuarioActivo(incidencia.getIdUsuario());

        //Valida el estudiante si fue proporcionado
        if (incidencia.getIdEstudiante() != null) {
            obtenerEstudiante(incidencia.getIdEstudiante());
        }

        // Debe existir al menos una ubicacion relacionada.
        if (incidencia.getIdHabitacion() == null && incidencia.getIdZonaComun() == null) {

            throw new IllegalArgumentException("La incidencia debe estar relacionada con " + "una habitacion o una zona comun");
        }

        //Valida la habitacion si fue proporcionada
        if (incidencia.getIdHabitacion() != null) {
            obtenerHabitacion(incidencia.getIdHabitacion());
        }

        // Validar la zona comun si fue proporcionada.
        if (incidencia.getIdZonaComun() != null) {
            obtenerZonaComun(incidencia.getIdZonaComun());
        }

        // Validar el titulo.
        if (incidencia.getTitulo() == null || incidencia.getTitulo().trim().isEmpty()) {

            throw new IllegalArgumentException("El titulo de la incidencia es obligatorio");
        }

        if (incidencia.getTitulo().trim().length() > 10) {
            throw new IllegalArgumentException("El titulo no puede superar los 10 caracteres");
        }

        //Valida la descripcion
        if (incidencia.getIncidenciasDescription() == null || incidencia.getIncidenciasDescription().trim().isEmpty()) {

            throw new IllegalArgumentException("La descripcion de la incidencia es obligatoria");
        }

        //Validar el tipo
        if (incidencia.getTipoIncidencia() == null || incidencia.getTipoIncidencia().trim().isEmpty()) {

            throw new IllegalArgumentException("El tipo de incidencia es obligatorio");
        }

        //Valida el estado
        if (incidencia.getEstado() == null
                || incidencia.getEstado().trim().isEmpty()) {

            throw new IllegalArgumentException("El estado de la incidencia es obligatorio");
        }

        //Valida la fecha de registro
        if (incidencia.getFechaRegistro() == null) {
            throw new IllegalArgumentException("La fecha de registro es obligatoria");
        }

        //Valida fecha_cierre NOT NULL
        if (incidencia.getFecha_cierre() == null) {
            throw new IllegalArgumentException("La fecha de cierre es obligatoria.");
        }

        //La fecha de cierre no puede ser anterior al registro
        if (incidencia.getFecha_cierre().before(incidencia.getFechaRegistro())) {

            throw new IllegalArgumentException("La fecha de cierre no puede ser anterior " + "a la fecha de registro");
        }

        //Ayuda a normalizar los textos
        incidencia.setTitulo(incidencia.getTitulo().trim());

        incidencia.setIncidenciasDescription(incidencia.getIncidenciasDescription().trim());

        incidencia.setTipoIncidencia(incidencia.getTipoIncidencia().trim());

        incidencia.setEstado(incidencia.getEstado().trim());
    }

    //Registra una incidencia nueva
    public boolean registrar(Incidencia incidencia) throws SQLException {

        validarDatos(incidencia);

        Incidencia existente = daoIncidencia.buscarPorId(incidencia.getIdIncidencias());

        if (existente != null) {
            throw new IllegalArgumentException("Ya existe una incidencia con ese id");
        }

        return daoIncidencia.registrar(incidencia);
    }

    //Modifica una incidencia existente
    public boolean modificar(Incidencia incidencia) throws SQLException {

        if (incidencia == null) {
            throw new IllegalArgumentException("La incidencia no puede ser nula");
        }

        if (incidencia.getIdIncidencias() <= 0) {
            throw new IllegalArgumentException("El ID de la incidencia debe ser valido");
        }

        Incidencia existente
                = daoIncidencia.buscarPorId(incidencia.getIdIncidencias());

        if (existente == null) {
            return false;
        }

        validarDatos(incidencia);

        return daoIncidencia.modificar(incidencia);
    }

    //Busca una incidencia por su id
    public Incidencia buscarPorId(int idIncidencias) throws SQLException {

        if (idIncidencias <= 0) {
            throw new IllegalArgumentException("El id de la incidencia debe ser valido");
        }

        return daoIncidencia.buscarPorId(idIncidencias);
    }

    //Listar todas las incidencias
    public List<Incidencia> listar() throws SQLException {

        return daoIncidencia.listar();
    }

    //Lista las incidencias de un usuario
    public List<Incidencia> listarPorUsuario(int idUsuario) throws SQLException {

        if (idUsuario <= 0 || daoUsuario.buscarPorId(idUsuario) == null) {

            throw new IllegalArgumentException("El usuario indicado no existe");
        }

        return daoIncidencia.listarPorUsuario(idUsuario);
    }

    //Lista las incidencias de un estudiante
    public List<Incidencia> listarPorEstudiante(int idEstudiante) throws SQLException {

        obtenerEstudiante(idEstudiante);

        return daoIncidencia.listarPorEstudiante(idEstudiante);
    }

    //Lista las incidencias de una habitacion
    public List<Incidencia> listarPorHabitacion(int idHabitacion) throws SQLException {

        obtenerHabitacion(idHabitacion);

        return daoIncidencia.listarPorHabitacion(idHabitacion);
    }

    //Lista las incidencias de una zona comun
    public List<Incidencia> listarPorZonaComun(int idZonaComun) throws SQLException {

        obtenerZonaComun(idZonaComun);

        return daoIncidencia.listarPorZonaComun(idZonaComun);
    }
}

//Termine con todo ya