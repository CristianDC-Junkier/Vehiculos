package ayuntamiento.vehiculos.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

import ayuntamiento.vehiculos.service.UserService;
import ayuntamiento.vehiculos.model.User;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 * FXML Controller class
 *
 * @author Ramón Iglesias
 */
public class UserController implements Initializable {

    UserService usuarios = new UserService();
    ;
    
    @FXML
    private TableView userTable;
    @FXML
    private TableColumn idColumn;
    @FXML
    private TableColumn typeColumn;
    @FXML
    private TableColumn userColumn;
    @FXML
    private TableColumn passwordColumn;
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        idColumn.setCellValueFactory(new PropertyValueFactory<User, Long>("id"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<User, User.TipoUsuario>("tipo"));
        userColumn.setCellValueFactory(new PropertyValueFactory<User, String>("usuario"));
        passwordColumn.setCellValueFactory(new PropertyValueFactory<User, String>("contrasena"));
        
        for(User user:usuarios.findAll()){
            userTable.getItems().add(user);
        }
        
    }    
    
}
