package Dao;

import Logica.AsignacionHabitacion;
import java.sql.SQLException;
import java.util.List;

public interface DAOAsignacionHabitacion {

    //Registrar una asignacion nueva
    int registrar(AsignacionHabitacion asignacion) throws SQLException;

    //Modificar los datos de una asignacion
    boolean modificar(AsignacionHabitacion asignacion) throws SQLException;

    //Buscar una asignacion por su id
    AsignacionHabitacion buscarPorId(int idAsignacionHabitacion) throws SQLException;

    //Listar todas las asignaciones
    List<AsignacionHabitacion> listar() throws SQLException;

    //Listar las asignaciones de un estudiante
    List<AsignacionHabitacion> listarPorEstudiante(int idEstudiante) throws SQLException;

    //Listar las asignaciones de una habitacion
    List<AsignacionHabitacion> listarPorHabitacion(int idHabitacion) throws SQLException;

    //Listar las asignaciones de un modulo
    List<AsignacionHabitacion> listarPorModulo(int idModulo) throws SQLException;
}
