
package ayuntamiento.vehiculos.controller;

import java.net.URL;
import java.util.ResourceBundle;
import java.time.LocalDate;

import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Label;

import ayuntamiento.vehiculos.service.VehicleService;
import ayuntamiento.vehiculos.model.Vehicle;
import javafx.scene.Node;
import javafx.stage.Stage;


/**
 * FXML Controller class
 *
 * @author Ramón Iglesias
 */
public class VehicleController extends BaseController implements Initializable {

    VehicleService vehiculos = new VehicleService();
    //ActionVehicleController add = new ActionVehicleController();
    
    @FXML private TableView<Vehicle> vehicleTable;
    @FXML private TableColumn idColumn;
    @FXML private TableColumn numplateColumn;
    @FXML private TableColumn brandColumn;
    @FXML private TableColumn propertyColumn;
    @FXML private TableColumn itvColumn;
    @FXML private Node father;
    
    public void showAddDialog(){
        ActionVehicleController.showAddVehicle((Stage) father.getScene().getWindow());
        anadir(ActionVehicleController.getResult());
    }
    
    public void anadir(Vehicle vehicle){
        vehiculos.save(vehicle);
        Refresh(vehicleTable, vehiculos.findAll());
    }
    
     /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();
        
        idColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, Long>("id"));
        numplateColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("matricula"));
        brandColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("marca"));
        propertyColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("modelo"));
        itvColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, LocalDate>("itv"));
        
        for(Vehicle vehicle:vehiculos.findAll()){
            vehicleTable.getItems().add(vehicle);
        }
        
        vehicleTable.setPlaceholder(new Label("Lista vacia"));
        
        
    }    
    
}
