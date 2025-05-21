package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.app.App;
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
 * Clase Base que se encarga del control de algunas funciones que están en
 * prácticamente todos los controladores
 *
 * @author Cristian Delgado Cruz
 * @since 2025-05-09
 * @version 1.2
 */
public abstract class BaseController {

    @FXML
    protected Node father;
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

    /**
     * Muestra un dialogo de error modal
     *
     * @param error El mensaje de error a mostrar
     */
    public void error(String error) {
        Stage parentStage = (Stage) father.getScene().getWindow();
        ErrorController.showErrorDialog(parentStage, error);
    }

    /**
     * Muestra un dialogo de información
     * o para pedir confirmación
     *
     * @param info El mensaje a mostrar
     * @param needConfirmation true si se pide confirmación
     * 
     * @return la confirmación, el rechazo, o indicando que no se necesitaba.
     */
    public DialogResult info(String info, boolean needConfirmation) {
        Stage parentStage = (Stage) father.getScene().getWindow();
        return InfoController.showInfoDialog(parentStage, info, needConfirmation);
    }

    
    /**
     * Cambiar el texto del menú de usuarios/perfil segun
     * el usuario
     */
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
    public static <T> void refreshTable(final TableView<T> table, final List<T> tableList) {
        table.setItems(null);
        table.layout();
        table.setItems(FXCollections.observableList(tableList));
    }
}
