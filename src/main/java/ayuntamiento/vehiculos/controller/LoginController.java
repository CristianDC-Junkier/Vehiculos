package ayuntamiento.vehiculos.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Cristian
 */
public class LoginController implements Initializable {

    @FXML
    private TextField userField;
    @FXML
    private PasswordField passField;

    @FXML
    public void login() {
        
    }
    @FXML
    public void privacidad() {
        System.out.println("Términos de privacidad clickeados");
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

}
