package Dao;

import Logica.Rol;
import java.sql.SQLException;
import java.util.List;

public interface DAORol {

    //Nota: Estos metodos no editan nada porque los roles vienen precargados de la base de datos.
    //Recupera todos los roles
    List<Rol> listar() throws SQLException;

    //Busca un rol mediante su id
    Rol buscarPorId(int idRol) throws SQLException;

    // Busca un rol mediante su nombre.
    Rol buscarPorNombre(String nombre) throws SQLException;

}
