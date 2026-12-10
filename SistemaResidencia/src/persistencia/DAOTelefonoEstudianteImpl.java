package persistencia;

import Dao.DAOTelefonoEstudiante;
import Logica.TelefonoEstudiante;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOTelefonoEstudianteImpl implements DAOTelefonoEstudiante {

    //Metodo para registrar un telefono de estudiante
    @Override
    public boolean registrar(TelefonoEstudiante telefono) throws SQLException {

        String sql = "INSERT INTO dbo.telefono_estudiante "
                + "(idTelefonoEstudiante, idEstudiante, numero, tipoTelefono, esPrincipal) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, telefono.getIdTelefonoEstudiante());
            ps.setInt(2, telefono.getIdEstudiante());
            ps.setString(3, telefono.getNumero());
            ps.setString(4, telefono.getTipoTelefono());
            ps.setString(5, telefono.getEsPrincipal());

            return ps.executeUpdate() > 0;
        }
    }

    //Metodo para modificar un telefono existente
    @Override
    public boolean modificar(TelefonoEstudiante telefono) throws SQLException {

        String sql = "UPDATE dbo.telefono_estudiante SET "
                + "idEstudiante = ?, "
                + "numero = ?, "
                + "tipoTelefono = ?, "
                + "esPrincipal = ? "
                + "WHERE idTelefonoEstudiante = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, telefono.getIdEstudiante());
            ps.setString(2, telefono.getNumero());
            ps.setString(3, telefono.getTipoTelefono());
            ps.setString(4, telefono.getEsPrincipal());
            ps.setInt(5, telefono.getIdTelefonoEstudiante());

            return ps.executeUpdate() > 0;
        }
    }

    //Metodo para eliminar un telefono mediante su id
    @Override
    public boolean eliminar(int idTelefonoEstudiante) throws SQLException {

        String sql = "DELETE FROM dbo.telefono_estudiante "
                + "WHERE idTelefonoEstudiante = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idTelefonoEstudiante);

            return ps.executeUpdate() > 0;
        }
    }

    //Metodo para buscar un telefono mediante su id
    @Override
    public TelefonoEstudiante buscarPorId(int idTelefonoEstudiante) throws SQLException {

        String sql = "SELECT idTelefonoEstudiante, idEstudiante, numero, "
                + "tipoTelefono, esPrincipal "
                + "FROM dbo.telefono_estudiante "
                + "WHERE idTelefonoEstudiante = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            //Si encuentra el registro, construye un objeto TelefonoEstudiante. Si no lo encuentra, devuelve null
            ps.setInt(1, idTelefonoEstudiante);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new TelefonoEstudiante(
                            rs.getInt("idTelefonoEstudiante"),
                            rs.getInt("idEstudiante"),
                            rs.getString("numero"),
                            rs.getString("tipoTelefono"),
                            rs.getString("esPrincipal")
                    );
                }
            }
        }

        return null;
    }

    //Metodo para listar los telefonos de un estudiante
    @Override
    public List<TelefonoEstudiante> listarPorEstudiante(int idEstudiante) throws SQLException {

        List<TelefonoEstudiante> telefonos = new ArrayList<>();

        String sql = "SELECT idTelefonoEstudiante, idEstudiante, numero, "
                + "tipoTelefono, esPrincipal "
                + "FROM dbo.telefono_estudiante "
                + "WHERE idEstudiante = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idEstudiante);

            try (ResultSet rs = ps.executeQuery()) {
                //Construye un objeto y lo agrega a la lista.
                while (rs.next()) {

                    TelefonoEstudiante telefono = new TelefonoEstudiante(
                            rs.getInt("idTelefonoEstudiante"),
                            rs.getInt("idEstudiante"),
                            rs.getString("numero"),
                            rs.getString("tipoTelefono"),
                            rs.getString("esPrincipal")
                    );

                    telefonos.add(telefono);
                }
            }
        }

        return telefonos;
    }
}
