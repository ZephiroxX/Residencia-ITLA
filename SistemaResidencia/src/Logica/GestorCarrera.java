package Logica;

import Dao.DAOCarrera;
import java.sql.SQLException;
import java.util.List;

public class GestorCarrera {

    // Dependencia de la interfaz DAOCarrera.
    private final DAOCarrera daoCarrera;

    //Constructor que recibe el DAO mediante inyeccion de dependencia
    public GestorCarrera(DAOCarrera daoCarrera) {

        if (daoCarrera == null) {
            throw new IllegalArgumentException("El DAO de carrera no puede ser nulo");
        }

        this.daoCarrera = daoCarrera;
    }

    //Valida los datos generales de una carrera
    private void validarDatosCarrera(Carrera carrera) {

        if (carrera == null) {
            throw new IllegalArgumentException("La carrera no puede ser nula");
        }

        if (carrera.getIdCarrera() <= 0) {
            throw new IllegalArgumentException("El id de la carrera no es valido.");
        }

        if (carrera.getNombreCarrera() == null
                || carrera.getNombreCarrera().trim().isEmpty()) {

            throw new IllegalArgumentException("El nombre de la carrera es obligatorio");
        }

        if (carrera.getNombreCarrera().trim().length() > 30) {
            throw new IllegalArgumentException("El nombre no puede superar los 30 caracteres");
        }
    }

    //Registra una carrera nueva
    public boolean registrar(Carrera carrera) throws SQLException {

        validarDatosCarrera(carrera);

        String nombre = carrera.getNombreCarrera().trim();

        if (daoCarrera.buscarPorId(carrera.getIdCarrera()) != null) {
            throw new IllegalArgumentException("El id de la carrera ya existe");
        }

        if (daoCarrera.buscarPorNombre(nombre) != null) {
            throw new IllegalArgumentException("Ya existe una carrera con ese nombre");
        }

        carrera.setNombreCarrera(nombre);

        return daoCarrera.registrar(carrera);
    }

    //Modifica una carrera existente
    public boolean modificar(Carrera carrera) throws SQLException {

        validarDatosCarrera(carrera);

        Carrera existente = daoCarrera.buscarPorId(carrera.getIdCarrera());

        if (existente == null) {
            return false;
        }

        String nombre = carrera.getNombreCarrera().trim();

        Carrera carreraConNombre = daoCarrera.buscarPorNombre(nombre);

        if (carreraConNombre != null
                && carreraConNombre.getIdCarrera() != carrera.getIdCarrera()) {

            throw new IllegalArgumentException("Ese nombre ya pertenece a otra carrera");
        }

        carrera.setNombreCarrera(nombre);

        return daoCarrera.modificar(carrera);
    }

    //Elimina una carrera mediante su id
    public boolean eliminar(int idCarrera) throws SQLException {

        if (idCarrera <= 0) {
            throw new IllegalArgumentException("El id de la carrera no es valido");
        }

        return daoCarrera.eliminar(idCarrera);
    }

    //Busca una carrera mediante su id
    public Carrera buscarPorId(int idCarrera) throws SQLException {

        if (idCarrera <= 0) {
            throw new IllegalArgumentException("El id de la carrera no es valido");
        }

        return daoCarrera.buscarPorId(idCarrera);
    }

    //Busca una carrera mediante su nombre
    public Carrera buscarPorNombre(String nombreCarrera) throws SQLException {

        if (nombreCarrera == null || nombreCarrera.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la carrera es obligatorio.");
        }

        return daoCarrera.buscarPorNombre(nombreCarrera.trim());
    }

    //Obtiene todas las carreras registradas
    public List<Carrera> listar() throws SQLException {

        return daoCarrera.listar();
    }
}
