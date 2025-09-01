package ayuntamiento.vehiculos.controller;

import static ayuntamiento.vehiculos.common.LoggerUtil.log;
import ayuntamiento.vehiculos.common.ManagerUtil;
import ayuntamiento.vehiculos.common.PreferencesUtil;
import ayuntamiento.vehiculos.common.SecurityUtil;
import ayuntamiento.vehiculos.exception.LoginException;
import ayuntamiento.vehiculos.model.Preferences;
import ayuntamiento.vehiculos.model.User;
import ayuntamiento.vehiculos.service.UserService;
import ayuntamiento.vehiculos.service.VehicleService;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.CheckBox;
import javafx.scene.image.ImageView;
import static javafx.scene.input.KeyCode.ENTER;
import javafx.scene.layout.StackPane;

/**
 * Clase que controla la creación el login de los usuarios y actua como vista
 * inicial
 *
 * @author Cristian Delgado Cruz
 * @since 2025-05-14
 * @version 1.2
 */
public class LoginController extends BaseController implements Initializable {

    UserService userS;

    @FXML
    private StackPane father;
    @FXML
    private TextField userField;
    @FXML
    private PasswordField passField;
    @FXML
    private Label errorlabel;
    @FXML
    private CheckBox rememberCheck;
    @FXML
    private ImageView backgroundIV;

    /**
     * Intenta crear al usuario, en caso de error se coloca un mensaje en la
     * parte inferior del login
     */
    @FXML
    private void login() {
        try {
            UserService.rechargeList();
            if (SecurityUtil.checkBadOrEmptyString(userField.getText())) {
                log("Error en el login, el usuario no es válido");
                wrongUser(1000, "El nombre no debe estar vacía ni contener los siguientes carácteres: <--> , <;>, <'>, <\">, </*>, <*/>");
            } else if (SecurityUtil.checkBadOrEmptyString(passField.getText())) {
                log("Error en el login, la contraseña no es válida");
                wrongUser(2000, "La contaseña no debe estar vacía ni contener los siguientes carácteres: <--> , <;>, <'>, <\">, </*>, <*/>");
            } else {
                try {
                    User userlog = userS.findByCredentials(userField.getText(), passField.getText());
                    rememberUser(userlog);
                    setVehicles();
                    ManagerUtil.moveTo("home");
                } catch (SQLException sqlE) {
                    error(new Exception(sqlE));
                }

            }
        } catch (LoginException lE) {
            wrongUser(lE.getErrorCode(), lE.getMessage());
        } catch (Exception ex) {
            error(ex);
        }

    }

    @FXML
    private void userPressed() {
        userField.setStyle("");
    }

    @FXML
    private void passPressed() {
        passField.setStyle("");
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        backgroundIV.fitWidthProperty().bind(father.widthProperty());
        backgroundIV.fitHeightProperty().bind(father.heightProperty());

        userS = new UserService();
        String username = PreferencesUtil.getPreferences().getRemember();

        if (username != null) {
            rememberCheck.setSelected(true);
            userField.setText(username);
        }
        
        father.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case ENTER ->
                    login();
            }
        });
    }

    /**
     * Recarga por primera vez los vehiculos
     */
    private void setVehicles() throws SQLException {
        VehicleService vS = new VehicleService();
        if (vS.findAll() == null) {
            vS.rechargeList();
        }

    }

    public void wrongUser(int error, String msg) {
        if (error == 1000) {
            log("Error en el login, " + msg);
            userField.setStyle(errorStyle);
        } else if (error == 2000) {
            log("Error en el login, " + msg);
            passField.setStyle(errorStyle);
        }
        userField.setText("");
        passField.setText("");
        errorlabel.setText(msg);
    }

    private void rememberUser(User userlog) {
        Preferences pref = new Preferences();

        if (rememberCheck.isSelected()) {
            pref.setRemember(userlog.getUsername());
        }

        PreferencesUtil.setPreferences(pref);
    }
}
