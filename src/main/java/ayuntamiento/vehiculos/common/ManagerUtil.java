package ayuntamiento.vehiculos.common;

import ayuntamiento.vehiculos.app.App;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author Ramón Iglesias
 * @since 2025-05-21
 * @version 1.0
 */
public class ManagerUtil {

    private static String CURRENT;
    private static String PREVIOUS;

    private static final Map<String, Map<String, Object>> PAGE_INFO = new HashMap<>() {
        {
            put("login", Map.of("title", "Login", "width", 1000, "height", 800));
            put("home", Map.of("title", "Inicio", "width", 1200, "height", 800));
            put("stadistics", Map.of("title", "Estadísticas", "width", 1200, "height", 800));
            put("vehicle", Map.of("title", "Gestión de Vehículos", "width", 1200, "height", 800));
            put("pdf", Map.of("title", "Generador de PDFs", "width", 1200, "height", 800));
            put("notification", Map.of("title", "Gestión de Notificaciones", "width", 1200, "height", 800));
            put("user", Map.of("title", "Gestión de Usuarios", "width", 1200, "height", 800));
            put("profile", Map.of("title", "Mi Perfil", "width", 1200, "height", 800));
            put("service_terms", Map.of("title", "Terminos de Servicio", "width", 1200, "height", 800));
        }
    };

    private static final Set<String> RESET_TO_HOME = Set.of("user", "profile", "service_terms");

    static {
        CURRENT = "login";
        PREVIOUS = "login";
    }

    public static void moveTo(String fxml) throws IOException {
        PREVIOUS = CURRENT;
        CURRENT = fxml;
        
        Map<String, Object> page = PAGE_INFO.get(fxml);
        App.setRoot(fxml, (String) page.get("title"));
        App.setDim((int)page.get("width"), (int) page.get("height"));
    }

    public static void goBack() throws IOException {
        String temp = CURRENT;
        CURRENT = PREVIOUS;

        Map<String, Object> page = PAGE_INFO.get(PREVIOUS);
        App.setRoot(PREVIOUS, (String) page.get("tittle"));
        App.setDim((int)page.get("width"), (int) page.get("height"));

        if (RESET_TO_HOME.contains(temp)) {
            PREVIOUS = "home";
        }
    }

    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
