package persistencia;

import Dao.DAOModulo;
import Logica.Modulo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOModuloImpl implements DAOModulo {

    //Metodo para registrar un modulo nuevo
    @Override
    public int registrar(Modulo modulo) throws SQLException {

        String sql = "INSERT INTO dbo.modulo "
                + "(cantidadPisos, generoPermitido) "
                + "VALUES (?, ?)";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, modulo.getCantidadPisos());
            ps.setString(2, modulo.getGeneroPermitido());

            ps.executeUpdate();

            //Recupera el ID generado por SQL Server
            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {

                    int idGenerado = rs.getInt(1);

                    modulo.setIdModulo(idGenerado);

                    return idGenerado;
                }
            }

            throw new SQLException(
                    "No se pudo recuperar el id del modulo registrado."
            );
        }
    }

    //Metodo para modificar un modulo existente
    @Override
    public boolean modificar(Modulo modulo) throws SQLException {

        String sql = "UPDATE dbo.modulo SET "
                + "cantidadPisos = ?, "
                + "generoPermitido = ? "
                + "WHERE idModulo = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, modulo.getCantidadPisos());
            ps.setString(2, modulo.getGeneroPermitido());
            ps.setInt(3, modulo.getIdModulo());

            return ps.executeUpdate() > 0;
        }
    }

    //Metodo para desactivar un modulo mediante su id
    @Override
    public boolean desactivar(int idModulo) throws SQLException {

        String sql = "UPDATE dbo.modulo "
                + "SET activo = 0 "
                + "WHERE idModulo = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idModulo);

            return ps.executeUpdate() > 0;
        }
    }

    //Metodo para activar nuevamente un modulo
    @Override
    public boolean activar(int idModulo) throws SQLException {

        String sql = "UPDATE dbo.modulo "
                + "SET activo = 1 "
                + "WHERE idModulo = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idModulo);

            return ps.executeUpdate() > 0;
        }
    }

    //Metodo para buscar un modulo mediante su identificador
    @Override
    public Modulo buscarPorId(int idModulo) throws SQLException {

        String sql = "SELECT idModulo, cantidadPisos, generoPermitido, activo "
                + "FROM dbo.modulo "
                + "WHERE idModulo = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idModulo);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Modulo modulo = new Modulo(
                            rs.getInt("idModulo"),
                            rs.getInt("cantidadPisos"),
                            rs.getString("generoPermitido")
                    );

                    modulo.setActivo(rs.getBoolean("activo"));

                    return modulo;
                }
            }
        }

        return null;
    }

    //Metodo para listar todos los modulos registrados
    @Override
    public List<Modulo> listar() throws SQLException {

        List<Modulo> modulos = new ArrayList<>();

        String sql = "SELECT idModulo, cantidadPisos, generoPermitido, activo "
                + "FROM dbo.modulo "
                + "ORDER BY idModulo";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Modulo modulo = new Modulo(
                        rs.getInt("idModulo"),
                        rs.getInt("cantidadPisos"),
                        rs.getString("generoPermitido")
                );

                modulo.setActivo(rs.getBoolean("activo"));

                modulos.add(modulo);
            }
        }

        return modulos;
    }

}
