package Dao;

import Logica.Habitacion;
import java.sql.SQLException;
import java.util.List;

public interface DAOHabitacion {

    //Registra una habitación nueva
    int registrar(Habitacion habitacion) throws SQLException;

    //Modifica los datos de una habitacion
    boolean modificar(Habitacion habitacion) throws SQLException;

    boolean desactivar(int idHabitacion) throws SQLException;

    boolean activar(int idHabitacion) throws SQLException;

    Habitacion buscarPorId(int idHabitacion) throws SQLException;

    //Busca mediante modulo, piso y letra
    Habitacion buscarPorUbicacion(int idModulo, int piso,
            String letraHabitacion) throws SQLException;

    List<Habitacion> listar() throws SQLException;

    List<Habitacion> listarPorModulo(int idModulo) throws SQLException;
}
