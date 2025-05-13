package ayuntamiento.vehiculos.common;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;

/**
 *
 * @author Cristian
 */
public class BackupUtil {

    private static final String DB_URL = System.getenv("APPDATA") + File.separator + PropertiesUtil.getProperty("DB_URL") + File.separator + "data.db";
    private static final String DATE_FORMAT = PropertiesUtil.getProperty("DATE_FORMAT");
    private static final String BUP_PATH = System.getenv("APPDATA") + File.separator + PropertiesUtil.getProperty("BUP_PATH");

    private static final int MAX_BUP = Integer.parseInt(PropertiesUtil.getProperty("MAX_BUP"));
    private static final String FULLPATH;

    static {
        createBackupDir();
        // Obtener fecha actual
        String fechaHoy = new SimpleDateFormat(DATE_FORMAT).format(new Date());
        // Archivo de backup con fecha
        FULLPATH = BUP_PATH + File.separator + "backup_" + fechaHoy + ".db";
        // Limpiar backup antiguos
        clearOldBackUps();
    }

    public static void createBackup() {
        Path source = Paths.get(DB_URL);
        Path target = Paths.get(FULLPATH);

        // Copiar archivo
        try {
            Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.err.println("Error al copiar la Base de datos");
            e.printStackTrace();
        }
    }

    private static void createBackupDir() {
        Path backupDir = Paths.get(BUP_PATH);
        try {
            Files.createDirectories(backupDir);
        } catch (IOException e) {
            System.err.println("Error al crear el directorio de Backups");
            e.printStackTrace();
        }
    }

    /**
     * Elimina los Backups más antiguos si exceden el número máximo permitido
     */
    private static void clearOldBackUps() {
        File logDir = new File(BUP_PATH);
        File[] archivos = logDir.listFiles((dir, name) -> name.startsWith("backup_") && name.endsWith(".db"));
        if (archivos != null && archivos.length > MAX_BUP) {
            // Ordenar archivos por fecha (más antiguos primero)
            Arrays.sort(archivos, Comparator.comparingLong(File::lastModified));
            archivos[0].delete();
        }
    }
}
