package persistencia;

import Dao.DAOIncidencia;
import Logica.Incidencia;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class DAOIncidenciaImpl implements DAOIncidencia {

    //Registra una incidencia nueva
    @Override
    public boolean registrar(Incidencia incidencia) throws SQLException {

        String sql = "INSERT INTO dbo.incidencias "
                + "(idIncidencias, idUsuario, idEstudiante, "
                + "idHabitacion, idZonaComun, titulo, "
                + "incidenciasDescription, tipoIncidencia, "
                + "estado, fechaRegistro, fecha_cierre) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, incidencia.getIdIncidencias());
            ps.setInt(2, incidencia.getIdUsuario());

            asignarInteger(ps, 3, incidencia.getIdEstudiante());
            asignarInteger(ps, 4, incidencia.getIdHabitacion());
            asignarInteger(ps, 5, incidencia.getIdZonaComun());

            ps.setString(6, incidencia.getTitulo());
            ps.setString(7, incidencia.getIncidenciasDescription());
            ps.setString(8, incidencia.getTipoIncidencia());
            ps.setString(9, incidencia.getEstado());

            ps.setDate(10, incidencia.getFechaRegistro());
            ps.setDate(11, incidencia.getFecha_cierre());

            return ps.executeUpdate() > 0;
        }
    }

    //Modifica los datos de una incidencia
    @Override
    public boolean modificar(Incidencia incidencia) throws SQLException {

        String sql = "UPDATE dbo.incidencias SET "
                + "idUsuario = ?, "
                + "idEstudiante = ?, "
                + "idHabitacion = ?, "
                + "idZonaComun = ?, "
                + "titulo = ?, "
                + "incidenciasDescription = ?, "
                + "tipoIncidencia = ?, "
                + "estado = ?, "
                + "fechaRegistro = ?, "
                + "fecha_cierre = ? "
                + "WHERE idIncidencias = ?";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, incidencia.getIdUsuario());

            asignarInteger(ps, 2, incidencia.getIdEstudiante());
            asignarInteger(ps, 3, incidencia.getIdHabitacion());
            asignarInteger(ps, 4, incidencia.getIdZonaComun());

            ps.setString(5, incidencia.getTitulo());
            ps.setString(6, incidencia.getIncidenciasDescription());
            ps.setString(7, incidencia.getTipoIncidencia());
            ps.setString(8, incidencia.getEstado());

            ps.setDate(9, incidencia.getFechaRegistro());
            ps.setDate(10, incidencia.getFecha_cierre());

            ps.setInt(11, incidencia.getIdIncidencias());

            return ps.executeUpdate() > 0;
        }
    }

    //Busca una incidencia por su id
    @Override
    public Incidencia buscarPorId(int idIncidencias) throws SQLException {

        String sql = "SELECT idIncidencias, idUsuario, "
                + "idEstudiante, idHabitacion, idZonaComun, "
                + "titulo, incidenciasDescription, tipoIncidencia, "
                + "estado, fechaRegistro, fecha_cierre "
                + "FROM dbo.incidencias "
                + "WHERE idIncidencias = ?";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idIncidencias);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return convertirIncidencia(rs);
                }
            }
        }

        return null;
    }

    //Lista todas las incidencias
    @Override
    public List<Incidencia> listar() throws SQLException {

        List<Incidencia> incidencias = new ArrayList<>();

        String sql = "SELECT idIncidencias, idUsuario, "
                + "idEstudiante, idHabitacion, idZonaComun, "
                + "titulo, incidenciasDescription, tipoIncidencia, "
                + "estado, fechaRegistro, fecha_cierre "
                + "FROM dbo.incidencias "
                + "ORDER BY fechaRegistro DESC";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                incidencias.add(convertirIncidencia(rs));
            }
        }

        return incidencias;
    }

    //Lista las incidencias registradas por un usuario
    @Override
    public List<Incidencia> listarPorUsuario(int idUsuario) throws SQLException {

        return listarPorRelacion("idUsuario", idUsuario);
    }

    // Listar las incidencias relacionadas con un estudiante.
    @Override
    public List<Incidencia> listarPorEstudiante(int idEstudiante)
            throws SQLException {

        return listarPorRelacion("idEstudiante", idEstudiante);
    }

    //Listar las incidencias relacionadas con una habitacion
    @Override
    public List<Incidencia> listarPorHabitacion(int idHabitacion) throws SQLException {

        return listarPorRelacion("idHabitacion", idHabitacion);
    }

    //Listar las incidencias relacionadas con una zona comun
    @Override
    public List<Incidencia> listarPorZonaComun(int idZonaComun)
            throws SQLException {

        return listarPorRelacion("idZonaComun", idZonaComun);
    }

    //Metodo auxiliar para consultar incidencias por una relacion
    private List<Incidencia> listarPorRelacion(String columna, int id) throws SQLException {

        List<Incidencia> incidencias = new ArrayList<>();

        String sql = "SELECT idIncidencias, idUsuario, "
                + "idEstudiante, idHabitacion, idZonaComun, "
                + "titulo, incidenciasDescription, tipoIncidencia, "
                + "estado, fechaRegistro, fecha_cierre "
                + "FROM dbo.incidencias "
                + "WHERE " + columna + " = ? "
                + "ORDER BY fechaRegistro DESC";

        try (Connection conexion = Conexion.obtenerConexion(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    incidencias.add(convertirIncidencia(rs));
                }
            }
        }

        return incidencias;
    }

    //Asignar un Integer que puede contener null
    private void asignarInteger(PreparedStatement ps, int posicion, Integer valor) throws SQLException {

        if (valor == null) {
            ps.setNull(posicion, Types.INTEGER);
        } else {
            ps.setInt(posicion, valor);
        }
    }

    //Recuperar un Integer que puede contener null desde SQL Server
    private Integer obtenerInteger(ResultSet rs, String columna) throws SQLException {

        int valor = rs.getInt(columna);

        if (rs.wasNull()) {
            return null;
        }

        return valor;
    }

    //Convertir un registro SQL en un objeto Incidencia
    private Incidencia convertirIncidencia(ResultSet rs) throws SQLException {

        return new Incidencia(
                rs.getInt("idIncidencias"),
                rs.getInt("idUsuario"),
                obtenerInteger(rs, "idEstudiante"),
                obtenerInteger(rs, "idHabitacion"),
                obtenerInteger(rs, "idZonaComun"),
                rs.getString("titulo"),
                rs.getString("incidenciasDescription"),
                rs.getString("tipoIncidencia"),
                rs.getString("estado"),
                rs.getDate("fechaRegistro"),
                rs.getDate("fecha_cierre")
        );
    }
}
