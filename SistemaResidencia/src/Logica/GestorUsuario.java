package Logica;

import Dao.DAOUsuario;
import java.sql.SQLException;
import java.util.List;

public class GestorUsuario {

    //Dependencia de la interfaz DAOUsuario
    private final DAOUsuario daoUsuario;

    //Constructor que recibe el DAO mediante inyeccion de dependencia
    public GestorUsuario(DAOUsuario daoUsuario) {

        if (daoUsuario == null) {
            throw new IllegalArgumentException("El DAO de usuario no puede ser nulo");
        }

        this.daoUsuario = daoUsuario;
    }

    // Valida los datos generales de un usuario.
    private void validarDatosUsuario(Usuario usuario) {

        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser nulo");
        }

        if (usuario.getNombres() == null
                || usuario.getNombres().trim().isEmpty()) {

            throw new IllegalArgumentException("Los nombres son obligatorios.");
        }

        if (usuario.getApellidos() == null
                || usuario.getApellidos().trim().isEmpty()) {

            throw new IllegalArgumentException("Los apellidos son obligatorios");
        }

        if (usuario.getCorreo() == null
                || usuario.getCorreo().trim().isEmpty()) {

            throw new IllegalArgumentException("El correo es obligatorio");
        }

        if (usuario.getIdRol() <= 0) {
            throw new IllegalArgumentException("Debe seleccionar un rol valido");
        }
    }

    //Registra un usuario nuevo
    public int registrar(Usuario usuario) throws SQLException {

        validarDatosUsuario(usuario);

        if (usuario.getContrasenaHash() == null
                || usuario.getContrasenaHash().trim().isEmpty()) {

            throw new IllegalArgumentException("El hash de la contrasena es obligatorio.");
        }

        return daoUsuario.registrar(usuario);
    }

    //Modifica los datos de un usuario existente
    public boolean modificar(Usuario usuario) throws SQLException {

        validarDatosUsuario(usuario);

        if (usuario.getIdUsuario() <= 0) {
            throw new IllegalArgumentException("El id del usuario no es valido");
        }

        return daoUsuario.modificar(usuario);
    }

    //Desactiva un usuario
    public boolean desactivar(int idUsuario) throws SQLException {

        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El id del usuario no es valido");
        }

        return daoUsuario.desactivar(idUsuario);
    }

    //Activa nuevamente un usuario
    public boolean activar(int idUsuario) throws SQLException {

        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El id del usuario no es valido.");
        }

        return daoUsuario.activar(idUsuario);
    }

    //Busca un usuario mediante su identificador
    public Usuario buscarPorId(int idUsuario) throws SQLException {

        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El ID del usuario no es valido.");
        }

        return daoUsuario.buscarPorId(idUsuario);
    }

    //Busca un usuario mediante su correo (incluye el hash para validar el login)
    public Usuario buscarPorCorreo(String correo) throws SQLException {

        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }

        return daoUsuario.buscarPorCorreo(correo.trim());
    }

    //Obtiene todos los usuarios registrados
    public List<Usuario> listar() throws SQLException {

        return daoUsuario.listar();
    }

    //Actualiza el hash de la contrasena de un usuario
    public boolean actualizaContrasenaHash(int idUsuario,
            String nuevoHash) throws SQLException {

        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El ID del usuario no es valido.");
        }

        if (nuevoHash == null || nuevoHash.trim().isEmpty()) {
            throw new IllegalArgumentException("El nuevo hash es obligatorio.");
        }

        return daoUsuario.actualizaContrasenaHash(idUsuario, nuevoHash);
    }

    
}
