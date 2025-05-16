package ayuntamiento.vehiculos.dao;

import ayuntamiento.vehiculos.common.PropertiesUtil;
import ayuntamiento.vehiculos.common.SecurityUtil;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Cristian
 */
public class SQLiteDataBase {

    private static final String DB_PATH = System.getenv("APPDATA") + File.separator + PropertiesUtil.getProperty("DB_URL");
    private static final String DB_URL = "jdbc:sqlite:" + DB_PATH + File.separator + "data.db";

    public static boolean online = false;

    public static void create() {
        try {
            // Crear el directorio de la base de datos si no existe
            Files.createDirectories(Paths.get(DB_PATH));
        } catch (IOException e) {
            System.err.println("Error creando el directorio de la base de datos:");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void initialize() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            // Crear tabla de vehículos si no existe
            String sql = """
                CREATE TABLE IF NOT EXISTS vehiculos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nameplate TEXT NOT NULL UNIQUE,
                    brand TEXT NOT NULL,
                    model TEXT NOT NULL,
                    type TEXT NOT NULL,
                    itv TEXT NOT NULL,
                    insurance TEXT NOT NULL
                );
            """;
            stmt.execute(sql);

            // Aquí puedes añadir más sentencias para otras tablas si las necesitas
            sql = """
                CREATE TABLE IF NOT EXISTS usuarios (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    tipo INTEGER NOT NULL,
                    usuario TEXT NOT NULL UNIQUE,
                    contrasena TEXT NOT NULL
                );
            """;
            stmt.execute(sql);

        } catch (SQLException e) {
            System.err.println("Error inicializando la base de datos:");
            e.printStackTrace();
        }

        //Usuario Administrador
        
        String sql = "INSERT OR IGNORE INTO usuarios (tipo, usuario, contrasena) VALUES (?, ?, ?)";

        try (Connection conn = SQLiteDataBase.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, 1);
            pstmt.setString(2, "admin"); 
            pstmt.setString(3, SecurityUtil.hashPassword("admin"));

            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error insertando usuario:");
            e.printStackTrace();
        }

        online = true;
    }
}
