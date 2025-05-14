
package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.app.App;
import java.net.URL;
import java.util.ResourceBundle;
import java.io.IOException;

import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Label;

import ayuntamiento.vehiculos.service.VehicleService;
import ayuntamiento.vehiculos.model.Vehicle;

/**
 * FXML Controller class
 *
 * @author Ramón Iglesias
 */
public class VehicleController extends BaseController implements Initializable {

    VehicleService vehiculos = new VehicleService();
    
    @FXML
    private TableView<Vehicle> vehicleTable;
    @FXML
    private TableColumn idColumn;
    @FXML
    private TableColumn numplateColumn;
    @FXML
    private TableColumn brandColumn;
    @FXML
    private TableColumn modelColumn;
    
    /*public void selected(){
        Vehicle v = vehicleTable.getSelectionModel().getSelectedItem();
        System.out.println(v.getMatricula());
    }*/
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        idColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, Long>("id"));
        numplateColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("matricula"));
        brandColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("marca"));
        modelColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("modelo"));
        
        for(Vehicle vehicle:vehiculos.findAll()){
            vehicleTable.getItems().add(vehicle);
        }
        
        vehicleTable.setPlaceholder(new Label("Lista vacia"));
        
        
    }    
    
}
