package persistencia;

import Dao.DAOCarrera;
import Logica.Carrera;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOCarreraImpl implements DAOCarrera {

    //Metodo para registrar una carrera nueva
    @Override
    public boolean registrar(Carrera carrera) throws SQLException {

        String sql = "INSERT INTO dbo.carrera "
                + "(idCarrera, nombreCarrera) "
                + "VALUES (?, ?)";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, carrera.getIdCarrera());
            ps.setString(2, carrera.getNombreCarrera());

            return ps.executeUpdate() > 0;
        }
    }

    //Modifica el nombre de una carrera
    @Override
    public boolean modificar(Carrera carrera) throws SQLException {

        String sql = "UPDATE dbo.carrera SET "
                + "nombreCarrera = ? "
                + "WHERE idCarrera = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, carrera.getNombreCarrera());
            ps.setInt(2, carrera.getIdCarrera());

            return ps.executeUpdate() > 0;
        }
    }

    // Elimina una carrera mediante su identificador
    @Override
    public boolean eliminar(int idCarrera) throws SQLException {
        String sql = "DELETE FROM dbo.carrera "
                + "WHERE idCarrera = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCarrera);

            return ps.executeUpdate() > 0;
        }
    }

    //Busca una carrera mediante su identificador
    @Override
    public Carrera buscarPorId(int idCarrera) throws SQLException {

        String sql = "SELECT idCarrera, nombreCarrera "
                + "FROM dbo.carrera "
                + "WHERE idCarrera = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCarrera);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Carrera(
                            rs.getInt("idCarrera"),
                            rs.getString("nombreCarrera")
                    );
                }
            }
        }

        return null;
    }

    //Busca una carrera mediante su nombre
    @Override
    public Carrera buscarPorNombre(String nombreCarrera) throws SQLException {
        String sql = "SELECT idCarrera, nombreCarrera "
                + "FROM dbo.carrera "
                + "WHERE nombreCarrera = ?";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombreCarrera);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Carrera(
                            rs.getInt("idCarrera"),
                            rs.getString("nombreCarrera")
                    );
                }
            }
        }

        return null;
    }

    
       //Obtiene todas las carreras registradas
    @Override
    public List<Carrera> listar() throws SQLException {

        List<Carrera> carreras = new ArrayList<>();

        String sql = "SELECT idCarrera, nombreCarrera "
                + "FROM dbo.carrera "
                + "ORDER BY idCarrera";

        try (Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Carrera carrera = new Carrera(
                        rs.getInt("idCarrera"),
                        rs.getString("nombreCarrera")
                );

                carreras.add(carrera);
            }
        }

        return carreras;
    }
}
