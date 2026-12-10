package Dao;

import Logica.Incidencia;
import java.sql.SQLException;
import java.util.List;

public interface DAOIncidencia {

    //Registrar una incidencia nueva
    boolean registrar(Incidencia incidencia) throws SQLException;

    //Modifica los datos de una incidencia
    boolean modificar(Incidencia incidencia) throws SQLException;

    // Buscar una incidencia por su id
    Incidencia buscarPorId(int idIncidencias) throws SQLException;

    //Lista todas las incidencias
    List<Incidencia> listar() throws SQLException;

    //Lista las incidencias registradas por un usuario
    List<Incidencia> listarPorUsuario(int idUsuario)
            throws SQLException;

    //Lista las incidencias relacionadas con un estudiante
    List<Incidencia> listarPorEstudiante(int idEstudiante)
            throws SQLException;

    //Listar las incidencias relacionadas con una habitacion
    List<Incidencia> listarPorHabitacion(int idHabitacion)
            throws SQLException;

    //Lista las incidencias relacionadas con una zona comun
    List<Incidencia> listarPorZonaComun(int idZonaComun)
            throws SQLException;
}
