package ayuntamiento.vehiculos.common;

import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author Cristian
 */
public class SecurityUtil {

    public static String hashPassword(String passwordFlat) {
        return BCrypt.hashpw(passwordFlat, BCrypt.gensalt());
    }

    public static boolean verifyPassword(String passwordFlat, String hash) {
        return BCrypt.checkpw(passwordFlat, hash);
    }

    public static boolean checkString(String string) {
        boolean ret = false;
        if (string != null) {

            String lowered = string.toLowerCase();

            // Lista de caracteres sospechosos
            String[] dangerousPatterns = {
                "select ", "insert ", "update ", "delete ",
                "drop ", "alter ", "create ", "--", ";", "'",
                "\"", "/*", "*/", "xp_", "exec", "union "
            };

            for (String pattern : dangerousPatterns) {
                if (lowered.contains(pattern)) {
                    ret = false;
                    break;
                }
            }
        }

        return ret;
    }

}
