package persistencia;

import Dao.DAOZonaComun;
import Logica.ZonaComun;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DAOZonaComunImpl implements DAOZonaComun {

    //Registrar una zona nueva
    @Override
    public int registrar(ZonaComun zona) throws SQLException {

        String sql = "INSERT INTO dbo.zona_comun "
                + "(idModulo, nombreZona, tipoZona, piso, descripcion) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, zona.getIdModulo());
            ps.setString(2, zona.getNombreZona());
            ps.setString(3, zona.getTipoZona());
            ps.setInt(4, zona.getPiso());
            ps.setString(5, zona.getDescripcion());

            int filas = ps.executeUpdate();

            if (filas > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {
                        int idGenerado = rs.getInt(1);
                        zona.setIdZonaComun(idGenerado);

                        return idGenerado;
                    }
                }
            }
        }

        return 0;
    }

    //Modificar los datos de una zona
    @Override
    public boolean modificar(ZonaComun zona) throws SQLException {

        String sql = "UPDATE dbo.zona_comun SET "
                + "idModulo = ?, "
                + "nombreZona = ?, "
                + "tipoZona = ?, "
                + "piso = ?, "
                + "descripcion = ? "
                + "WHERE idZonaComun = ?";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, zona.getIdModulo());
            ps.setString(2, zona.getNombreZona());
            ps.setString(3, zona.getTipoZona());
            ps.setInt(4, zona.getPiso());
            ps.setString(5, zona.getDescripcion());
            ps.setInt(6, zona.getIdZonaComun());

            return ps.executeUpdate() > 0;
        }
    }

    //Desactivar una zona
    @Override
    public boolean desactivar(int idZonaComun) throws SQLException {

        return actualizarEstado(idZonaComun, false);
    }

    //Reactivar una zona
    @Override
    public boolean activar(int idZonaComun) throws SQLException {

        return actualizarEstado(idZonaComun, true);
    }

    //Metodo auxiliar para cambiar el estado de una zona
    private boolean actualizarEstado(int idZonaComun, boolean activo)
            throws SQLException {

        String sql = "UPDATE dbo.zona_comun "
                + "SET activo = ? "
                + "WHERE idZonaComun = ?";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setBoolean(1, activo);
            ps.setInt(2, idZonaComun);

            return ps.executeUpdate() > 0;
        }
    }

    //Buscar una zona por su id
    @Override
    public ZonaComun buscarPorId(int idZonaComun) throws SQLException {

        String sql = "SELECT idZonaComun, idModulo, nombreZona, "
                + "tipoZona, piso, descripcion, activo "
                + "FROM dbo.zona_comun "
                + "WHERE idZonaComun = ?";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idZonaComun);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return convertirZona(rs);
                }
            }
        }

        return null;
    }

    //Listar todas las zonas
    @Override
    public List<ZonaComun> listar() throws SQLException {

        List<ZonaComun> zonas = new ArrayList<>();

        String sql = "SELECT idZonaComun, idModulo, nombreZona, "
                + "tipoZona, piso, descripcion, activo "
                + "FROM dbo.zona_comun "
                + "ORDER BY idZonaComun";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                zonas.add(convertirZona(rs));
            }
        }

        return zonas;
    }

    //Listar las zonas pertenecientes a un modulo
    @Override
    public List<ZonaComun> listarPorModulo(int idModulo)
            throws SQLException {

        List<ZonaComun> zonas = new ArrayList<>();

        String sql = "SELECT idZonaComun, idModulo, nombreZona, "
                + "tipoZona, piso, descripcion, activo "
                + "FROM dbo.zona_comun "
                + "WHERE idModulo = ? "
                + "ORDER BY piso, nombreZona";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idModulo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    zonas.add(convertirZona(rs));
                }
            }
        }

        return zonas;
    }

    //Convertir un registro de SQL Server en un objeto ZonaComun
    private ZonaComun convertirZona(ResultSet rs) throws SQLException {

        ZonaComun zona = new ZonaComun(
                rs.getInt("idZonaComun"),
                rs.getInt("idModulo"),
                rs.getString("nombreZona"),
                rs.getString("tipoZona"),
                rs.getInt("piso"),
                rs.getString("descripcion")
        );

        zona.setActivo(rs.getBoolean("activo"));

        return zona;
    }
}
