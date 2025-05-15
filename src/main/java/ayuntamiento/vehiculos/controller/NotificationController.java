
package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.model.Notification;
import ayuntamiento.vehiculos.model.Vehicle;
import ayuntamiento.vehiculos.service.NotificationService;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author Ramón Iglesias
 */
public class NotificationController extends BaseController implements Initializable {

    NotificationService notificaciones = new NotificationService();
    
    @FXML
    private TableView notifiacationTable;
    @FXML
    private TableColumn typeColumn;
    @FXML
    private TableColumn monthsColumn;
    @FXML
    private TableColumn numplateColumn;
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();
        
        typeColumn.setCellValueFactory(new PropertyValueFactory<Notification, String>("tipo"));
        monthsColumn.setCellValueFactory(new PropertyValueFactory<Notification, String>("meses"));
        numplateColumn.setCellValueFactory(new PropertyValueFactory<Notification, String>("matricula"));
                
        for(Notification notification:notificaciones.generate()){
            notifiacationTable.getItems().add(notification);
        }
        
        notifiacationTable.setPlaceholder(new Label("Lista vacia"));
    }    
    
}
