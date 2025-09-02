package ayuntamiento.vehiculos.service;

import ayuntamiento.vehiculos.common.PropertiesUtil;
import ayuntamiento.vehiculos.dao.SQLiteDataBase;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.sql.SQLException;

/**
 * Clase estatica que controla la importación y exportacion de la base de datos
 *
 * @author Cristian Delgado Cruz
 * @since 2025-09-02
 * @version 1.0
 */
public class DBService {

    private static final String DB_PATH = System.getenv("APPDATA")
            + File.separator + PropertiesUtil.getProperty("DB_URL")
            + File.separator + "data.db";

    public void importDatabase(Path source) throws IOException, SQLException {
        try {
            SQLiteDataBase.close();
        } catch (SQLException sqlE) {
            throw new SQLException(
                    "Error al cerrar la Base de Datos: \n" + sqlE.getMessage(), sqlE);
        }
        Files.copy(source, Path.of(DB_PATH), StandardCopyOption.REPLACE_EXISTING);
        try {
            SQLiteDataBase.open();
        } catch (SQLException sqlE) {
            throw new SQLException(
                    "Error al abrir la Base de Datos: \n" + sqlE.getMessage(), sqlE);
        }
        UserService.rechargeList();
        VehicleService.rechargeList();

    }

    public void exportDatabase(Path destination) throws IOException, SQLException {
        try {
            SQLiteDataBase.close();
        } catch (SQLException sqlE) {
            throw new SQLException(
                    "Error al cerrar la Base de Datos: \n" + sqlE.getMessage(), sqlE);
        }
        Files.copy(Path.of(DB_PATH), destination, StandardCopyOption.REPLACE_EXISTING);
        try {
            SQLiteDataBase.open();
        } catch (SQLException sqlE) {
            throw new SQLException(
                    "Error al abrir la Base de Datos: \n" + sqlE.getMessage(), sqlE);
        }
    }
}
