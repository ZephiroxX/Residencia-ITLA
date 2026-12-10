package persistencia;

import Dao.DAOTelefonoUsuario;
import Logica.TelefonoUsuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOTelefonoUsuarioImpl implements DAOTelefonoUsuario {

    //Metodo para registrar un telefono
    @Override
    public int registrar(TelefonoUsuario telefono) throws SQLException {
        String sql = "INSERT INTO dbo.telefono_usuario "
                + "(idUsuario, numero, tipoTelefono, esPrincipal) "
                + "VALUES (?, ?, ?, ?)";
                
        //Perite obtener la conexion y el id dado por sql
        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, telefono.getIdUsuario());
            ps.setString(2, telefono.getNumero());
            ps.setString(3, telefono.getTipoTelefono());
            ps.setString(4, telefono.getEsPrincipal());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {

                    int idGenerado = rs.getInt(1);

                    telefono.setIdTelefonoUsuario(idGenerado);

                    return idGenerado;
                }
            }

            throw new SQLException("No se pudo obtener el id del telefono registrado");
        }
    }

    @Override
    public boolean modificar(TelefonoUsuario telefono) throws SQLException {

        String sql = "UPDATE dbo.telefono_usuario SET "
                + "idUsuario = ?, "
                + "numero = ?, "
                + "tipoTelefono = ?, "
                + "esPrincipal = ? "
                + "WHERE idTelefonoUsuario = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, telefono.getIdUsuario());
            ps.setString(2, telefono.getNumero());
            ps.setString(3, telefono.getTipoTelefono());
            ps.setString(4, telefono.getEsPrincipal());
            ps.setInt(5, telefono.getIdTelefonoUsuario());

            return ps.executeUpdate() > 0;
        }
    }

    //Metodo para eliminar un telefono mediante su id
    @Override
    public boolean eliminar(int idTelefonoUsuario) throws SQLException {

        String sql = "DELETE FROM dbo.telefono_usuario "
                + "WHERE idTelefonoUsuario = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idTelefonoUsuario);

            return ps.executeUpdate() > 0;
        }
    }

    //Metodo para buscar un telefono por su Iid
    @Override
    public TelefonoUsuario buscarPorId(int idTelefonoUsuario) throws SQLException {

        String sql = "SELECT idTelefonoUsuario, numero, tipoTelefono, "
                + "esPrincipal, idUsuario "
                + "FROM dbo.telefono_usuario "
                + "WHERE idTelefonoUsuario = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idTelefonoUsuario);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new TelefonoUsuario(
                            rs.getInt("idTelefonoUsuario"),
                            rs.getString("numero"),
                            rs.getString("tipoTelefono"),
                            rs.getString("esPrincipal"),
                            rs.getInt("idUsuario")
                    );
                }
            }
        }

        return null;
    }

    //Metodo para buscar un telefono por su numero
    @Override
    public TelefonoUsuario buscarPorNumero(String numero) throws SQLException {

        String sql = "SELECT idTelefonoUsuario, numero, tipoTelefono, "
                + "esPrincipal, idUsuario "
                + "FROM dbo.telefono_usuario "
                + "WHERE numero = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numero);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new TelefonoUsuario(
                            rs.getInt("idTelefonoUsuario"),
                            rs.getString("numero"),
                            rs.getString("tipoTelefono"),
                            rs.getString("esPrincipal"),
                            rs.getInt("idUsuario")
                    );
                }
            }
        }

        return null;
    }

    //Metodo para listar los telefonos de un usuario
    @Override
    public List<TelefonoUsuario> listarPorUsuario(int idUsuario) throws SQLException {

        List<TelefonoUsuario> telefonos = new ArrayList<>();

        String sql = "SELECT idTelefonoUsuario, numero, tipoTelefono, "
                + "esPrincipal, idUsuario "
                + "FROM dbo.telefono_usuario "
                + "WHERE idUsuario = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    TelefonoUsuario telefono = new TelefonoUsuario(
                            rs.getInt("idTelefonoUsuario"),
                            rs.getString("numero"),
                            rs.getString("tipoTelefono"),
                            rs.getString("esPrincipal"),
                            rs.getInt("idUsuario")
                    );

                    telefonos.add(telefono);
                }
            }
        }

        return telefonos;

    }

}
