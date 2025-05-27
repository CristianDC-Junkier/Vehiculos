package ayuntamiento.vehiculos.common;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Clase que Controla la transformación de las contraseñas en hash
 * y además la comprobaciones de strings
 * 
 * @author Cristian Delgado Cruz
 * @since 2025-05-13
 * @version 1.1
 */
public class SecurityUtil {

    /**
    * Crea el hash de la contraseña pasada por parametro
    * 
    * @param passwordFlat contraseña plana
    * @return hash de la contraseña
    */
    public static String hashPassword(String passwordFlat) {
        return BCrypt.hashpw(passwordFlat, BCrypt.gensalt());
    }

    /**
    * Cromprueba si un hash corresponde a una contraseña
    * 
    * @param passwordFlat contraseña plana
    * @param hash el hash original guardado en la BD
    * @return la verificación de que es correcto o no
    */
    public static boolean verifyPassword(String passwordFlat, String hash) {
        return BCrypt.checkpw(passwordFlat, hash);
    }

    /**
    * Cromprueba si una contraseña es maliciosa o esta vacía
    * 
    * @param pass contraseña introducida
    * @return la verificación de que no es segura o si
    */
    public static boolean checkBadOrEmptyString(String pass) {
        boolean check = false;
        if (checkBadString(pass) || pass.isBlank()) {
           check = true;
        }

        return check;
    }
    
    /**
    * Cromprueba si una contraseña es maliciosa
    * 
    * @param pass contraseña introducida
    * @return la verificación de que no es segura o si
    */
    public static boolean checkBadString(String pass) {
        boolean check = false;
        if (pass == null ) {
           check = true;
        }else{
             String lowered = pass.toLowerCase();

            /* Lista de caracteres sospechosos */
            String[] dangerousPatterns = {
                "select ", "insert ", "update ", "delete ",
                "drop ", "alter ", "create ", "--", ";", "'",
                "\"", "/*", "*/", "xp_", "exec", "union "
            };

            for (String pattern : dangerousPatterns) {
                if (lowered.contains(pattern)) {
                    check = true;
                    break;
                }
            }
        }

        return check;
    }

}
