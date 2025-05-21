
package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.common.PropertiesUtil;
import java.net.URL;
import java.util.ResourceBundle;
import java.time.LocalDate;

import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import ayuntamiento.vehiculos.service.VehicleService;
import ayuntamiento.vehiculos.model.Vehicle;
import ayuntamiento.vehiculos.model.Vehicle.VehicleStatus;
import java.time.format.DateTimeFormatter;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.util.converter.LocalDateStringConverter;



/**
 * FXML Controller class
 *
 * @author Ramón Iglesias
 */
public class VehicleController extends BaseController implements Initializable {

    VehicleService vehicles = new VehicleService();
    
    private static final String ITV_RENT_DATE_FORMAT = PropertiesUtil.getProperty("ITV_RENT_DATE_FORMAT");
    private static final DateTimeFormatter dateformatterITV_Rent = DateTimeFormatter.ofPattern(ITV_RENT_DATE_FORMAT);
    private static final String INSURANCE_DATE_FORMAT = PropertiesUtil.getProperty("INSURANCE_DATE_FORMAT");
    private static final DateTimeFormatter dateformatterInsurance = DateTimeFormatter.ofPattern(INSURANCE_DATE_FORMAT);
    
    @FXML private TableView<Vehicle> vehicleTable;
    @FXML private TableColumn idColumn;
    @FXML private TableColumn numplateColumn;
    @FXML private TableColumn brandColumn;
    @FXML private TableColumn modelColumn;
    @FXML private TableColumn typeColumn;
    @FXML private TableColumn itv_rentColumn;
    @FXML private TableColumn insuranceColumn;
    
    @FXML private Label amount;
    @FXML private TextField brand;
    @FXML private TextField numplate;
    @FXML private ChoiceBox type;
    
    @FXML private DatePicker itv_rent;
    @FXML private DatePicker insurance;

    
    @FXML
    private void expand(){
        
    }
    @FXML
    private void itv_rentChange(){
        
    }
    @FXML
    private void insuranceChange(){
        
    }
    @FXML
    private void nameplateChange(){
        
    }
    @FXML
    private void brandChange(){
        
    }
    @FXML
    private void add(){
        showActionDialog("Add");
    }
    @FXML
    private void modify(){
        showActionDialog("Mod");
    }
    @FXML
    private void delete(){
        if (vehicleTable.getSelectionModel().getSelectedItem() == null){
            error("Debe seleccionar un vehiculo de la tabla");
        } else {
            vehicles.delete(vehicleTable.getSelectionModel().getSelectedItem());
            refreshTable(vehicleTable, vehicles.findAll());
        }
    }
    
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
        itv_rentColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, LocalDate>("itv_rent"));
        insuranceColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, LocalDate>("insurance"));
        
        vehicleTable.setPlaceholder(new Label("No existen vehículos"));
        
        // Filtro de tipo
        type.getItems().addAll("Todos", "Propio", "Alquilado", "Prestado");
        type.getSelectionModel().selectFirst();
        type.valueProperty().addListener((obs, oldType, newType) -> typeFilter());
        
        // Filtro de DatePicker
        itv_rent.setShowWeekNumbers(false);
        itv_rent.setConverter(new LocalDateStringConverter(dateformatterITV_Rent, null));

        insurance.setShowWeekNumbers(false);
        insurance.setConverter(new LocalDateStringConverter(dateformatterInsurance, null));
        
        //addButton.setOnAction(event -> showActionDialog("Add"));
        //modifyButton.setOnAction(event -> showActionDialog("Mod"));
        
        for(Vehicle vehicle:vehicles.findAll()){
            vehicleTable.getItems().add(vehicle);
        }
        
        vehicleTable.setPlaceholder(new Label("Lista vacia")); 
    }      
    
    private void typeFilter() {
        String selectedType = (String) type.getValue();
    }
}
