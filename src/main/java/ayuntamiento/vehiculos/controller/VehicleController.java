package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.common.PropertiesUtil;
import static ayuntamiento.vehiculos.controller.BaseController.refreshTable;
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
import ayuntamiento.vehiculos.model.Vehicle.VehicleType;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import javafx.collections.FXCollections;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.util.converter.LocalDateStringConverter;

/**
 * FXML Controller class
 *
 * @author Ramón Iglesias Granados
 * @since 2025-05-09
 * @version 1.5
 */
public class VehicleController extends BaseController implements Initializable {

    private final VehicleService vehicleS;

    private static final String ITV_RENT_DATE_FORMAT = PropertiesUtil.getProperty("ITV_RENT_DATE_FORMAT");
    private static final DateTimeFormatter dateformatterITV_Rent_LastCheck = DateTimeFormatter.ofPattern(ITV_RENT_DATE_FORMAT);
    private static final String INSURANCE_DATE_FORMAT = PropertiesUtil.getProperty("INSURANCE_DATE_FORMAT");
    private static final DateTimeFormatter dateformatterInsurance = DateTimeFormatter.ofPattern(INSURANCE_DATE_FORMAT);

    public VehicleController() {
        vehicleS = new VehicleService();
    }

    @FXML
    private TableView<Vehicle> vehicleTable;
    @FXML
    private TableColumn numplateColumn;
    @FXML
    private TableColumn vehicleColumn;
    @FXML
    private TableColumn destinationColumn;
    @FXML
    private TableColumn typeColumn;
    @FXML
    private TableColumn statusColumn;
    @FXML
    private TableColumn allocationColumn;
    @FXML
    private TableColumn kms_last_checkColumn;
    @FXML
    private TableColumn last_checkColumn;
    @FXML
    private TableColumn itv_rentColumn;
    @FXML
    private TableColumn insuranceColumn;

    @FXML
    private Label amount;

    @FXML
    private TextField numplateTF;
    @FXML
    private TextField vehicleTF;
    @FXML
    private TextField destinationTF;

    @FXML
    private ChoiceBox statusCB;
    @FXML
    private ChoiceBox typeCB;

    @FXML
    private TextField km_lastCheckTF;
    @FXML
    private DatePicker lastCheckDP;

    @FXML
    private DatePicker itv_rentDP;
    @FXML
    private DatePicker insuranceDP;


    @FXML
    private void add() {
        showActionDialog(0);
    }

    @FXML
    private void modify() {
        showActionDialog(1);
    }

    @FXML
    private void delete() {
        if (vehicleTable.getSelectionModel().getSelectedItem() == null) {
            error("Debe seleccionar un vehiculo de la tabla");
        } else {
            try {
                vehicleS.delete(vehicleTable.getSelectionModel().getSelectedItem());
                refreshTable(vehicleTable, vehicleS.findAll());
            } catch (Exception ex) {
                error(ex);
            }
        }
    }

    @FXML
    private void destinationTBChange() {
        destinationColumn.setVisible(!destinationColumn.isVisible());
        allocationColumn.setVisible(!allocationColumn.isVisible());
        destinationTF.setDisable(!destinationTF.isDisable());

        destinationColumn.setResizable(destinationColumn.isVisible());
        allocationColumn.setResizable(allocationColumn.isVisible());

        if (!destinationColumn.isVisible()) {
            destinationTF.setText("");
        }
    }

