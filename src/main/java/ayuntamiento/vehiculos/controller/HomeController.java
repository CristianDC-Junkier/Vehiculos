
package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.app.App;
import ayuntamiento.vehiculos.service.NotificationService;
import ayuntamiento.vehiculos.service.UserService;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

/**
 * FXML Controller class
 *
 * @author Cristian
 */
public class HomeController extends BaseController implements Initializable {

    
    @FXML
    private StackPane notificationsAlert;
    @FXML
    private Label notificationsCount;
    @FXML
    private Label welcomeLabel;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();
        setNotifications();
        welcomeLabel.setText("¡ Bienvenido a la aplicación, " + UserService.getUsuarioLog().getUsername() + " !");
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
    
    private void setNotifications(){
        NotificationService notificationS = new NotificationService();
        notificationS.rechargeNotifications();
        int n = notificationS.getNumberOfNotifications();
        
        if(n > 0){
            notificationsCount.setText(String.valueOf(n));
            notificationsAlert.setVisible(true);
        }
    }
    
}
