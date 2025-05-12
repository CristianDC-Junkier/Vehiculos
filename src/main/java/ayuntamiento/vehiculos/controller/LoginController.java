package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.app.App;
import ayuntamiento.vehiculos.common.LoggerUtil;
import ayuntamiento.vehiculos.common.PreferencesUtil;
import ayuntamiento.vehiculos.exception.LoginException;
import ayuntamiento.vehiculos.model.User;
import ayuntamiento.vehiculos.service.UserService;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.CheckBox;

/**
 * FXML Controller class
 *
 * @author Cristian
 */
public class LoginController implements Initializable {

    UserService usuarioS = new UserService();

    @FXML
    private TextField userField;
    @FXML
    private PasswordField passField;
    @FXML
    private Label errorlabel;
    @FXML
    private CheckBox rememberCheck;

    @FXML
    public void login() {

        if (!blankAlert()) {
            try {
                User userlog = usuarioS.findBycredentials(userField.getText(), passField.getText());
                LoggerUtil.iniLog(userlog);
                rememberUser(userlog);
                App.setRoot("home");
            } catch (LoginException ex) {
                wrongUser(ex.getErrorCode(), ex.getMessage());
            } catch (IOException ex) {
                System.out.println("Fallo al entrar en home " + ex.getMessage());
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
    public void privacity() {
        //SIN HACER
        System.out.println("Términos de privacidad clickeados");
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        if (!PreferencesUtil.getRemember().equalsIgnoreCase("")) {
            rememberCheck.setSelected(true);
        }
        userField.setText(PreferencesUtil.getRemember());
    }

    public void wrongUser(int error, String msg) {
        if (error == 1000) {
            userField.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        } else if (error == 2000) {
            passField.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        }
        userField.setText("");
        passField.setText("");
        errorlabel.setText(msg);
    }

    public boolean blankAlert() {
        boolean alert = false;
        if (userField.getText().isBlank()) {
            errorlabel.setText("Introduce un usuario valido");
            userField.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
            alert = true;
        } else if (passField.getText().isBlank()) {
            errorlabel.setText("Introduce una contraseña valida");
            passField.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
            alert = true;
        }
        return alert;
    }

    public void rememberUser(User userlog) {
        if (rememberCheck.isSelected()) {
            PreferencesUtil.setRemember(userlog.getUsuario());
        } else {
            PreferencesUtil.setRemember("");
        }
    }

}
