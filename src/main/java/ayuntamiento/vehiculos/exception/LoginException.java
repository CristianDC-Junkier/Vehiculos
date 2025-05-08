
package ayuntamiento.vehiculos.exception;

/**
 *
 * @author Cristian
 */
public class LoginException extends Exception {
     private int errorCode;

    // Constructor que recibe un mensaje y un código de error
    public LoginException(String message, int errorCode) {
        super(message);  
        this.errorCode = errorCode;
    }

    // Método para obtener el código de error
    public int getErrorCode() {
        return errorCode;
    }
}
