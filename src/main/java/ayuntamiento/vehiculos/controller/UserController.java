package ayuntamiento.vehiculos.controller;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Button;

import ayuntamiento.vehiculos.service.UserService;
import ayuntamiento.vehiculos.model.User;




/**
 * FXML Controller class
 *
 * @author Ramón Iglesias
 */
public class UserController extends BaseController implements Initializable {

    UserService usuarios = new UserService();
    
    @FXML private TableView<User> userTable;
    @FXML private TableColumn idColumn;
    @FXML private TableColumn typeColumn;
    @FXML private TableColumn userColumn;
    
    @FXML private TextField addUserNameTF;
    @FXML private TextField addUserPassTF;
    @FXML private CheckBox addUserAdminCheck;
    
    @FXML private TextField modUserNameTF;
    @FXML private TextField modUserPassTF;
    @FXML private CheckBox modUserAdminCheck;
    @FXML private Button modButton;
    
    @FXML private TextField delUserNameTF;
    @FXML private Button delButton;
    
    @FXML
    private void add(){
        User u = new User();
        u.setUsername(addUserNameTF.getText());
        u.setContraseña(addUserPassTF.getText());
        if(addUserAdminCheck.isSelected()) u.setTipo(1); else u.setTipo(0);
        
        usuarios.save(u);
        Refresh(userTable, usuarios.findAll());
        reset();
    }
    
    @FXML
    private void modify(){
        if(userTable.getSelectionModel().getSelectedItem().getId() != 1){
            User u = new User();
            u.setUsername(modUserNameTF.getText());
            u.setContraseña(modUserPassTF.getText());
            if(modUserAdminCheck.isSelected()) u.setTipo(1); else u.setTipo(0);
            u.setId(userTable.getSelectionModel().getSelectedItem().getId());
            
            usuarios.modify(u);
                        
        }
        Refresh(userTable, usuarios.findAll());
        reset();
    }
    @FXML
    private void delete(){
        if(userTable.getSelectionModel().getSelectedItem().getId() != 1){
            usuarios.delete(userTable.getSelectionModel().getSelectedItem());
        }
        Refresh(userTable, usuarios.findAll());
        reset();
    }
    
    @FXML
    private void selected(){
        if(userTable.getSelectionModel().getSelectedItem().getId() == 1){
            modUserNameTF.setDisable(true);
            modUserPassTF.setDisable(true);
            modUserAdminCheck.setDisable(true);
            modButton.setDisable(true);
            delButton.setDisable(true);
        }
        else{
            modUserNameTF.setDisable(false);
            modUserPassTF.setDisable(false);
            modUserAdminCheck.setDisable(false);
            modButton.setDisable(false);
            delButton.setDisable(false);
        }
        
        modUserNameTF.setText(userTable.getSelectionModel().getSelectedItem().getUsername());
        modUserPassTF.setText(userTable.getSelectionModel().getSelectedItem().getPassword());
        if(userTable.getSelectionModel().getSelectedItem().getType().ordinal() == 0) modUserAdminCheck.setSelected(false); else modUserAdminCheck.setSelected(true);
        delUserNameTF.setText(userTable.getSelectionModel().getSelectedItem().getUsername());
    }
    
    private void reset(){
        addUserNameTF.setText("");
        addUserPassTF.setText("");
        addUserAdminCheck.setSelected(false);
        
        modUserNameTF.setText("");
        modUserPassTF.setText("");
        modUserAdminCheck.setSelected(false);
        
        delUserNameTF.setText("");
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();
        
        idColumn.setCellValueFactory(new PropertyValueFactory<User, Long>("id"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<User, User.UserType>("type"));
        userColumn.setCellValueFactory(new PropertyValueFactory<User, String>("username"));
        
        
        for(User user:usuarios.findAll()){
            userTable.getItems().add(user);
        }
        
    }    
    
}
