package Logica;

import Dao.DAORol;
import java.sql.SQLException;
import java.util.List;

public class GestorRol {
    
    //Depende directamente de DAO sin necesidad de saber los detalles de las consultas
    private final DAORol daoRol;

    //Constructor que recibe el DAO -- injeccion de dependencia
    public GestorRol(DAORol daoRol) {

        if (daoRol == null) {
            throw new IllegalArgumentException("El DAO de rol no puede ser nulo");
        }

        this.daoRol = daoRol;
    }

    //Obtiene todos los roles disponibles
    public List<Rol> listar() throws SQLException {

        return daoRol.listar();
    }

    //Busca un rol mediante su identificador
    public Rol buscarPorId(int idRol) throws SQLException {

        if (idRol <= 0) {
            throw new IllegalArgumentException("El id del rol debe ser valido.");
        }

        return daoRol.buscarPorId(idRol);
    }

    //Busca un rol mediante su nombre
    public Rol buscarPorNombre(String nombre) throws SQLException {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del rol es obligatorio");
        }

        return daoRol.buscarPorNombre(nombre.trim());
    }

}
