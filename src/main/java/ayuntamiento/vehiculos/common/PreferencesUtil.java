package ayuntamiento.vehiculos.common;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 *
 * @author Cristian
 */
public class PreferencesUtil {

    private static final String PREF_PATH = PropertiesUtil.getProperty("PREF_PATH");
    private static final String PREFERENCES_FILE = "preferences.json";

    private static Preferences preferences;

    static {
        try {
            String path = new File(".").getCanonicalPath() + PREF_PATH;
            Files.createDirectories(Paths.get(path));

            loadPreferences();
        } catch (IOException e) {
            System.err.println("Error al inicializar las preferencias: " + e.getMessage());
        }
    }

    public static String getRemember() {
        return preferences.getRemember();
    }

    public static void setRemember(String user) {
        preferences.setRemember(user);;
        savePreferences();
    }

    private static void loadPreferences() {

        ObjectMapper mapper = new ObjectMapper();
        try {
            String fullPath = new File(".").getCanonicalPath() + PREF_PATH + File.separator + PREFERENCES_FILE;
            File file = new File(fullPath);

            if (file.exists()) {
                preferences = mapper.readValue(file, Preferences.class);
            } else {
                // Ponemos todo en vacio por si no esta creado
                preferences = new Preferences();
                savePreferences();
            }
        } catch (IOException e) {
            System.err.println("No se pudo cargar las preferencias: " + e.getMessage());
        }
    }

    private static void savePreferences() {
        ObjectMapper mapper = new ObjectMapper();
        try {
            String fullPath = new File(".").getCanonicalPath() + PREF_PATH + File.separator + PREFERENCES_FILE;
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(fullPath), preferences);
        } catch (IOException e) {
            System.err.println("No se pudo guardar las preferencias: " + e.getMessage());
        }
    }

}
