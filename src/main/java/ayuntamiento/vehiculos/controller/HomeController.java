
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
public class HomeController extends BaseController implements Initializable {

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();
    }
    
    @FXML
    private void userspanel() throws IOException {
        App.setRoot("user","Usuarios");
    }
    @FXML
    private void vehiclespanel() throws IOException {
        App.setRoot("vehicle","Vehículos");
    }
    @FXML
    private void notificationspanel() throws IOException {
        App.setRoot("notification","Notificaciones");
    }
    @FXML
    private void stadisticspanel() throws IOException {
        App.setRoot("stadistics","Estadísticas");
    }
    @FXML
    private void pdfspanel() throws IOException {
        App.setRoot("pdf","Generador de PDFs");
    }
    
    
}
