/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.common.ManagerUtil;
import ayuntamiento.vehiculos.common.PropertiesUtil;
import ayuntamiento.vehiculos.model.User;
import ayuntamiento.vehiculos.service.UserService;
import ayuntamiento.vehiculos.service.VehicleService;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * FXML Controller class
 *
 * @author Ramón Iglesias
 */
public class DbController extends BaseController implements Initializable {

    private static final String DB_PATH = System.getenv("APPDATA")
            + File.separator + PropertiesUtil.getProperty("DB_URL")
            + File.separator + "data.db";
    private static final String DB_NAME = "data.db";

    private final UserService userS;

    public DbController() {
        userS = new UserService();
    }

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }

    @FXML
    private void importDB() throws IOException, SQLException {
        JFileChooser chooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter(
                "Archivo de Base de Datos (.db)", "db");

        chooser.setFileFilter(filter);
        chooser.setMultiSelectionEnabled(false);
        chooser.setCurrentDirectory(new File(System.getProperty("user.home") + File.separator + "Desktop"));

        int returnVal = chooser.showOpenDialog(null);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            Files.copy(chooser.getSelectedFile().toPath(),
                    Path.of(DB_PATH),
                    StandardCopyOption.REPLACE_EXISTING);

            info("Importación realizada correctamente", false);
            UserService.rechargeList();
            VehicleService.rechargeList();
            Boolean exist = false;
            for(User u : userS.findAll() ){
                if (u.getUsername().equals(UserService.getUsuarioLog().getUsername())){
                   exist = true; 
                   break;
                }
            }
            if(!exist){
                UserService.setUsuarioLog(null);
                ManagerUtil.moveTo("login");
            }
        }
    }

    @FXML
    private void exportDB() throws IOException {
        JFileChooser chooser = new JFileChooser();
        FileNameExtensionFilter filter = new FileNameExtensionFilter(
                "Archivo de Base de Datos (.db)", "db");

        chooser.setFileFilter(filter);
        chooser.setMultiSelectionEnabled(false);
        chooser.setCurrentDirectory(new File(System.getProperty("user.home") + File.separator + "Desktop"));
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setAcceptAllFileFilterUsed(false);

        int returnVal = chooser.showOpenDialog(null);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            Files.copy(Path.of(DB_PATH),
                    Path.of(chooser.getSelectedFile() + File.separator + DB_NAME),
                    StandardCopyOption.REPLACE_EXISTING);

            info("Exportación realizada correctamente", false);
        }
    }
}
