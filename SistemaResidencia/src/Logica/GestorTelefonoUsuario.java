package Logica;

import Dao.DAOTelefonoUsuario;
import java.sql.SQLException;
import java.util.List;

public class GestorTelefonoUsuario {

//Dependencia de la interfaz DAOTelefonoUsuario
    private final DAOTelefonoUsuario daoTelefonoUsuario;

    //Constructor que recibe el DAO mediante inyeccion de dependencia
    public GestorTelefonoUsuario(DAOTelefonoUsuario daoTelefonoUsuario) {

        if (daoTelefonoUsuario == null) {
            throw new IllegalArgumentException("El DAO de telefono no puede ser nulo");
        }

        this.daoTelefonoUsuario = daoTelefonoUsuario;
    }

    //Valida los datos generales de un telefono.
    private void validarDatosTelefono(TelefonoUsuario telefono) {

        if (telefono == null) {
            throw new IllegalArgumentException("El telefono no puede ser nulo");
        }

        if (telefono.getIdUsuario() <= 0) {
            throw new IllegalArgumentException("El id del usuario no es valido");
        }

        if (telefono.getNumero() == null
                || telefono.getNumero().trim().isEmpty()) {

            throw new IllegalArgumentException("El numero telefonico es obligatorio");
        }

        if (telefono.getTipoTelefono() == null
                || telefono.getTipoTelefono().trim().isEmpty()) {

            throw new IllegalArgumentException("El tipo de telefono es obligatorio");
        }

        if (telefono.getEsPrincipal() == null
                || (!telefono.getEsPrincipal().trim().equalsIgnoreCase("Si")
                && !telefono.getEsPrincipal().trim().equalsIgnoreCase("No"))) {

            throw new IllegalArgumentException("Debe indicar Si o No para el telefono principal.");
        }
    }

    //Registra un telefono nuevo
    public int registrar(TelefonoUsuario telefono) throws SQLException {

        validarDatosTelefono(telefono);

        telefono.setNumero(telefono.getNumero().trim());
        telefono.setTipoTelefono(telefono.getTipoTelefono().trim());

        if (telefono.getEsPrincipal().trim().equalsIgnoreCase("Si")) {
            telefono.setEsPrincipal("Si");
        } else {
            telefono.setEsPrincipal("No");
        }

        return daoTelefonoUsuario.registrar(telefono);
    }

    // Modifica los datos de un telefono existente
    public boolean modificar(TelefonoUsuario telefono) throws SQLException {

        validarDatosTelefono(telefono);

        if (telefono.getIdTelefonoUsuario() <= 0) {
            throw new IllegalArgumentException("El id del telefono no es valido.");
        }

        telefono.setNumero(telefono.getNumero().trim());
        telefono.setTipoTelefono(telefono.getTipoTelefono().trim());

        if (telefono.getEsPrincipal().trim().equalsIgnoreCase("Si")) {
            telefono.setEsPrincipal("Si");
        } else {
            telefono.setEsPrincipal("No");
        }

        return daoTelefonoUsuario.modificar(telefono);
    }

    //Elimina un telefono mediante su identificador
    public boolean eliminar(int idTelefonoUsuario) throws SQLException {

        if (idTelefonoUsuario <= 0) {
            throw new IllegalArgumentException("El id del telefono no es valido");
        }

        return daoTelefonoUsuario.eliminar(idTelefonoUsuario);
    }

    //Busca un telefono por su identificador
    public TelefonoUsuario buscarPorId(int idTelefonoUsuario) throws SQLException {

        if (idTelefonoUsuario <= 0) {
            throw new IllegalArgumentException("El id del telefono no es valido");
        }

        return daoTelefonoUsuario.buscarPorId(idTelefonoUsuario);
    }

    //Obtiene todos los telefonos relacionados con un usuario
    //Busca un telefono mediante su numero
    public TelefonoUsuario buscarPorNumero(String numero) throws SQLException {

        if (numero == null || numero.trim().isEmpty()) {
            throw new IllegalArgumentException("El numero telefonico es obligatorio");
        }

        return daoTelefonoUsuario.buscarPorNumero(numero.trim());
    }

    public List<TelefonoUsuario> listarPorUsuario(int idUsuario) throws SQLException {

        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El id del usuario no es valido");
        }

        return daoTelefonoUsuario.listarPorUsuario(idUsuario);
    }
}
