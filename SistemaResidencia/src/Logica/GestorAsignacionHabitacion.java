package Logica;

import Dao.DAOAsignacionHabitacion;
import Dao.DAOEstudiante;
import Dao.DAOHabitacion;
import Dao.DAOModulo;
import java.sql.SQLException;
import java.util.List;

public class GestorAsignacionHabitacion {

    private DAOAsignacionHabitacion daoAsignacion;
    private DAOEstudiante daoEstudiante;
    private DAOHabitacion daoHabitacion;
    private DAOModulo daoModulo;

    public GestorAsignacionHabitacion(
            DAOAsignacionHabitacion daoAsignacion,
            DAOEstudiante daoEstudiante,
            DAOHabitacion daoHabitacion,
            DAOModulo daoModulo) {

        this.daoAsignacion = daoAsignacion;
        this.daoEstudiante = daoEstudiante;
        this.daoHabitacion = daoHabitacion;
        this.daoModulo = daoModulo;
    }

    //Obtiene un estudiante y comprueba que exista
    private Estudiante obtenerEstudiante(int idEstudiante)
            throws SQLException {

        if (idEstudiante <= 0) {
            throw new IllegalArgumentException(
                    "El id del estudiante debe ser valido");
        }

        Estudiante estudiante
                = daoEstudiante.buscarPorId(idEstudiante);

        if (estudiante == null) {
            throw new IllegalArgumentException(
                    "El estudiante indicado no existe");
        }

        if (!estudiante.isActivo()) {
            throw new IllegalArgumentException(
                    "No se puede asignar una habitacion a un estudiante inactivo");
        }

        return estudiante;
    }

    //Obtener un modulo y comprobar que exista
    private Modulo obtenerModulo(int idModulo)
            throws SQLException {

        if (idModulo <= 0) {
            throw new IllegalArgumentException(
                    "El id del modulo debe ser valido");
        }

        Modulo modulo = daoModulo.buscarPorId(idModulo);

        if (modulo == null) {
            throw new IllegalArgumentException(
                    "El modulo indicado no existe");
        }

        if (!modulo.isActivo()) {
            throw new IllegalArgumentException(
                    "No se puede utilizar un modulo desactivado");
        }

        return modulo;
    }

    //Obtiene una habitacion y comprueba que exista
    private Habitacion obtenerHabitacion(int idHabitacion)
            throws SQLException {

        if (idHabitacion <= 0) {
            throw new IllegalArgumentException(
                    "El id de la habitacion debe ser valido");
        }

        Habitacion habitacion
                = daoHabitacion.buscarPorId(idHabitacion);

        if (habitacion == null) {
            throw new IllegalArgumentException(
                    "La habitacion indicada no existe");
        }

        if (!habitacion.isActivo()) {
            throw new IllegalArgumentException(
                    "No se puede utilizar una habitacion desactivada");
        }

        return habitacion;
    }

    //Valida las fechas de la asignacion
    private void validarFechas(AsignacionHabitacion asignacion) {

        if (asignacion.getFechaInicio() == null) {
            throw new IllegalArgumentException(
                    "La fecha de inicio es obligatoria");
        }

        if (asignacion.getFechaFindate() == null) {
            throw new IllegalArgumentException(
                    "La fecha de finalizacion es obligatoria");
        }

        if (asignacion.getFechaFindate().before(
                asignacion.getFechaInicio())) {

            throw new IllegalArgumentException(
                    "La fecha de finalizacion no puede ser anterior "
                    + "a la fecha de inicio");
        }
    }

    //Valida los datos de una asignacion
    private void validarDatosAsignacion(
            AsignacionHabitacion asignacion) throws SQLException {

        if (asignacion == null) {
            throw new IllegalArgumentException(
                    "La asignacion no puede ser nula");
        }

        if (asignacion.getEstadoAsignacion() == null
                || asignacion.getEstadoAsignacion().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "El estado de la asignacion es obligatorio");
        }

        obtenerEstudiante(asignacion.getIdEstudiante());

        obtenerModulo(asignacion.getIdModulo());

        Habitacion habitacion
                = obtenerHabitacion(asignacion.getIdHabitacion());

        if (habitacion.getIdModulo() != asignacion.getIdModulo()) {
            throw new IllegalArgumentException(
                    "La habitacion no pertenece al modulo indicado");
        }

        validarFechas(asignacion);

        asignacion.setEstadoAsignacion(
                asignacion.getEstadoAsignacion().trim());
    }

    //Registra una asignacion nueva
    public int registrar(AsignacionHabitacion asignacion)
            throws SQLException {

        validarDatosAsignacion(asignacion);

        return daoAsignacion.registrar(asignacion);
    }

    //Modifica una asignacion existente
    public boolean modificar(AsignacionHabitacion asignacion)
            throws SQLException {

        if (asignacion == null) {
            throw new IllegalArgumentException(
                    "La asignacion no puede ser nula");
        }

        if (asignacion.getIdAsignacionHabitacion() <= 0) {
            throw new IllegalArgumentException(
                    "El id de la asignacion debe ser valido");
        }

        AsignacionHabitacion existente
                = daoAsignacion.buscarPorId(
                        asignacion.getIdAsignacionHabitacion());

        if (existente == null) {
            return false;
        }

        validarDatosAsignacion(asignacion);

        return daoAsignacion.modificar(asignacion);
    }

    //Buscar una asignacion por su id
    public AsignacionHabitacion buscarPorId(
            int idAsignacionHabitacion) throws SQLException {

        if (idAsignacionHabitacion <= 0) {
            throw new IllegalArgumentException(
                    "El ID de la asignacion debe ser valido");
        }

        return daoAsignacion.buscarPorId(idAsignacionHabitacion);
    }

    //Listar todas las asignaciones
    public List<AsignacionHabitacion> listar()
            throws SQLException {

        return daoAsignacion.listar();
    }

    //Listar las asignaciones de un estudiante
    public List<AsignacionHabitacion> listarPorEstudiante(
            int idEstudiante) throws SQLException {

        if (idEstudiante <= 0
                || daoEstudiante.buscarPorId(idEstudiante) == null) {

            throw new IllegalArgumentException(
                    "El estudiante indicado no existe");
        }

        return daoAsignacion.listarPorEstudiante(idEstudiante);
    }

    //Listar las asignaciones de una habitacion
    public List<AsignacionHabitacion> listarPorHabitacion(
            int idHabitacion) throws SQLException {

        if (idHabitacion <= 0
                || daoHabitacion.buscarPorId(idHabitacion) == null) {

            throw new IllegalArgumentException(
                    "La habitacion indicada no existe");
        }

        return daoAsignacion.listarPorHabitacion(idHabitacion);
    }

    //Listar las asignaciones de un modulo
    public List<AsignacionHabitacion> listarPorModulo(
            int idModulo) throws SQLException {

        if (idModulo <= 0
                || daoModulo.buscarPorId(idModulo) == null) {

            throw new IllegalArgumentException(
                    "El modulo indicado no existe");
        }

        return daoAsignacion.listarPorModulo(idModulo);
    }

}
