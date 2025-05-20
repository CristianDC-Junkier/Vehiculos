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
 * @author Cristian Delgado Cruz
 * @version 1.0
 * @since 2025-05-09
 */
public class LoggerUtil {

    private static final String LOG_PATH = System.getenv("APPDATA") + File.separator + PropertiesUtil.getProperty("LOG_PATH");
    private static final String DATE_FORMAT = PropertiesUtil.getProperty("DATE_FORMAT");
    private static final String TIME_FORMAT = PropertiesUtil.getProperty("TIME_FORMAT");

    private static final int MAX_LOGS = Integer.parseInt(PropertiesUtil.getProperty("MAX_LOGS"));
    private static String FULLPATH;
    private static int CONNECTIONCOUNT = 1;

    static {
        try {
            Files.createDirectories(Paths.get(LOG_PATH));  // Crear directorio si no existe

            // Obtener fecha actual
            String fechaHoy = new SimpleDateFormat(DATE_FORMAT).format(new Date());
            // Archivo de log con fecha
            FULLPATH = LOG_PATH + File.separator + "log_" + fechaHoy + ".txt";

            // Limpiar logs antiguos
            clearOldLogs();

        } catch (IOException e) {
            System.err.println("Error al inicializar el log: " + e.getMessage());
        }
    }

    /**
     * Inicializa o carga el log de hoy
     *
     */
    public static void iniLog() {
        try {
            File logFile = new File(FULLPATH);
            String fechaActual = new SimpleDateFormat(DATE_FORMAT).format(new Date());
            String horaActual = new SimpleDateFormat(TIME_FORMAT).format(new Date());
            
            if (!logFile.exists()) {
                // Si el log no existe, crearlo y agregar "Conexión 1"
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFile, true))) {

                    writer.write("Log (" + CONNECTIONCOUNT + ") - Fecha: " + fechaActual + " Hora: " + horaActual + "\n");
                    writer.write("--------------------------\n");
                }
            } else {
                // Si el log ya existe, contar conexiones previas
                List<String> lineas = Files.readAllLines(logFile.toPath());
                for (String linea : lineas) {
                    if (linea.startsWith("Log (" + CONNECTIONCOUNT + ")")) {
                        CONNECTIONCOUNT++;
                    }
                }
                // Agregar nueva conexión
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFile, true))) {
                    writer.write("Log (" + CONNECTIONCOUNT + ") - Fecha: " + fechaActual + " Hora: " + horaActual + "\n");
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
        File logDir = new File(LOG_PATH);
        File[] archivos = logDir.listFiles((dir, name) -> name.startsWith("log_") && name.endsWith(".txt"));
        if (archivos != null && archivos.length > MAX_LOGS) {
            // Ordenar archivos por fecha (más antiguos primero)
            Arrays.sort(archivos, Comparator.comparingLong(File::lastModified));
            archivos[0].delete();
        }
    }

    /**
     * Escribe un mensaje en el archivo de log cuando
     * aun no se inicio sesión
     *
     * @param mensaje mensaje que se escribe en el log 
     */
    public static void log(String mensaje) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FULLPATH, true))) {
            String timestamp = new SimpleDateFormat(TIME_FORMAT).format(new Date());
            writer.write("Not Login - " + timestamp + " - " + mensaje + "\n");
        } catch (IOException e) {
            System.err.println("Error al escribir en el log: " + e.getMessage());
        }
    }
    /**
     * Escribe un mensaje en el archivo de log cuando
     * se inicio sesión
     *
     * @param mensaje mensaje que se escribe en el log 
     * @param user el usuario que esta conectado
     * 
     */
    public static void log(String mensaje, User user) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FULLPATH, true))) {
            String timestamp = new SimpleDateFormat(TIME_FORMAT).format(new Date());
            writer.write("User: " + user.getUsername() + " with Type: " + user.getType().name() + " - "  + timestamp + " - " + mensaje + "\n");
        } catch (IOException e) {
            System.err.println("Error al escribir en el log: " + e.getMessage());
        }
    }
}
