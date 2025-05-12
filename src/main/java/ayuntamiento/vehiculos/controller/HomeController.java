
package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.app.App;
import ayuntamiento.vehiculos.service.UserService;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

/**
 * FXML Controller class
 *
 * @author Cristian
 */
public class HomeController implements Initializable {

    @FXML
    private Label users;
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        if(UserService.getUsuarioLog().getTipo().ordinal() == 1){
            users.setVisible(true);
            users.setFocusTraversable(true);
        }
    }
    
    @FXML
    private void userspanel() throws IOException {
        App.setRoot("user");
    }
    @FXML
    private void vehiclespanel() throws IOException {
        App.setRoot("vehicle");
    }
    @FXML
    private void notificationspanel() throws IOException {
        App.setRoot("user");
    }
    @FXML
    private void stadisticspanel() throws IOException {
        App.setRoot("stadistics");
    }
    @FXML
    private void pdfspanel() throws IOException {
        App.setRoot("user");
    }
    @FXML
    private void privacity() throws IOException {
        App.setRoot("user");
    }
    @FXML
    private void exit() throws IOException {
        UserService.setUsuarioLog(null);
        App.setRoot("login");
    }
    
    
    
}
