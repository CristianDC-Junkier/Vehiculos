package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.common.LoggerUtil;
import ayuntamiento.vehiculos.common.PropertiesUtil;
import ayuntamiento.vehiculos.common.SecurityUtil;
import ayuntamiento.vehiculos.model.Vehicle;
import ayuntamiento.vehiculos.model.Vehicle.VehicleStatus;
import ayuntamiento.vehiculos.model.Vehicle.VehicleType;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

/**
 * SIN HACER
 *
 * @author Ramón Iglesias Granados
 * @since 2025-05-14
 * @version 1.2
 */
public class ActionVehicleController implements Initializable {

    private static Vehicle vSelected;
    private static Vehicle vResult;

    public static Vehicle getvResult() {
        return vResult;
    }
    private Stage dialogStage;

    @FXML
    private Label titleLabel;
    @FXML
    private TextField destinationTF;
    @FXML
    private TextField numplateTF;
    @FXML
    private TextField vehicleTF;
    @FXML
    private TextField allocationTF;
    @FXML
    private ChoiceBox<VehicleType> typeCB;
    @FXML
    private ChoiceBox<VehicleStatus> statusCB;
    @FXML
    private DatePicker itvrentDP;
    @FXML
    private DatePicker insuranceDP;
    @FXML
    private TextField km_lastCheckTF;
    @FXML
    private DatePicker lastCheckDP;
    @FXML
    private ImageView imageITVRent;
    @FXML
    private Button actionButton;

    private static int typeAction;

    private static final String ITV_RENT_DATE_FORMAT = PropertiesUtil.getProperty("ITV_RENT_DATE_FORMAT");
    private static final DateTimeFormatter dateformatterITV_Rent_LastCheck = DateTimeFormatter.ofPattern(ITV_RENT_DATE_FORMAT);
    private static final String INSURANCE_DATE_FORMAT = PropertiesUtil.getProperty("INSURANCE_DATE_FORMAT");
    private static final DateTimeFormatter dateformatterInsurance = DateTimeFormatter.ofPattern(INSURANCE_DATE_FORMAT);

    private void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    private Stage getDialogStage() {
        return dialogStage;
    }

