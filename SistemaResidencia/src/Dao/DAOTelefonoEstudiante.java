package Dao;

import Logica.TelefonoEstudiante;
import java.sql.SQLException;
import java.util.List;

public interface DAOTelefonoEstudiante {

    boolean registrar(TelefonoEstudiante telefono) throws SQLException;

    boolean modificar(TelefonoEstudiante telefono) throws SQLException;

    boolean eliminar(int idTelefonoEstudiante) throws SQLException;

    TelefonoEstudiante buscarPorId(int idTelefonoEstudiante) throws SQLException;

    List<TelefonoEstudiante> listarPorEstudiante(int idEstudiante) throws SQLException;

}
