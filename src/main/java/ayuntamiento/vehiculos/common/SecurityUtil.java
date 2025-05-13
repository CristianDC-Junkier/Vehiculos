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
}
