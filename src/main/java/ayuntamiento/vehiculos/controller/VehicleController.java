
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
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import ayuntamiento.vehiculos.service.VehicleService;
import ayuntamiento.vehiculos.model.Vehicle;
import ayuntamiento.vehiculos.model.Vehicle.VehicleStatus;



/**
 * FXML Controller class
 *
 * @author Ramón Iglesias
 */
public class VehicleController extends BaseController implements Initializable {

    VehicleService vehicles = new VehicleService();
    
    @FXML private TableView<Vehicle> vehicleTable;
    @FXML private TableColumn idColumn;
    @FXML private TableColumn numplateColumn;
    @FXML private TableColumn brandColumn;
    @FXML private TableColumn modelColumn;
    @FXML private TableColumn typeColumn;
    @FXML private TableColumn itvColumn;
    @FXML private TableColumn insuranceColumn;
    @FXML private Button addButton;
    @FXML private Button modifyButton;
    @FXML private Node father;
    
    public void showActionDialog(String mode){
        ActionVehicleController.setMode(mode);
        if(mode == "Mod" && vehicleTable.getSelectionModel().getSelectedItem() == null){
            error("Debe seleccionar un vehiculo de la tabla");
        } else {
            ActionVehicleController.setSelected(vehicleTable.getSelectionModel().getSelectedItem());
            ActionVehicleController.showActionVehicle((Stage) father.getScene().getWindow());
        
            if (mode == "Add") anadir(ActionVehicleController.getResult());
            else if(mode == "Mod") modificar(ActionVehicleController.getResult());
        }
    }
    
    public void anadir(Vehicle vehicle){
        vehicles.save(vehicle);
        refreshTable(vehicleTable, vehicles.findAll());
    }
    
    public void modificar(Vehicle vehicle){
        vehicles.modify(vehicle);
        refreshTable(vehicleTable, vehicles.findAll());
    }
    
    public void eliminar(){
        if (vehicleTable.getSelectionModel().getSelectedItem() == null){
            error("Debe seleccionar un vehiculo de la tabla");
        } else {
            vehicles.delete(vehicleTable.getSelectionModel().getSelectedItem());
            refreshTable(vehicleTable, vehicles.findAll());
        }
        
    }
    
     /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();
        
        idColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, Long>("id"));
        numplateColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("nameplate"));
        brandColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("brand"));
        modelColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("model"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, VehicleStatus>("type"));
        itvColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, LocalDate>("itv"));
        insuranceColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, LocalDate>("insurance"));
        
        addButton.setOnAction(event -> showActionDialog("Add"));
        modifyButton.setOnAction(event -> showActionDialog("Mod"));
        
        for(Vehicle vehicle:vehicles.findAll()){
            vehicleTable.getItems().add(vehicle);
        }
        
        vehicleTable.setPlaceholder(new Label("Lista vacia"));
        
        
    }    
    
}
