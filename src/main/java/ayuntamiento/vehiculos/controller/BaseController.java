package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.app.App;
import ayuntamiento.vehiculos.common.LoggerUtil;
import ayuntamiento.vehiculos.controller.InfoController.DialogResult;
import ayuntamiento.vehiculos.service.UserService;
import java.io.IOException;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

/**
 *
 * @author Cristian
 */
public abstract class BaseController {

    @FXML
    private Node father;
    @FXML
    private Label users;
    
    private static String dirReturn = "login";
    private static String title = "Login";
    public static void setdirReturn(String dir){
        BaseController.dirReturn = dir;
    }
    public static String getdirReturn() {
        return BaseController.dirReturn;
    }
    public static void setTitle(String title){
        BaseController.title = title;
    }
    public static String getTitle() {
        return BaseController.title;
    }

    public void error(String error) {
        Stage parentStage = (Stage) father.getScene().getWindow();
        ErrorController.showErrorDialog(parentStage, error);
    }
    
    public DialogResult info(String info, boolean needConfirmation) {
        Stage parentStage = (Stage) father.getScene().getWindow();
        return InfoController.showInfoDialog(parentStage, info, needConfirmation);
    }
    
    public void log(String msg) {
         LoggerUtil.log(msg);
    }

    public void showUserOption() {
        if (UserService.getUsuarioLog().getType().ordinal() == 1) {
            users.setText("Administración de Usuarios");
        } else {
            users.setText("Mi perfil");
        }
    }

    @FXML
    private void userspanel() throws IOException {
        if (UserService.getUsuarioLog().getType().ordinal() == 1) {
            App.setRoot("user", "Usuarios");
            setdirReturn("user");
            setTitle("Usuarios");
            
        } else {
            App.setRoot("profile", "Mi Perfil");
            setdirReturn("profile");
            setTitle("Mi Perfil");
        }
    }

    @FXML
    private void backpanel() throws IOException {
        App.setRoot("home", "Inicio");
    }

    @FXML
    private void exit() throws IOException {
        UserService.setUsuarioLog(null);
        App.setRoot("login", "Login");
        setdirReturn("login");
        setTitle("Login");
    }
    
    @FXML 
    private void serviceterms() throws IOException{
        App.setRoot("service_terms", "Terminos de Servicio");
        
    }

    @FXML
    public static <T> void Refresh(final TableView<T> table, final List<T> tableList) {
        table.setItems(null);
        table.layout();
        table.setItems(FXCollections.observableList(tableList));
    }
}