    public static void showActionVehicle(Stage parent, Vehicle selected, int type) throws Exception {
        try {
            typeAction = type;
            vResult = null;
            vSelected = selected;

            FXMLLoader loader = new FXMLLoader(ActionVehicleController.class.getResource("/ayuntamiento/vehiculos/view/actionvehicle.fxml"));
            StackPane page = loader.load();
            ActionVehicleController controller = loader.getController();

            controller.setDialogStage(new Stage());
            controller.getDialogStage().initModality(javafx.stage.Modality.APPLICATION_MODAL);
            controller.getDialogStage().initOwner(parent);
            controller.getDialogStage().getIcons().add(new Image(ErrorController.class.getResourceAsStream("/ayuntamiento/vehiculos/icons/icon-ayunt.png")));

            if (typeAction == 0) {
                controller.getDialogStage().setTitle("Vehiculos - Añadir Vehículo");
            } else {
                controller.getDialogStage().setTitle("Vehiculos - Modificar Vehículo");
            }

            // Establecer la escena y mostrar el diálogo
            Scene scene = new Scene(page, 700, 600);
            controller.getDialogStage().setScene(scene);
            controller.getDialogStage().showAndWait();

        } catch (Exception e) {
            LoggerUtil.log("Error al cargar el diálogo de acción: " + e.getMessage());
            throw new Exception("Error al cargar el diálogo para añadir o modificar vehículos");
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        statusCB.getItems().setAll(VehicleStatus.values());
        statusCB.setValue(VehicleStatus.Buen_Estado);
        typeCB.getItems().setAll(VehicleType.values());
        typeCB.setValue(VehicleType.Propiedad);

        typeCB.valueProperty().addListener((obs, oldType, newType) -> changeType());

        if (typeAction == 0) {
            actionButton.setText("Añadir");
            titleLabel.setText("Añadir Vehiculo");
        } else {
            actionButton.setText("Modificar");
            titleLabel.setText("Modificar Vehiculo");
            populateFields();
        }

        km_lastCheckTF.setTextFormatter(new TextFormatter<>(change -> {
            String newText = change.getControlNewText();
            if (newText.matches("\\d*")) {
                return change;
            }
            return null;
        }));

    }

    @FXML
    private void extractVehicle() {

        if (!checkFields() && !checkDates()) {
            return;
        }

        vResult = new Vehicle();
        vResult.setDestination(destinationTF.getText().isBlank() ? null : destinationTF.getText());
        vResult.setNumplate(numplateTF.getText());
        vResult.setVehicle(vehicleTF.getText());
        vResult.setAllocation(allocationTF.getText().isBlank() ? null : allocationTF.getText());
        vResult.setType(typeCB.getValue().ordinal());
        vResult.setStatus(statusCB.getValue().ordinal());

        vResult.setItv_RentDate(itvrentDP.getValue());
        vResult.setInsuranceDate(insuranceDP.getValue());
        vResult.setLast_CheckDate(lastCheckDP.getValue());

        vResult.setKms_last_check(km_lastCheckTF.getText().isBlank() ? null : Integer.valueOf(km_lastCheckTF.getText()));

        if (typeAction == 1) {
            vResult.setId(vSelected.getId());
        }

        dialogStage.close();
    }

    @FXML
    private void numplateChange() {
        numplateTF.setStyle("");
    }

    @FXML
    private void destinationChange() {
        destinationTF.setStyle("");
    }

    @FXML
    private void vehicleChange() {
        vehicleTF.setStyle("");
    }

    @FXML
    private void allocationChange() {
        allocationTF.setStyle("");
    }

    @FXML
    private void itvrentChange() {
        itvrentDP.setStyle("");
    }

    @FXML
    private void insuranceChange() {
        insuranceDP.setStyle("");
    }

    @FXML
    private void lastCheckChange() {
        lastCheckDP.setStyle("");
    }

    private void changeType() {
        if (typeCB.getValue() != VehicleType.Alquiler) {
            insuranceDP.setDisable(false);
            imageITVRent.setImage(new Image(getClass().getResource("/ayuntamiento/vehiculos/icons/car-itv.png").toExternalForm()));
        } else {
            insuranceDP.setDisable(true);
            imageITVRent.setImage(new Image(getClass().getResource("/ayuntamiento/vehiculos/icons/car-rent.png").toExternalForm()));
        }
    }

    private void populateFields() {
        destinationTF.setText(vSelected.getDestination());
        numplateTF.setText(vSelected.getNumplate());
        vehicleTF.setText(vSelected.getVehicle());
        allocationTF.setText(vSelected.getAllocation());
        typeCB.setValue(vSelected.getType());
        statusCB.setValue(vSelected.getStatus());
        itvrentDP.setValue(vSelected.getItv_RentDate());
        insuranceDP.setValue(vSelected.getInsuranceDate());
        km_lastCheckTF.setText(vSelected.getKms_last_check() != null ? String.valueOf(vSelected.getKms_last_check()) : "");
        lastCheckDP.setValue(vSelected.getLast_CheckDate());

    }

    private boolean checkFields() {
        boolean correct = true;
        String errorStyle = "-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);";

        if (SecurityUtil.checkBadString(destinationTF.getText())) {
            destinationTF.setStyle(errorStyle);
            correct = false;
        } else if (SecurityUtil.checkBadOrEmptyString(numplateTF.getText())) {
            numplateTF.setStyle(errorStyle);
            correct = false;
        } else if (SecurityUtil.checkBadOrEmptyString(vehicleTF.getText())) {
            vehicleTF.setStyle(errorStyle);
            correct = false;
        } else if (SecurityUtil.checkBadString(allocationTF.getText())) {
            allocationTF.setStyle(errorStyle);
            correct = false;
        }

        return correct;
    }

    private boolean checkDates() {
        boolean correct = true;
        String errorStyle = "-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);";

        if (!isValidDateFormat(itvrentDP, dateformatterITV_Rent_LastCheck, errorStyle)) {
            correct = false;
        }

        if (!isValidDateFormat(insuranceDP, dateformatterInsurance, errorStyle)) {
            correct = false;
        }

        if (!isValidDateFormat(lastCheckDP, dateformatterITV_Rent_LastCheck, errorStyle)) {
            correct = false;
        }

        return correct;
    }

    private boolean isValidDateFormat(DatePicker datePicker, DateTimeFormatter formatter, String errorStyle) {
        try {
            if (datePicker.getValue() != null) {
                formatter.format(datePicker.getValue());
            }
            return true;
        } catch (DateTimeException e) {
            datePicker.setStyle(errorStyle);
            return false;
        }
    }

}
