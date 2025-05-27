package ayuntamiento.vehiculos.common;

import static ayuntamiento.vehiculos.common.LoggerUtil.log;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Clase que se encarga de controlar los datos
 * definidos en el archivo de propiedades en la 
 * configuración del proyecto
 *
 * @author Cristian Delgado Cruz
 * @since 2025-05-14
 * @version 1.0
 */
public class PropertiesUtil {

    private static final Properties properties = new Properties();

    static {
        try  {
            InputStream input = 
                    PropertiesUtil.class.getClassLoader().getResourceAsStream("ayuntamiento/vehiculos/config/app.properties");
            if (input == null) {
                throw new IOException("Archivo de propiedades "
                        + "\"ayuntamiento/vehiculos/config/app.properties\" "
                        + "no encontrado");
            } else {
                properties.load(input);
            }
        } catch (IOException ioE) {
           log("Error al inciar las propiedades: \n"
                    + ioE.getMessage() + "\n"
                    + ioE.getCause());
        }

    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

}
