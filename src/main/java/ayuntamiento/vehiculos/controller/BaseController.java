package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.app.App;
import ayuntamiento.vehiculos.service.UserService;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

/**
 *
 * @author Cristian
 */
public abstract class BaseController {

    @FXML
    private Node father;

    public void error(String error) {
        Stage parentStage = (Stage) father.getScene().getWindow();
        ErrorController.showErrorDialog(parentStage, error);
    }

    @FXML
    public void privacity() {
        //SIN HACER
        System.out.println("Términos de privacidad clickeados");
    }

    @FXML
    private void userspanel() throws IOException {
        App.setRoot("user", "Usuarios");
    }

    @FXML
    private void backpanel() throws IOException {
        App.setRoot("home", "Inicio");
    }

    @FXML
    private void exit() throws IOException {
        UserService.setUsuarioLog(null);
        App.setRoot("login", "Login");
    }
}
