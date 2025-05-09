
package ayuntamiento.vehiculos.dao;


import ayuntamiento.vehiculos.common.PropertiesUtil;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Cristian
 */
public class SQLiteDataBase {
    private static final String DB_URL = PropertiesUtil.getProperty("DB_URL");
    
    public static boolean online = false;
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL); 
    }
    
    public static void initialize() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            // Crear tabla de vehículos si no existe
            String sql = """
                CREATE TABLE IF NOT EXISTS vehiculos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    matricula TEXT NOT NULL,
                    marca TEXT NOT NULL,
                    modelo TEXT NOT NULL
                );
            """;
            stmt.execute(sql);

            // Aquí puedes añadir más sentencias para otras tablas si las necesitas
            sql = """
                CREATE TABLE IF NOT EXISTS usuarios (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    tipo INTEGER NOT NULL,
                    usuario TEXT NOT NULL,
                    contrasena TEXT NOT NULL
                );
            """;
            stmt.execute(sql);
            
            online = true;
            
        } catch (SQLException e) {
            System.err.println("Error inicializando la base de datos:");
            e.printStackTrace();
        }
    }
}
