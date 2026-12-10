package persistencia;

import Dao.DAOEstudiante;
import Logica.Estudiante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOEstudianteImpl implements DAOEstudiante {

    //Metodo para registrar un estudiante nuevo.
    @Override
    public boolean registrar(Estudiante estudiante) throws SQLException {

        String sql = "INSERT INTO dbo.estudiante "
                + "(idEstudiante, idCarrera, nombre, apellido, cedula, correoInstitucional) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, estudiante.getIdEstudiante());
            ps.setInt(2, estudiante.getIdCarrera());
            ps.setString(3, estudiante.getNombre());
            ps.setString(4, estudiante.getApellido());
            ps.setString(5, estudiante.getCedula());
            ps.setString(6, estudiante.getCorreoInstitucional());

            return ps.executeUpdate() > 0;
        }

    }

    //Metodo para modificar los datos de un estudiante
    @Override
    public boolean modificar(Estudiante estudiante) throws SQLException {

        String sql = "UPDATE dbo.estudiante SET "
                + "idCarrera = ?, "
                + "nombre = ?, "
                + "apellido = ?, "
                + "cedula = ?, "
                + "correoInstitucional = ? "
                + "WHERE idEstudiante = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, estudiante.getIdCarrera());
            ps.setString(2, estudiante.getNombre());
            ps.setString(3, estudiante.getApellido());
            ps.setString(4, estudiante.getCedula());
            ps.setString(5, estudiante.getCorreoInstitucional());
            ps.setInt(6, estudiante.getIdEstudiante());

            return ps.executeUpdate() > 0;
        }
    }

    //Permite activar un estudiante mediante su id
    @Override
    public boolean activar(int idEstudiante) throws SQLException {
        String sql = "UPDATE dbo.estudiante "
                + "SET activo = 1 "
                + "WHERE idEstudiante = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idEstudiante);

            return ps.executeUpdate() > 0;
        }
    }

    //Permite desactivar un estudiante mediante su id
    @Override
    public boolean desactivar(int idEstudiante) throws SQLException {

        String sql = "UPDATE dbo.estudiante "
                + "SET activo = 0 "
                + "WHERE idEstudiante = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idEstudiante);

            return ps.executeUpdate() > 0;
        }
    }

    //Buscar por el id del estudiante
    @Override
    public Estudiante buscarPorId(int idEstudiante) throws SQLException {

        String sql = "SELECT idEstudiante, idCarrera, nombre, apellido, "
                + "cedula, correoInstitucional, activo "
                + "FROM dbo.estudiante "
                + "WHERE idEstudiante = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idEstudiante);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Estudiante estudiante = new Estudiante(
                            rs.getInt("idEstudiante"),
                            rs.getInt("idCarrera"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("cedula"),
                            rs.getString("correoInstitucional")
                    );

                    estudiante.setActivo(rs.getBoolean("activo"));

                    return estudiante;
                }
            }
        }

        return null;
    }

    //Busca por cedula del estudiante
    @Override
    public Estudiante buscarPorCedula(String cedula) throws SQLException {
        String sql = "SELECT idEstudiante, idCarrera, nombre, apellido, "
                + "cedula, correoInstitucional, activo "
                + "FROM dbo.estudiante "
                + "WHERE cedula = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cedula);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Estudiante estudiante = new Estudiante(
                            rs.getInt("idEstudiante"),
                            rs.getInt("idCarrera"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("cedula"),
                            rs.getString("correoInstitucional")
                    );

                    estudiante.setActivo(rs.getBoolean("activo"));

                    return estudiante;
                }
            }
        }

        return null;
    }

    //Metodo para listar todos los estudiantes
    @Override
    public List<Estudiante> listar() throws SQLException {
        List<Estudiante> estudiantes = new ArrayList<>();

        String sql = "SELECT idEstudiante, idCarrera, nombre, apellido, "
                + "cedula, correoInstitucional, activo "
                + "FROM dbo.estudiante "
                + "ORDER BY idEstudiante";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Estudiante estudiante = new Estudiante(
                        rs.getInt("idEstudiante"),
                        rs.getInt("idCarrera"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("cedula"),
                        rs.getString("correoInstitucional")
                );

                estudiante.setActivo(rs.getBoolean("activo"));

                estudiantes.add(estudiante);
            }
        }

        return estudiantes;
    }

    //Metodo para listar los estudiantes pertenecientes a una carrera
    @Override
    public List<Estudiante> listarPorCarrera(int idCarrera) throws SQLException {
        List<Estudiante> estudiantes = new ArrayList<>();

        String sql = "SELECT idEstudiante, idCarrera, nombre, apellido, "
                + "cedula, correoInstitucional, activo "
                + "FROM dbo.estudiante "
                + "WHERE idCarrera = ? "
                + "ORDER BY idEstudiante";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCarrera);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Estudiante estudiante = new Estudiante(
                            rs.getInt("idEstudiante"),
                            rs.getInt("idCarrera"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("cedula"),
                            rs.getString("correoInstitucional")
                    );

                    estudiante.setActivo(rs.getBoolean("activo"));

                    estudiantes.add(estudiante);
                }
            }
        }

        return estudiantes;

    }

}
