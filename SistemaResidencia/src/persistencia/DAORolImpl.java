package persistencia;

import Dao.DAORol;
import Logica.Rol;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class DAORolImpl implements DAORol {

    //Lista vacia donde se almacenan todos los roles
    @Override
    public List<Rol> listar() throws SQLException {

        List<Rol> roles = new ArrayList<>();

        String sql = "SELECT idRol, nombre " //Solicitud de todos los registros de la tabla
                + "FROM dbo.rol "
                + "ORDER BY idRol";

        try (
                Connection con = Conexion.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            //Se recorre cada resultado
            while (rs.next()) {
                //Se crea un objeto por cada registro
                Rol r = new Rol(
                        rs.getInt("idRol"),
                        rs.getString("nombre")
                );

                roles.add(r);
            }
        }

        return roles;
    }

    //Busca un rol por id
    @Override
    public Rol buscarPorId(int idRol) throws SQLException {

        String sql = "SELECT idRol, nombre "
                + "FROM dbo.rol "
                + "WHERE idRol = ?";

        try (
                Connection con = Conexion.obtenerConexion(); //conecta las consultas a la base de datos
                 PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idRol);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Rol(
                            rs.getInt("idRol"),
                            rs.getString("nombre")
                    );
                }
            }
        }

        return null;
    }

    //Busca un rol por nombre
    @Override
    public Rol buscarPorNombre(String nombre) throws SQLException {

        String sql = "SELECT idRol, nombre "
                + "FROM dbo.rol "
                + "WHERE nombre = ?";

        try (
                Connection con = Conexion.obtenerConexion(); // conecta las consultas a la base de datos
                 PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Rol(
                            rs.getInt("idRol"),
                            rs.getString("nombre")
                    );
                }
            }
        }

        return null;
    }

}
