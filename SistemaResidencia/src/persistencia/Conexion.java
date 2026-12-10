package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=Residencia;encrypt=true;trustServerCertificate=true;";
    private static final String USER = "buscador";
    private static final String PASSWORD = "123456";

    private Conexion() {
    }
    

    public static Connection obtenerConexion() throws SQLException {

        if (USER == null || PASSWORD == null) {
            throw new SQLException(
                "No se han configurado las credenciales"
            );
        }
    
        return DriverManager.getConnection(URL,USER,PASSWORD);
    }
    
}
