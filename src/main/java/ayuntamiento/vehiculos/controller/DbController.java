package ayuntamiento.vehiculos.controller;

import static ayuntamiento.vehiculos.common.LoggerUtil.log;
import ayuntamiento.vehiculos.common.ManagerUtil;
import ayuntamiento.vehiculos.service.DBService;
import ayuntamiento.vehiculos.service.UserService;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 * Clase estatica que controla la pestaña de importar y exportar la Base de
 * datos
 *
 * @author Ramón Iglesias Granados
 * @since 2025-09-02
 * @version 1.0
 */
public class DbController extends BaseController implements Initializable {

    private final DBService dbS;
    private final UserService userS;
    private static final String DB_NAME = "data.db";

    public DbController() {
        userS = new UserService();
        dbS = new DBService();
    }

 
    @Override
    public void initialize(URL url, ResourceBundle rb) {}

    /**
     * Metodo que genera un dialog para elegir el archivo .db
     *
     * @param stage padre del dialog
     * @return elemento elegido
     */
    private File chooseDBFileToImport() {
        Stage parentStage = (Stage) father.getScene().getWindow();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Seleccionar archivo de base de datos");

        FileChooser.ExtensionFilter filter
                = new FileChooser.ExtensionFilter("Archivo de Base de Datos (.db)", "*.db");
        fileChooser.getExtensionFilters().add(filter);

        fileChooser.setInitialDirectory(
                new File(System.getProperty("user.home") + File.separator + "Desktop")
        );

        File selectedFile = fileChooser.showOpenDialog(parentStage);

        return selectedFile;
    }

    /**
     * Metodo para elegir el directorio donde exportar la base de datos
     * 
     * @return el directorio seleccionado
     */
    private File chooseDirectoryToExport() {
        Stage parentStage = (Stage) father.getScene().getWindow();

        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Seleccionar directorio de exportación");

        directoryChooser.setInitialDirectory(
                new File(System.getProperty("user.home") + File.separator + "Desktop")
        );

        File selectedDirectory = directoryChooser.showDialog(parentStage);

        return selectedDirectory; 
    }

    @FXML
    private void importDB() {
        File selectedFile = chooseDBFileToImport();
        if (selectedFile != null) {
            try {
                dbS.importDatabase(selectedFile.toPath());
            } catch (IOException ioE) {
                log("Error al importar la Base de Datos: \n" + ioE.getMessage() + "\n"
                        + ioE.getCause());
            } catch (SQLException sqlE) {
                log("Importando la DB - " +sqlE.getMessage() + "\n" + sqlE.getCause());
            }
            info("Importación realizada correctamente", false);

            boolean exist = userS.findAll().stream()
                    .anyMatch(u -> u.getUsername().equals(UserService.getUsuarioLog().getUsername()));
            if (!exist) {
                UserService.setUsuarioLog(null);
                ManagerUtil.moveTo("login");
            }
        }
    }

    @FXML
    private void exportDB() {
        File directory = chooseDirectoryToExport();
        if (directory != null) {
            try {
                dbS.exportDatabase(Path.of(directory.getAbsolutePath(), DB_NAME));
            } catch (IOException ioE) {
                log("Error al exportar la Base de Datos: \n" + ioE.getMessage() + "\n"
                        + ioE.getCause());
            } catch (SQLException sqlE) {
                log("Exportando la DB - " + sqlE.getMessage() + "\n" + sqlE.getCause());
            }
            info("Exportación realizada correctamente", false);
        }
    }

}
