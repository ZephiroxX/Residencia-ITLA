package Dao;

import Logica.Usuario;
import java.sql.SQLException;
import java.util.List;

public interface DAOUsuario {

    //Registra a un usuario y devuelve su id generado
    public int registrar(Usuario u) throws SQLException;

    //Modifica los datos del usuario
    boolean modificar(Usuario u) throws SQLException;


    //Metodos que remplazan a eliminar para que no haiga problemas en las relaciones..
    boolean activar(int idUsuario) throws SQLException; //Activa el uso de un usuario

    boolean desactivar(int idUsuario) throws SQLException; //Desaciva el uso de un usuario.

    // Buscar un usuario por su identificador.
    Usuario buscarPorId(int idUsuario) throws SQLException;

    //Recuperar todos los usuarios
    public List<Usuario> listar() throws SQLException;

    //Busca un usuario por su correo. A diferencia de buscarPorId, este metodo
    //si carga el hash de la contrasena (se necesita para iniciar sesion).
    Usuario buscarPorCorreo(String correo) throws SQLException;

    //Actualiza  unicamente el hash de la contrasena
    boolean actualizaContrasenaHash(int idUsuario, String nuevoHash) throws SQLException;

}
