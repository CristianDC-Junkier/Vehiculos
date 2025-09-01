package ayuntamiento.vehiculos.controller;

import static ayuntamiento.vehiculos.common.LoggerUtil.log;
import ayuntamiento.vehiculos.common.ManagerUtil;
import static ayuntamiento.vehiculos.common.ManagerUtil.getPage;
import ayuntamiento.vehiculos.controller.InfoController.DialogResult;
import ayuntamiento.vehiculos.exception.ControledException;
import ayuntamiento.vehiculos.service.UserService;

import java.io.IOException;
import java.sql.SQLException;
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
    protected final String errorStyle
            = "-fx-background-color: "
            + "linear-gradient"
            + "(from 0% 0% to 100% 100%, #e52d27, #b31217);";

    /**
     * Muestra el error ocurrido para el usuario y para el log
     *
     * @param cE La excepción que ocurrió
     */
    protected void error(ControledException cE) {
        Stage parentStage = (Stage) father.getScene().getWindow();
        ErrorController.showErrorDialog(parentStage, cE.getMessage());
        log("Error - " + cE.getWhere() + ": \n" + cE.getMessage());
    }

    /**
     * Muestra un dialogo de error de una excepcion no controlada para el
     * usuario un error génerico, para el log, su explicación.
     *
     * @param ex La excepción que ocurrió
     */
    protected void error(Exception ex) {
        Stage parentStage = (Stage) father.getScene().getWindow();
        ErrorController.showErrorDialog(parentStage,
                "Ocurrio un error inesperado, "
                + "intentelo de nuevo más tarde, "
                + "o pongase en contacto con los técnicos");
        log("Error No Controlado - " + getPage() + ": \n" + ex.getMessage());
    }

    /**
     * Muestra un dialogo de información o para pedir confirmación
     *
     * @param info El mensaje a mostrar
     * @param needConfirmation true si se pide confirmación
     *
     * @return la confirmación, el rechazo, o indicando que no se necesitaba.
     */
    protected DialogResult info(String info, boolean needConfirmation) {
        Stage parentStage = (Stage) father.getScene().getWindow();
        if (needConfirmation == false) {
            log("Info - " + info);
        }
        return InfoController.showInfoDialog(parentStage, info, needConfirmation);
    }

    /**
     * Cambiar el texto del menú de usuarios/perfil segun el usuario
     */
    protected void showUserOption() {
        if (UserService.getUsuarioLog().getType().ordinal() == 1) {
            users.setText("Administración de Usuarios");
        } else {
            users.setText("Mi perfil");
        }
    }

    @FXML
    private void userspanel() throws IOException, SQLException {
        if (UserService.getUsuarioLog().getType().ordinal() == 1) {
            UserService.rechargeList();
            ManagerUtil.moveTo("user");

        } else {
            ManagerUtil.moveTo("profile");

        }
    }

    @FXML
    private void backpanel() throws IOException {
        ManagerUtil.goBack();
    }

    @FXML
    private void exit() throws IOException {
        UserService.setUsuarioLog(null);
        ManagerUtil.moveTo("login");

    }

    @FXML
    private void serviceterms() throws IOException {
        ManagerUtil.moveTo("service_terms");

    }

    @FXML
    protected static <T> void refreshTable(final TableView<T> table, final List<T> tableList) {
        table.setItems(null);
        table.layout();
        table.setItems(FXCollections.observableList(tableList));
    }
}
