package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.common.LoggerUtil;
import ayuntamiento.vehiculos.common.SecurityUtil;
import ayuntamiento.vehiculos.model.Vehicle;
import ayuntamiento.vehiculos.model.Vehicle.VehicleStatus;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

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
    private TextField numplateTF;
    @FXML
    private TextField brandTF;
    @FXML
    private TextField modelTF;
    @FXML
    private DatePicker itvrentDP;
    @FXML
    private DatePicker insuranceDP;
    @FXML
    private ImageView imageITVRent;
    @FXML
    private Button actionButton;
    @FXML
    private ChoiceBox<VehicleStatus> typeCB;
    
    private void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    private Stage getDialogStage() {
        return dialogStage;
    }


    public static void showActionVehicle(Stage parent, Vehicle selected) throws Exception {
        try {
            vResult = null;
            vSelected = selected;

            FXMLLoader loader = new FXMLLoader(ActionVehicleController.class.getResource("/ayuntamiento/vehiculos/view/actionvehicle.fxml"));
            StackPane page = loader.load();
            ActionVehicleController controller = loader.getController();

            controller.setDialogStage(new Stage());
            controller.getDialogStage().setTitle("Error");
            controller.getDialogStage().initModality(javafx.stage.Modality.APPLICATION_MODAL);
            controller.getDialogStage().initOwner(parent);
            controller.getDialogStage().getIcons().add(new Image(ErrorController.class.getResourceAsStream("/ayuntamiento/vehiculos/icons/icon-ayunt.png")));

            if (selected == null) {
                controller.getDialogStage().setTitle("Vehiculos - Añadir Vehículo");
            } else {
                controller.getDialogStage().setTitle("Vehiculos - Modificar Vehículo");
            }

            // Establecer la escena y mostrar el diálogo
            Scene scene = new Scene(page, 625, 525);
            controller.getDialogStage().setScene(scene);
            controller.getDialogStage().showAndWait(); 

        } catch (Exception e) {
            LoggerUtil.log("Error al cargar el diálogo de acción: " + e.getMessage());
            throw new Exception("Error al cargar el diálogo para añadir o modificar vehículos");
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        typeCB.getItems().setAll(VehicleStatus.values());
        typeCB.valueProperty().addListener((obs, oldType, newType) -> changeType());

        if (vSelected == null) {
            actionButton.setText("Añadir");
            titleLabel.setText("Añadir Vehiculo");
        } else {
            actionButton.setText("Modificar");
            titleLabel.setText("Modificar Vehiculo");
            populateFields();
        }

    }

    @FXML
    private void extractVehicle() {

        if (!checkFields()) {
            return;
        }

        vResult = new Vehicle();
        vResult.setNumplate(numplateTF.getText());
        vResult.setBrand(brandTF.getText());
        vResult.setModel(modelTF.getText());
        vResult.setType(typeCB.getValue().ordinal());
        vResult.setItv_RentDate(itvrentDP.getValue());
        vResult.setInsuranceDate(insuranceDP.getValue());

        if (vSelected != null) {
            vResult.setId(vSelected.getId());
        }

        dialogStage.close();
    }
    
    @FXML
    private void numplateChange(){
         numplateTF.setStyle("");
    }
    
    private void changeType(){
        if(typeCB.getValue() == VehicleStatus.Propio){
            
        }else if(typeCB.getValue() == VehicleStatus.Alquilado){
            //
        }
    }

    private void populateFields() {
        numplateTF.setText(vSelected.getNumplate());
        brandTF.setText(vSelected.getBrand());
        modelTF.setText(vSelected.getModel());
        typeCB.setValue(vSelected.getType());
        itvrentDP.setValue(vSelected.getItv_RentDate());
        insuranceDP.setValue(vSelected.getInsuranceDate());
    }

    private boolean checkFields() {
        boolean correct = true;
        String errorStyle = "-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);";

        if (SecurityUtil.checkBadString(numplateTF.getText())) {
            numplateTF.setStyle(errorStyle);
            correct = false;
        }
        if (SecurityUtil.checkBadString(brandTF.getText())) {
            brandTF.setStyle(errorStyle);
            correct = false;
        }
        if (SecurityUtil.checkBadString(modelTF.getText())) {
            modelTF.setStyle(errorStyle);
            correct = false;
        }
        if (typeCB.getValue() == null) {
            typeCB.setStyle(errorStyle);
            correct = false;
        }
        if (itvrentDP.getValue() == null) {
            itvrentDP.setStyle(errorStyle);
            correct = false;
        }
        if (insuranceDP.getValue() == null) {
            insuranceDP.setStyle(errorStyle);
            correct = false;
        }

        return correct;
    }

}
