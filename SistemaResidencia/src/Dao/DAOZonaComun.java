package Dao;

import Logica.ZonaComun;
import java.sql.SQLException;
import java.util.List;

public interface DAOZonaComun {

    //Registra una zona nueva
    int registrar(ZonaComun zona) throws SQLException;

    //Modifica los datos de una zona
    boolean modificar(ZonaComun zona) throws SQLException;

    //Desactivar una zona
    boolean desactivar(int idZonaComun) throws SQLException;

    //Reactivar una zona
    boolean activar(int idZonaComun) throws SQLException;

    //Buscar una zona por su id
    ZonaComun buscarPorId(int idZonaComun) throws SQLException;

    //Listar todas las zonas
    List<ZonaComun> listar() throws SQLException;

    //Listar las zonas pertenecientes a un módulo
    List<ZonaComun> listarPorModulo(int idModulo) throws SQLException;

}
