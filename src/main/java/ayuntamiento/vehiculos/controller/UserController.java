package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.app.App;
import java.net.URL;
import java.util.ResourceBundle;
import java.io.IOException;

import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

import ayuntamiento.vehiculos.service.UserService;
import ayuntamiento.vehiculos.model.User;


/**
 * FXML Controller class
 *
 * @author Ramón Iglesias
 */
public class UserController implements Initializable {

    UserService usuarios = new UserService();
    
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
    
    @FXML
    private void backpanel() throws IOException {
        App.setRoot("home");
    }
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        idColumn.setCellValueFactory(new PropertyValueFactory<User, Long>("id"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<User, User.TipoUsuario>("tipo"));
        userColumn.setCellValueFactory(new PropertyValueFactory<User, String>("usuario"));
        passwordColumn.setCellValueFactory(new PropertyValueFactory<User, String>("contrasena"));
        
        for(User user:usuarios.findAll()){
            userTable.getItems().add(user);
        }
        
    }    
    
}
