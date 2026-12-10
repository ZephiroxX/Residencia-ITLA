package persistencia;

import Dao.DAOHabitacion;
import Logica.Habitacion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOHabitacionImpl implements DAOHabitacion {

//Metodo para registrar una habitacion nueva
    @Override
    public int registrar(Habitacion habitacion) throws SQLException {

        String sql = "INSERT INTO dbo.habitacion "
                + "(idModulo, letraHabitacion, piso, capacidad) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, habitacion.getIdModulo());
            ps.setString(2, habitacion.getLetraHabitacion());
            ps.setInt(3, habitacion.getPiso());
            ps.setInt(4, habitacion.getCapacidad());

            ps.executeUpdate();

            //Recupera el id generado por SQL Server
            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {

                    int idGenerado = rs.getInt(1);

                    habitacion.setIdHabitacion(idGenerado);

                    return idGenerado;
                }
            }

            throw new SQLException(
                    "No se pudo recuperar el id de la habitacion registrada"
            );
        }
    }

    //Metodo para modificar una habitacion existente
    @Override
    public boolean modificar(Habitacion habitacion) throws SQLException {

        String sql = "UPDATE dbo.habitacion SET "
                + "idModulo = ?, "
                + "letraHabitacion = ?, "
                + "piso = ?, "
                + "capacidad = ? "
                + "WHERE idHabitacion = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, habitacion.getIdModulo());
            ps.setString(2, habitacion.getLetraHabitacion());
            ps.setInt(3, habitacion.getPiso());
            ps.setInt(4, habitacion.getCapacidad());
            ps.setInt(5, habitacion.getIdHabitacion());

            return ps.executeUpdate() > 0;
        }
    }

    //Metodo para desactivar una habitacion mediante su id
    @Override
    public boolean desactivar(int idHabitacion) throws SQLException {

        String sql = "UPDATE dbo.habitacion "
                + "SET activo = 0 "
                + "WHERE idHabitacion = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idHabitacion);

            return ps.executeUpdate() > 0;
        }
    }

    //Metodo para activar nuevamente una habitacion
    @Override
    public boolean activar(int idHabitacion) throws SQLException {

        String sql = "UPDATE dbo.habitacion "
                + "SET activo = 1 "
                + "WHERE idHabitacion = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idHabitacion);

            return ps.executeUpdate() > 0;
        }
    }

    //Metodo para buscar una habitacion mediante su identificador
    @Override
    public Habitacion buscarPorId(int idHabitacion) throws SQLException {

        String sql = "SELECT idHabitacion, idModulo, letraHabitacion, "
                + "piso, capacidad, activo "
                + "FROM dbo.habitacion "
                + "WHERE idHabitacion = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idHabitacion);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Habitacion habitacion = new Habitacion(
                            rs.getInt("idHabitacion"),
                            rs.getInt("idModulo"),
                            rs.getString("letraHabitacion"),
                            rs.getInt("piso"),
                            rs.getInt("capacidad")
                    );

                    habitacion.setActivo(rs.getBoolean("activo"));

                    return habitacion;
                }
            }
        }

        return null;
    }

    //Metodo para buscar una habitacion mediante su modulo, piso y letra
    @Override
    public Habitacion buscarPorUbicacion(int idModulo, int piso,
            String letraHabitacion) throws SQLException {

        String sql = "SELECT idHabitacion, idModulo, letraHabitacion, "
                + "piso, capacidad, activo "
                + "FROM dbo.habitacion "
                + "WHERE idModulo = ? "
                + "AND piso = ? "
                + "AND letraHabitacion = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idModulo);
            ps.setInt(2, piso);
            ps.setString(3, letraHabitacion);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Habitacion habitacion = new Habitacion(
                            rs.getInt("idHabitacion"),
                            rs.getInt("idModulo"),
                            rs.getString("letraHabitacion"),
                            rs.getInt("piso"),
                            rs.getInt("capacidad")
                    );

                    habitacion.setActivo(rs.getBoolean("activo"));

                    return habitacion;
                }
            }
        }

        return null;
    }

    //Metodo para listar todas las habitaciones registradas
    @Override
    public List<Habitacion> listar() throws SQLException {

        List<Habitacion> habitaciones = new ArrayList<>();

        String sql = "SELECT idHabitacion, idModulo, letraHabitacion, "
                + "piso, capacidad, activo "
                + "FROM dbo.habitacion "
                + "ORDER BY idModulo, piso, letraHabitacion";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Habitacion habitacion = new Habitacion(
                        rs.getInt("idHabitacion"),
                        rs.getInt("idModulo"),
                        rs.getString("letraHabitacion"),
                        rs.getInt("piso"),
                        rs.getInt("capacidad")
                );

                habitacion.setActivo(rs.getBoolean("activo"));

                habitaciones.add(habitacion);
            }
        }

        return habitaciones;
    }

    //Metodo para listar las habitaciones pertenecientes a un modulo
    @Override
    public List<Habitacion> listarPorModulo(int idModulo) throws SQLException {

        List<Habitacion> habitaciones = new ArrayList<>();

        String sql = "SELECT idHabitacion, idModulo, letraHabitacion, "
                + "piso, capacidad, activo "
                + "FROM dbo.habitacion "
                + "WHERE idModulo = ? "
                + "ORDER BY piso, letraHabitacion";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idModulo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Habitacion habitacion = new Habitacion(
                            rs.getInt("idHabitacion"),
                            rs.getInt("idModulo"),
                            rs.getString("letraHabitacion"),
                            rs.getInt("piso"),
                            rs.getInt("capacidad")
                    );

                    habitacion.setActivo(rs.getBoolean("activo"));

                    habitaciones.add(habitacion);
                }
            }
        }

        return habitaciones;
    }
}
