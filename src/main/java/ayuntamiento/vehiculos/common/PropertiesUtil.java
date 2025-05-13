package ayuntamiento.vehiculos.common;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 *
 * @author Cristian
 */
public class PropertiesUtil {

    private static final Properties properties = new Properties();

    static {
        // Para cargar el archivo desde los recursos del JAR empaquetado
        try  {
            InputStream input = 
                    PropertiesUtil.class.getClassLoader().getResourceAsStream("ayuntamiento/vehiculos/config/app.properties");
            if (input == null) {
                System.err.println("Archivo de propiedades no encontrado.");
            } else {
                properties.load(input);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    // Método para obtener propiedades
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

}
