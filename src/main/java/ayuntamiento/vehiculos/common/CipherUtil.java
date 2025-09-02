package ayuntamiento.vehiculos.common;

import static ayuntamiento.vehiculos.common.LoggerUtil.log;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

/**
 * Clase estatica que controla la 
 * encriptación de los datos
 * 
 * @author Cristian Delgado Cruz
 * @since 2025-09-02
 * @version 1.0
 */
public class CipherUtil {

    private static final String AES_KEY = PropertiesUtil.getProperty("CIPHER_PASS");

    public static String encrypt(String data){
        try {
            SecretKeySpec key = new SecretKeySpec(AES_KEY.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] encrypted = cipher.doFinal(data.getBytes("UTF-8"));
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            log("Error encriptando el dato: " + data);
            return null;
        }
    }

    public static String decrypt(String encryptedData){
        try {
            SecretKeySpec key = new SecretKeySpec(AES_KEY.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] decoded = Base64.getDecoder().decode(encryptedData);
            byte[] decrypted = cipher.doFinal(decoded);
            return new String(decrypted, "UTF-8");
        } catch (Exception ex) {
            log("Error desencriptando el dato: " + encryptedData);
            return null;
        }
    }
}
