package Logica;

import Dao.DAOEstudiante;
import Dao.DAOTelefonoEstudiante;
import java.sql.SQLException;
import java.util.List;

public class GestorTelefonoEstudiante {

    //Dependencias de las interfaces DAO
    private final DAOTelefonoEstudiante daoTelefonoEstudiante;
    private final DAOEstudiante daoEstudiante;

    //Constructor que recibe los DAO mediante inyeccion de dependencia
    public GestorTelefonoEstudiante(
            DAOTelefonoEstudiante daoTelefonoEstudiante,
            DAOEstudiante daoEstudiante) {

        if (daoTelefonoEstudiante == null || daoEstudiante == null) {
            throw new IllegalArgumentException("Los DAO no pueden ser nulos.");
        }

        this.daoTelefonoEstudiante = daoTelefonoEstudiante;
        this.daoEstudiante = daoEstudiante;
    }

    //Valida los datos generales de un telefono
    private void validarDatosTelefono(TelefonoEstudiante telefono)
            throws SQLException {

        if (telefono == null) {
            throw new IllegalArgumentException("El telefono no puede ser nulo");
        }

        if (telefono.getIdTelefonoEstudiante() <= 0) {
            throw new IllegalArgumentException("El id del telefono no es valido");
        }

        if (telefono.getIdEstudiante() <= 0) {
            throw new IllegalArgumentException("El id del estudiante no es valido");
        }

        if (telefono.getNumero() == null
                || !telefono.getNumero().trim().matches("\\d{10}")) {

            throw new IllegalArgumentException(
                    "El numero debe contener exactamente 10 digitos"
            );
        }

        if (telefono.getTipoTelefono() == null
                || telefono.getTipoTelefono().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "El tipo de telefono es obligatorio"
            );
        }

        if (telefono.getEsPrincipal() == null
                || (!telefono.getEsPrincipal().trim().equalsIgnoreCase("Si")
                && !telefono.getEsPrincipal().trim().equalsIgnoreCase("No"))) {

            throw new IllegalArgumentException(
                    "Debe indicar Si o No para el telefono principal"
            );
        }

        //Comprueba que el estudiante propietario exista
        if (daoEstudiante.buscarPorId(telefono.getIdEstudiante()) == null) {
            throw new IllegalArgumentException(
                    "El estudiante al que pertenece el telefono no existe"
            );
        }
    }

    // Registra un telefono nuevo
    public boolean registrar(TelefonoEstudiante telefono) throws SQLException {

        validarDatosTelefono(telefono);

        //Comprueba que el id del telefono no este registrado
        if (daoTelefonoEstudiante.buscarPorId(
                telefono.getIdTelefonoEstudiante()) != null) {

            throw new IllegalArgumentException(
                    "El id del telefono ya existe."
            );
        }

        telefono.setNumero(telefono.getNumero().trim());
        telefono.setTipoTelefono(telefono.getTipoTelefono().trim());

        if (telefono.getEsPrincipal().trim().equalsIgnoreCase("Si")) {
            telefono.setEsPrincipal("Si");
        } else {
            telefono.setEsPrincipal("No");
        }

        return daoTelefonoEstudiante.registrar(telefono);
    }

    //Modifica los datos de un telefono existente
    public boolean modificar(TelefonoEstudiante telefono) throws SQLException {

        validarDatosTelefono(telefono);

        //Comprueba que el telefono exista
        if (daoTelefonoEstudiante.buscarPorId(
                telefono.getIdTelefonoEstudiante()) == null) {

            return false;
        }

        telefono.setNumero(telefono.getNumero().trim());
        telefono.setTipoTelefono(telefono.getTipoTelefono().trim());

        if (telefono.getEsPrincipal().trim().equalsIgnoreCase("Si")) {
            telefono.setEsPrincipal("Si");
        } else {
            telefono.setEsPrincipal("No");
        }

        return daoTelefonoEstudiante.modificar(telefono);
    }

    //Elimina un telefono mediante su identificador
    public boolean eliminar(int idTelefonoEstudiante) throws SQLException {

        if (idTelefonoEstudiante <= 0) {
            throw new IllegalArgumentException(
                    "El id del telefono no es valido"
            );
        }

        return daoTelefonoEstudiante.eliminar(idTelefonoEstudiante);
    }

    //Busca un telefono mediante su identificador
    public TelefonoEstudiante buscarPorId(int idTelefonoEstudiante)
            throws SQLException {

        if (idTelefonoEstudiante <= 0) {
            throw new IllegalArgumentException(
                    "El id del telefono no es valido"
            );
        }

        return daoTelefonoEstudiante.buscarPorId(idTelefonoEstudiante);
    }

    // Obtiene todos los telefonos relacionados con un estudiante
    public List<TelefonoEstudiante> listarPorEstudiante(int idEstudiante)
            throws SQLException {

        if (idEstudiante <= 0) {
            throw new IllegalArgumentException(
                    "El id del estudiante no es valido"
            );
        }

        if (daoEstudiante.buscarPorId(idEstudiante) == null) {
            throw new IllegalArgumentException(
                    "El estudiante no existe"
            );
        }

        return daoTelefonoEstudiante.listarPorEstudiante(idEstudiante);
    }
}