    @FXML
    private void lastCheckTBChange() {
        last_checkColumn.setVisible(!last_checkColumn.isVisible());
        kms_last_checkColumn.setVisible(!kms_last_checkColumn.isVisible());
        lastCheckDP.setDisable(!lastCheckDP.isDisable());
        km_lastCheckTF.setDisable(!km_lastCheckTF.isDisable());

        last_checkColumn.setResizable(last_checkColumn.isVisible());
        kms_last_checkColumn.setResizable(kms_last_checkColumn.isVisible());

        if (!last_checkColumn.isVisible()) {
            lastCheckDP.setValue(null);
            km_lastCheckTF.setText("");
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();

        numplateColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("numplate"));
        vehicleColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("vehicle"));
        destinationColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("destination"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, VehicleType>("type"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, VehicleStatus>("status"));
        allocationColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, String>("allocation"));
        kms_last_checkColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, Integer>("kms_last_check"));
        last_checkColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, LocalDate>("last_check"));
        itv_rentColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, LocalDate>("itv_rent"));
        insuranceColumn.setCellValueFactory(new PropertyValueFactory<Vehicle, LocalDate>("insurance"));

        vehicleTable.setPlaceholder(new Label("No existen vehículos"));

        // Filtro de titularidad
        typeCB.getItems().add("Todos");
        for (VehicleType type : VehicleType.values()) {
            typeCB.getItems().add(type.toString());
        }
        typeCB.getSelectionModel().selectFirst();
        typeCB.valueProperty().addListener((obs, oldType, newType) -> applyAllFilters());

        // Filtro de estado
        statusCB.getItems().add("Todos");
        for (VehicleStatus status : VehicleStatus.values()) {
            statusCB.getItems().add(status.toString());
        }
        statusCB.getSelectionModel().selectFirst();
        statusCB.valueProperty().addListener((obs, oldType, newType) -> applyAllFilters());

        // Filtro de DatePicker
        itv_rentDP.setShowWeekNumbers(false);
        itv_rentDP.setConverter(new LocalDateStringConverter(dateformatterITV_Rent_LastCheck, null));

        insuranceDP.setShowWeekNumbers(false);
        insuranceDP.setConverter(new LocalDateStringConverter(dateformatterInsurance, null));

        lastCheckDP.setShowWeekNumbers(false);
        lastCheckDP.setConverter(new LocalDateStringConverter(dateformatterITV_Rent_LastCheck, null));

        km_lastCheckTF.setTextFormatter(new TextFormatter<>(change -> {
            String newText = change.getControlNewText();
            if (newText.matches("\\d*")) {
                return change;
            }
            return null;
        }));

        vehicleTable.setItems(FXCollections.observableList(vehicleS.findAll()));

        vehicleTable.setPlaceholder(new Label("No existen vehiculos"));
        amount.setText("Vehículos en Total: " + vehicleS.findAll().size());

    }

    public void showActionDialog(int mode) {
        if (mode == 1 && vehicleTable.getSelectionModel().getSelectedItem() == null) {
            error("Debe seleccionar un vehiculo de la tabla");
        } else {
            try {
                ActionVehicleController.showActionVehicle((Stage) father.getScene().getWindow(), vehicleTable.getSelectionModel().getSelectedItem());
                Vehicle vResult = ActionVehicleController.getvResult();
                if (vResult != null) {
                    if (mode == 0) {
                        anadir(ActionVehicleController.getvResult());
                        info("El Vehículo fue añadido correctamente", false);
                    } else if (mode == 1) {
                        modificar(ActionVehicleController.getvResult());
                        info("El Vehículo fue modificado correctamente", false);
                    }
                    refreshTable(vehicleTable, vehicleS.findAll());
                }
            } catch (Exception ex) {
                error(ex.getMessage());
            }
        }
    }

    public void anadir(Vehicle vehicle) {
        try {
            vehicleS.save(vehicle);
            refreshTable(vehicleTable, vehicleS.findAll());
        } catch (Exception ex) {
            error(ex);
        }
    }

    public void modificar(Vehicle vehicle) {
        try {
            vehicleS.modify(vehicle);
            refreshTable(vehicleTable, vehicleS.findAll());
        } catch (Exception ex) {
            error(ex);
        }
    }

    @FXML
    private void applyAllFilters() {
        String vehicleText = vehicleTF.getText() != null ? vehicleTF.getText().toLowerCase().trim() : "";
        String plateText = numplateTF.getText() != null ? numplateTF.getText().toLowerCase().trim() : "";
        String destinationText = destinationTF.getText() != null ? destinationTF.getText().toLowerCase().trim() : "";

        String selectedType = typeCB.getValue().toString();
        String selectedStatus = statusCB.getValue().toString();

        Integer kms = km_lastCheckTF.getText().isBlank() || km_lastCheckTF.getText() == null ? null : Integer.valueOf(km_lastCheckTF.getText().trim());
        LocalDate selectedLastCheckDate = lastCheckDP.getValue();

        LocalDate selectedItvDate = itv_rentDP.getValue();
        LocalDate selectedInsuranceDate = insuranceDP.getValue();

        List<Vehicle> filtered = vehicleS.findAll().stream()
                .filter(v
                        -> (vehicleText.isEmpty() || (v.getVehicle() != null && v.getVehicle().toLowerCase().contains(vehicleText)))
                && (plateText.isEmpty() || (v.getNumplate() != null && v.getNumplate().toLowerCase().contains(plateText)))
                && (destinationText.isEmpty() || (v.getDestination() != null && v.getDestination().toLowerCase().contains(destinationText)))
                && (selectedType.equals("Todos") || (v.getType() != null && v.getType().toString().equalsIgnoreCase(selectedType)))
                && (selectedStatus.equals("Todos") || (v.getStatus() != null && v.getStatus().toString().equalsIgnoreCase(selectedStatus)))
                && (kms == null || (v.getKms_last_check() != null && v.getKms_last_check() <= kms))
                && (selectedLastCheckDate == null || (v.getLast_CheckDate() != null && v.getLast_CheckDate().isBefore(selectedLastCheckDate)))
                && (selectedItvDate == null || (v.getItv_RentDate() != null && v.getItv_RentDate().isBefore(selectedItvDate)))
                && (selectedInsuranceDate == null || (v.getInsuranceDate() != null && v.getInsuranceDate().isBefore(selectedInsuranceDate)))
                )
                .collect(Collectors.toList());

        refreshTable(vehicleTable, filtered);
    }

}
