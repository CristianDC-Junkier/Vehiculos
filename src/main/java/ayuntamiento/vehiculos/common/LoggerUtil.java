package ayuntamiento.vehiculos.common;

import ayuntamiento.vehiculos.model.User;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

/**
 * Clase que se se encarga de escribir los diferentes logs de la aplicación para
 * registrar los movimientos de cada usuario y sus fallos.
 *
 * @author Cristian
 * @version 1.0
 * @since 2025-05-09
 */
public class LoggerUtil {
    private static final String LOG_PATH = PropertiesUtil.getProperty("LOG_PATH");
    private static final String DATE_FORMAT = PropertiesUtil.getProperty("DATE_FORMAT");
    private static final String TIME_FORMAT = PropertiesUtil.getProperty("TIME_FORMAT");

    private static final int MAX_LOGS = Integer.parseInt(PropertiesUtil.getProperty("MAX_LOGS"));
    private static String FULLPATH;
    private static int CONNECTIONCOUNT = 1;

    static {
        try {
            // Ruta completa para crear el directorio de logs
            String path = new File(".").getCanonicalPath() + LOG_PATH;
            Files.createDirectories(Paths.get(path));  // Crear directorio si no existe

            // Obtener fecha actual
            String fechaHoy = new SimpleDateFormat(DATE_FORMAT).format(new Date());
            FULLPATH = path + File.separator + "log_" + fechaHoy + ".txt";  // Archivo de log con fecha

            // Limpiar logs antiguos
            clearOldLogs();

        } catch (IOException e) {
            System.err.println("Error al inicializar el log: " + e.getMessage());
        }
    }

    /**
     * Inicializa o carga el log de hoy
     *
     * @param user Usuario que invoca al log
     */
    public static void iniLog(User user) {
        try {
            File logFile = new File(FULLPATH);
            if (!logFile.exists()) {
                // Si el log no existe, crearlo y agregar "Conexión 1"
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFile, true))) {
                    writer.write("Conexión 1 - NAME:" + user.getUsuario() + " ID:" + user.getId() + " TYPE:"
                            + user.getTipo().name() + "\n");
                    writer.write("--------------------------\n");
                }
            } else {
                // Si el log ya existe, contar conexiones previas
                List<String> lineas = Files.readAllLines(logFile.toPath());
                for (String linea : lineas) {
                    if (linea.startsWith("Conexión")) {
                        CONNECTIONCOUNT++;
                    }
                }
                // Agregar nueva conexión
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFile, true))) {
                    writer.write("\nConexión " + CONNECTIONCOUNT + " - NAME:" + user.getUsuario() + " ID:" + user.getId() + " TYPE:"
                            + user.getTipo().name() + "\n");
                    writer.write("--------------------------\n");
                }
            }
        } catch (IOException e) {
            System.err.println("Error al inicializar el log: " + e.getMessage());
        }
    }

    /**
     * Elimina los logs más antiguos si exceden el número máximo permitido
     */
    private static void clearOldLogs() {
        try {
            String path = new File(".").getCanonicalPath() + LOG_PATH;
            File logDir = new File(path);
            File[] archivos = logDir.listFiles((dir, name) -> name.startsWith("log_") && name.endsWith(".txt"));

            if (archivos != null && archivos.length > MAX_LOGS) {
                // Ordenar archivos por fecha (más antiguos primero)
                Arrays.sort(archivos, Comparator.comparingLong(File::lastModified));

                // Eliminar el archivo más antiguo
                if (archivos[0].delete()) {
                    System.out.println("Log antiguo eliminado: " + archivos[0].getName());
                } else {
                    System.err.println("No se pudo eliminar el log antiguo: " + archivos[0].getName());
                }
            }
        } catch (IOException e) {
            System.err.println("Error al limpiar logs antiguos: " + e.getMessage());
        }
    }

    /**
     * Escribe un mensaje en el archivo de log
     *
     * @param mensaje mensaje que se escribe en el log
     */
    public static void log(String mensaje) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FULLPATH, true))) {
            String timestamp = new SimpleDateFormat(TIME_FORMAT).format(new Date());
            writer.write(timestamp + " - " + mensaje + "\n");
        } catch (IOException e) {
            System.err.println("Error al escribir en el log: " + e.getMessage());
        }
    }
}

