package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.exception.ControledException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import ayuntamiento.vehiculos.service.UserService;
import ayuntamiento.vehiculos.model.User;
import javafx.scene.control.PasswordField;

/**
 * Clase controladora que se encarga del funcionamiento de la pestaña del perfil
 * del usuario, no administrador, logeado.
 *
 * @author Cristian Delgado Cruz
 * @since 2025-05-19
 * @version 1.1
 */
public class ProfileController extends BaseController implements Initializable {

    UserService userS;

    @FXML
    private TextField nameProfile;
    @FXML
    private PasswordField passwordProfile;

    public ProfileController() {
        userS = new UserService();
    }

    /**
     * Metodo FXML que modifica el usuario que lo llama Controla que no se envie
     * un nombre o clave de un tamaño superior a 16 carácteres, ni tampoco
     * vacio, colocando el field en rojo si algo falla además comprueba que el
     * usuario esta de acuerdo antes de eliminarlo.
     */
    @FXML
    private void modify() {
        try {
            if (nameProfile.getText().isBlank()) {
                nameProfile.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
            } else if (passwordProfile.getText().isBlank()) {
                passwordProfile.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
            } else if (nameProfile.getText().length() > 16) {
                nameProfile.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
                throw new ControledException("El nombre no debe contener más de 16 carácteres", "ProfileController - modify");
            } else if (passwordProfile.getText().length() > 16) {
                passwordProfile.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
                throw new ControledException("La contraseña no debe contener más de 16 carácteres", "ProfileController - modify");
            } else {
                if (info("¿Está seguro de que quiere modificar su usuario?", true)
                        == InfoController.DialogResult.REJECT) {
                    reset();
                } else {
                    User u = new User(0, nameProfile.getText(),
                            passwordProfile.getText());
                    u.setId(UserService.getUsuarioLog().getId());

                    if (userS.modifyProfile(u) == null) {
                        throw new ControledException("El nombre de usuario ya existe", "ProfileController - modify");
                    } else {
                        reset();
                        info("Su usuario ha sido modificado", false);
                    }
                }
            }
        } catch (ControledException cE) {
            error(cE);
        } catch (Exception ex) {
            error(ex);
            reset();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();
        nameProfile.setText(UserService.getUsuarioLog().getUsername());
    }

    private void reset() {
        nameProfile.setText("");
        passwordProfile.setText("");
    }

}
