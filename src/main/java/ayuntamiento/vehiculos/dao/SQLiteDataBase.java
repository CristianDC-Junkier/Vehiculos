package ayuntamiento.vehiculos.dao;

import ayuntamiento.vehiculos.common.CipherUtil;
import static ayuntamiento.vehiculos.common.LoggerUtil.log;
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
 * Controlador que controla el acceso a la base de datos SQLite y su creación
 *
 * @author Cristian Delgado Cruz
 * @since 2025-05-08
 * @version 2.1
 */
public class SQLiteDataBase {

    private static Connection conn = null;
    private static final String DB_PATH = System.getenv("APPDATA")
            + File.separator + PropertiesUtil.getProperty("DB_URL");
    private static final String DB_URL = "jdbc:sqlite:" + DB_PATH
            + File.separator + "data.db";

    public static void create() throws SQLException {
        try {
            Files.createDirectories(Paths.get(DB_PATH));
            open();
        } catch (IOException e) {
            log("Error al crear la carpeta de la Base de datos: " + e.getMessage());
        }
    }

    public static void open() throws SQLException {
        if (conn == null || conn.isClosed()) {
            conn = DriverManager.getConnection(DB_URL);
        }
    }

    public static void close() throws SQLException {
        if (conn != null && !conn.isClosed()) {
            conn.close();
        }    
    }

    public static Connection getConnection() throws SQLException {
        return conn;
    }

    /**
     * Iniciar la base de datos
     */
    public static void initialize() throws SQLException {
        
        create();
        
        try (Statement stmt = getConnection().createStatement()) {

            String sql = """
                    CREATE TABLE IF NOT EXISTS vehiculos (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        numplate TEXT NOT NULL UNIQUE,
                        vehicle TEXT NOT NULL,
                        destination TEXT,
                        type TEXT NOT NULL,
                        status TEXT NOT NULL,
                        allocation TEXT,
                        kms_last_check INTEGER,
                        last_check TEXT,
                        itv_rent TEXT,
                        insurance TEXT
                    );
                    """;
            stmt.execute(sql);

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
            log("Error inicializando la base de datos: " + e.getMessage());
        }

        // Usuario admin por defecto
        String sql = "INSERT OR IGNORE INTO usuarios (tipo, usuario, contrasena) VALUES (?, ?, ?)";
        try (PreparedStatement ps = getConnection().prepareStatement(sql)) {
            ps.setInt(1, 1);
            ps.setString(2, CipherUtil.encrypt("admin"));
            ps.setString(3, SecurityUtil.hashPassword("Almonte@admin"));
            ps.executeUpdate();
        } catch (SQLException e) {
            log("Error insertando admin: " + e.getMessage());
        }
    }
}
