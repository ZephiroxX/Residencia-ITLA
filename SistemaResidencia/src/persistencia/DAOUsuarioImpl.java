package persistencia;

import Dao.DAOUsuario;
import Logica.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DAOUsuarioImpl implements DAOUsuario {

    @Override
    public int registrar(Usuario u) throws SQLException {

        // Consulta SQl Server para insertar un usuario.
        String sql = "INSERT INTO dbo.usuario "
                + "(nombre, apellido, correo, contrasenaHash, idRol) "
                + "VALUES (?, ?, ?, ?, ?)";

        // Con esto se obtiene la conexion y prepara la consulta.
        try (
                Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            // Asigna valores a los parametros SQL.
            ps.setString(1, u.getNombres());
            ps.setString(2, u.getApellidos());
            ps.setString(3, u.getCorreo());
            ps.setString(4, u.getContrasenaHash());
            ps.setInt(5, u.getIdRol());

            // Ejecuta el INSERT
            int filas = ps.executeUpdate();

            if (filas != 1) {
                throw new SQLException("No se pudo registrar el usuario");
            }

            // Recuperar el ID generado por SQL Server.
            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {

                    int idGenerado = rs.getInt(1);

                    // Actualiza el ID dentro del objeto
                    u.setIdUsuario(idGenerado);

                    return idGenerado;
                }
            }

            throw new SQLException(
                    "No se pudo recuperar el ID generado."
            );
        }
    }

    @Override
    public boolean modificar(Usuario u) throws SQLException {

        String sql = "UPDATE dbo.usuario SET " + "nombre = ?," + "apellido = ?," + "correo = ?," + "idRol = ? " + "WHERE idUsuario = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            // Asigna los nuevos valores
            ps.setString(1, u.getNombres());
            ps.setString(2, u.getApellidos());
            ps.setString(3, u.getCorreo());
            ps.setInt(4, u.getIdRol());

            // Identificar al usuario  al que vamos a modificar
            ps.setInt(5, u.getIdUsuario());

            // Ejecuta la modificacion
            int filas = ps.executeUpdate();

            return filas > 0;
        }

    }

    //Funciona igualmente que eliminar, solo que este se usa para activar al usuario
    @Override
    public boolean activar(int idUsuario) throws SQLException {
        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El id del usuario debe ser valido");
        }

        String sql = "UPDATE dbo.usuario SET activo = 1 WHERE idUsuario = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean desactivar(int idUsuario) throws SQLException {

        //Esto verifica que el idetificador recibido sea valido.
        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El id del usuario debe ser valido");
        }

        String sql = "UPDATE dbo.usuario SET activo = 0 WHERE idUsuario = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            //Ejecuta la consulta y devuelve true cuando se encuentra un registro que fue afectado. 
            //Si no encuentra el  id, devuelve  un false
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Usuario buscarPorId(int idUsuario) throws SQLException {
        String sql = "SELECT idUsuario, nombre, apellido, correo, idRol, activo "
                + "FROM dbo.usuario "
                + "WHERE idUsuario = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Usuario usuario = new Usuario(
                            rs.getInt("idUsuario"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("correo"),
                            rs.getInt("idRol")
                    );

                    usuario.setActivo(rs.getBoolean("activo"));

                    return usuario;
                }
            }
        }

        return null;
    }

    //
    @Override
    public List<Usuario> listar() throws SQLException {

        List<Usuario> usuarios = new ArrayList<>();

        String sql = "SELECT idUsuario, nombre, apellido, correo, idRol, activo "
                + "FROM dbo.usuario";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Usuario usuario = new Usuario(
                        rs.getInt("idUsuario"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("correo"),
                        rs.getInt("idRol")
                );

                usuario.setActivo(rs.getBoolean("activo"));

                usuarios.add(usuario);
            }
        }

        return usuarios;

    }

    //Busca un usuario por correo e incluye su hash y estado (para el login)
    @Override
    public Usuario buscarPorCorreo(String correo) throws SQLException {

        String sql = "SELECT idUsuario, nombre, apellido, correo, "
                + "contrasenaHash, idRol, activo "
                + "FROM dbo.usuario "
                + "WHERE correo = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, correo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Usuario usuario = new Usuario(
                            rs.getInt("idUsuario"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("correo"),
                            rs.getInt("idRol")
                    );

                    usuario.setContrasenaHash(rs.getString("contrasenaHash"));
                    usuario.setActivo(rs.getBoolean("activo"));

                    return usuario;
                }
            }
        }

        return null;
    }

    @Override
    public boolean actualizaContrasenaHash(int idUsuario, String nuevoHash) throws SQLException {
        //Se utiliza el id para determinar a que  usuario le pertecene la contrasena
        if (idUsuario <= 0) {
            throw new IllegalArgumentException(
                    "El id del usuario no es valido."
            );
        }
        //Verifica si el el nuevo hash esta introducido
        if (nuevoHash == null || nuevoHash.isBlank()) {
            throw new IllegalArgumentException(
                    "El nuevo hash es obligatorio"
            );
        }
        String sql = "UPDATE dbo.usuario "
                + "SET contrasenaHash = ? "
                + "WHERE idUsuario = ?";

        try (
                Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoHash);
            ps.setInt(2, idUsuario);

            return ps.executeUpdate() > 0;
        }

    }



}
