package Dao;

import Logica.Modulo;
import java.sql.SQLException;
import java.util.List;

public interface DAOModulo {

    int registrar(Modulo modulo) throws SQLException;

    boolean modificar(Modulo modulo) throws SQLException;

    boolean desactivar(int idModulo) throws SQLException;

    boolean activar(int idModulo) throws SQLException;

    Modulo buscarPorId(int idModulo) throws SQLException;

    List<Modulo> listar() throws SQLException;
    
}
