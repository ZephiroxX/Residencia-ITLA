package persistencia;

import Dao.DAOAsignacionHabitacion;
import Logica.AsignacionHabitacion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DAOAsignacionHabitacionImpl
        implements DAOAsignacionHabitacion {

    //Registra una asignacion nueva
    @Override
    public int registrar(AsignacionHabitacion asignacion) throws SQLException {

        String sql = "INSERT INTO dbo.asignacion_Habitacion "
                + "(fechaInicio, fechaFindate, estadoAsignacion, "
                + "idEstudiante, idModulo, idHabitacion) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDate(1, asignacion.getFechaInicio());
            ps.setDate(2, asignacion.getFechaFindate());
            ps.setString(3, asignacion.getEstadoAsignacion());
            ps.setInt(4, asignacion.getIdEstudiante());
            ps.setInt(5, asignacion.getIdModulo());
            ps.setInt(6, asignacion.getIdHabitacion());

            int filas = ps.executeUpdate();

            if (filas > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {
                        int idGenerado = rs.getInt(1);

                        asignacion.setIdAsignacionHabitacion(idGenerado);

                        return idGenerado;
                    }
                }
            }
        }

        return 0;
    }

    //Modifica los datos de una asignacion
    @Override
    public boolean modificar(AsignacionHabitacion asignacion) throws SQLException {

        String sql = "UPDATE dbo.asignacion_Habitacion SET "
                + "fechaInicio = ?, "
                + "fechaFindate = ?, "
                + "estadoAsignacion = ?, "
                + "idEstudiante = ?, "
                + "idModulo = ?, "
                + "idHabitacion = ? "
                + "WHERE idAsignacionHabitacion = ?";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setDate(1, asignacion.getFechaInicio());
            ps.setDate(2, asignacion.getFechaFindate());
            ps.setString(3, asignacion.getEstadoAsignacion());
            ps.setInt(4, asignacion.getIdEstudiante());
            ps.setInt(5, asignacion.getIdModulo());
            ps.setInt(6, asignacion.getIdHabitacion());
            ps.setInt(7, asignacion.getIdAsignacionHabitacion());

            return ps.executeUpdate() > 0;
        }
    }

    //Busca una asignacion por su id
    @Override
    public AsignacionHabitacion buscarPorId(int idAsignacionHabitacion) throws SQLException {

        String sql = "SELECT idAsignacionHabitacion, fechaInicio, "
                + "fechaFindate, estadoAsignacion, idEstudiante, "
                + "idModulo, idHabitacion "
                + "FROM dbo.asignacion_Habitacion "
                + "WHERE idAsignacionHabitacion = ?";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idAsignacionHabitacion);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return convertirAsignacion(rs);
                }
            }
        }

        return null;
    }

    //Lista todas las asignaciones
    @Override
    public List<AsignacionHabitacion> listar() throws SQLException {

        List<AsignacionHabitacion> asignaciones = new ArrayList<>();

        String sql = "SELECT idAsignacionHabitacion, fechaInicio, "
                + "fechaFindate, estadoAsignacion, idEstudiante, "
                + "idModulo, idHabitacion "
                + "FROM dbo.asignacion_Habitacion "
                + "ORDER BY idAsignacionHabitacion";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                asignaciones.add(convertirAsignacion(rs));
            }
        }

        return asignaciones;
    }

    //Lista las asignaciones de un estudiante
    @Override
    public List<AsignacionHabitacion> listarPorEstudiante(int idEstudiante) throws SQLException {

        List<AsignacionHabitacion> asignaciones = new ArrayList<>();

        String sql = "SELECT idAsignacionHabitacion, fechaInicio, "
                + "fechaFindate, estadoAsignacion, idEstudiante, "
                + "idModulo, idHabitacion "
                + "FROM dbo.asignacion_Habitacion "
                + "WHERE idEstudiante = ? "
                + "ORDER BY fechaInicio DESC";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idEstudiante);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    asignaciones.add(convertirAsignacion(rs));
                }
            }
        }

        return asignaciones;
    }

    //Lista las asignaciones de una habitacion
    @Override
    public List<AsignacionHabitacion> listarPorHabitacion(int idHabitacion) throws SQLException {

        List<AsignacionHabitacion> asignaciones = new ArrayList<>();

        String sql = "SELECT idAsignacionHabitacion, fechaInicio, "
                + "fechaFindate, estadoAsignacion, idEstudiante, "
                + "idModulo, idHabitacion "
                + "FROM dbo.asignacion_Habitacion "
                + "WHERE idHabitacion = ? "
                + "ORDER BY fechaInicio DESC";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idHabitacion);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    asignaciones.add(convertirAsignacion(rs));
                }
            }
        }

        return asignaciones;
    }

    //Lista las asignaciones de un modulo
    @Override
    public List<AsignacionHabitacion> listarPorModulo(int idModulo) throws SQLException {

        List<AsignacionHabitacion> asignaciones = new ArrayList<>();

        String sql = "SELECT idAsignacionHabitacion, fechaInicio, "
                + "fechaFindate, estadoAsignacion, idEstudiante, "
                + "idModulo, idHabitacion "
                + "FROM dbo.asignacion_Habitacion "
                + "WHERE idModulo = ? "
                + "ORDER BY fechaInicio DESC";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idModulo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    asignaciones.add(convertirAsignacion(rs));
                }
            }
        }

        return asignaciones;
    }

    //Evita repetir la construccion del objeto en cada consulta
    private AsignacionHabitacion convertirAsignacion(ResultSet rs) throws SQLException {

        return new AsignacionHabitacion(
                rs.getInt("idAsignacionHabitacion"),
                rs.getDate("fechaInicio"),
                rs.getDate("fechaFindate"),
                rs.getString("estadoAsignacion"),
                rs.getInt("idEstudiante"),
                rs.getInt("idModulo"),
                rs.getInt("idHabitacion")
        );
    }
}
