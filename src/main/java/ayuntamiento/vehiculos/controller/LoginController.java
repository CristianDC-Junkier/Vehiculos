package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.common.LoggerUtil;
import ayuntamiento.vehiculos.exception.LoginException;
import ayuntamiento.vehiculos.model.User;
import ayuntamiento.vehiculos.service.UserService;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author Cristian
 */
public class LoginController implements Initializable {

    UserService usuarioS = new UserService();
    ;

    @FXML
    private TextField userField;
    @FXML
    private PasswordField passField;
    @FXML
    private Label errorlabel;

    @FXML
    public void login() {

        if (userField.getText().isBlank()) {
            errorlabel.setText("Introduce un usuario valido");
            userField.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        } else if (passField.getText().isBlank()) {
            errorlabel.setText("Introduce una contraseña valida");
            passField.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        } else {
            try {
                User userlog = usuarioS.findBycredentials(userField.getText(), passField.getText());
                LoggerUtil.iniLog(userlog);
                errorlabel.setText("Conectado");
            } catch (LoginException ex) {
                if (ex.getErrorCode() == 1000) {
                    userField.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
                } else if (ex.getErrorCode() == 2000) {
                    passField.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
                }
                userField.setText("");
                passField.setText("");
                errorlabel.setText(ex.getMessage());
            }
        }
    }

    @FXML
    public void userPressed() {
        userField.setStyle("");
    }

    @FXML
    public void passPressed() {
        passField.setStyle("");
    }

    @FXML
    public void privacidad() {
        //SIN HACER
        System.out.println("Términos de privacidad clickeados");
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }

}
