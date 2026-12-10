package Dao;

import Logica.Estudiante;
import java.sql.SQLException;
import java.util.List;

public interface DAOEstudiante {

    boolean registrar(Estudiante estudiante) throws SQLException;

    boolean modificar(Estudiante estudiante) throws SQLException;

    boolean desactivar(int idEstudiante) throws SQLException;

    boolean activar(int idEstudiante) throws SQLException;

    Estudiante buscarPorId(int idEstudiante) throws SQLException;

    Estudiante buscarPorCedula(String cedula) throws SQLException;

    //Enlista por estudiantes.
    List<Estudiante> listar() throws SQLException;

    //Enlista por carrera
    List<Estudiante> listarPorCarrera(int idCarrera) throws SQLException;

}
