package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.app.App;
import ayuntamiento.vehiculos.service.UserService;
import java.io.IOException;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

/**
 *
 * @author Cristian
 */
public abstract class BaseController {

    @FXML
    private Node father;
    @FXML
    private Label users;

    public void error(String error) {
        Stage parentStage = (Stage) father.getScene().getWindow();
        ErrorController.showErrorDialog(parentStage, error);
    }

    public void showUserOption() {
        if (UserService.getUsuarioLog().getTipo().ordinal() == 1) {
            users.setVisible(true);
            users.setFocusTraversable(true);
        }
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

    @FXML
    public static <T> void Refresh(final TableView<T> table, final List<T> tableList) {
        //Wierd JavaFX bug 
        table.setItems(null);
        table.layout();
        table.setItems(FXCollections.observableList(tableList));
    }
}
