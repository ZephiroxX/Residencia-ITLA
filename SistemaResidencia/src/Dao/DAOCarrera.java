package Dao;

import Logica.Carrera;
import java.sql.SQLException;
import java.util.List;

public interface DAOCarrera {

    boolean registrar(Carrera carrera) throws SQLException;

    boolean modificar(Carrera carrera) throws SQLException;

    boolean eliminar(int idCarrera) throws SQLException;

    //Busca por el identificador
    Carrera buscarPorId(int idCarrera) throws SQLException;

    //Busca por el nombre
    Carrera buscarPorNombre(String nombreCarrera) throws SQLException;

    List<Carrera> listar() throws SQLException;

}
