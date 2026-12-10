package Logica;

import Dao.DAOModulo;
import java.sql.SQLException;
import java.util.List;

public class GestorModulo {

    //Dependencia de la interfaz DAOModulo
    private final DAOModulo daoModulo;

    //Constructor que recibe el DAO mediante inyeccion de dependencia
    public GestorModulo(DAOModulo daoModulo) {

        if (daoModulo == null) {
            throw new IllegalArgumentException("El DAO de modulo no puede ser nulo");
        }

        this.daoModulo = daoModulo;
    }

    //Valida y normaliza el genero permitido
    private String validarGeneroPermitido(String genero) {

        if (genero == null || genero.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El genero permitido es obligatorio"
            );
        }

        if (genero.trim().equalsIgnoreCase("Masculino")) {
            return "Masculino";
        }

        if (genero.trim().equalsIgnoreCase("Femenino")) {
            return "Femenino";
        }

        if (genero.trim().equalsIgnoreCase("Mixto")) {
            return "Mixto";
        }

        throw new IllegalArgumentException(
                "El genero debe ser Masculino, Femenino o Mixto."
        );
    }

    //Valida los datos generales de un modulo
    private void validarDatosModulo(Modulo modulo) {

        if (modulo == null) {
            throw new IllegalArgumentException("El modulo no puede ser nulo");
        }

        if (modulo.getCantidadPisos() <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de pisos debe ser mayor que cero"
            );
        }

        modulo.setGeneroPermitido(
                validarGeneroPermitido(modulo.getGeneroPermitido())
        );
    }

    //Registra un modulo nuevo
    public int registrar(Modulo modulo) throws SQLException {

        validarDatosModulo(modulo);

        return daoModulo.registrar(modulo);
    }

    //Modifica los datos de un modulo existente
    public boolean modificar(Modulo modulo) throws SQLException {

        validarDatosModulo(modulo);

        if (modulo.getIdModulo() <= 0) {
            throw new IllegalArgumentException(
                    "El id del modulo no es valido"
            );
        }

        //Comprueba que el modulo exista
        Modulo existente = daoModulo.buscarPorId(modulo.getIdModulo());

        if (existente == null) {
            return false;
        }

        return daoModulo.modificar(modulo);
    }

    //Desactiva un modulo
    public boolean desactivar(int idModulo) throws SQLException {

        if (idModulo <= 0) {
            throw new IllegalArgumentException(
                    "El id del modulo no es valido"
            );
        }

        return daoModulo.desactivar(idModulo);
    }

    //Activa nuevamente un modulo
    public boolean activar(int idModulo) throws SQLException {

        if (idModulo <= 0) {
            throw new IllegalArgumentException(
                    "El id del modulo no es valido"
            );
        }

        return daoModulo.activar(idModulo);
    }

    //Busca un modulo mediante su id
    public Modulo buscarPorId(int idModulo) throws SQLException {

        if (idModulo <= 0) {
            throw new IllegalArgumentException(
                    "El id del modulo no es valido"
            );
        }

        return daoModulo.buscarPorId(idModulo);
    }

    //Obtiene todos los modulos registrados
    public List<Modulo> listar() throws SQLException {

        return daoModulo.listar();
    }
}
