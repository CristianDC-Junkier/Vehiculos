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

    UserService users = new UserService();
    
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
        if(addUserNameTF.getText().isBlank()){
            addUserNameTF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        }else if(addUserPassTF.getText().isBlank()){
            addUserPassTF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        }else{
            User u = new User(0, addUserNameTF.getText(), addUserPassTF.getText());
             if(addUserAdminCheck.isSelected()) u.setTipo(1);
             users.save(u);
             Refresh(userTable, users.findAll());
             reset();
        }
    }
    
    @FXML
    private void modify(){
        if(userTable.getSelectionModel().getSelectedItem() == null){
            error("Debe seleccionar un usuario de la tabla");
        }
        else if(modUserNameTF.getText().isBlank()){
            modUserNameTF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        }else if(modUserPassTF.getText().isBlank()){
            modUserPassTF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        }else{
            User u = new User(0, modUserNameTF.getText(), modUserPassTF.getText());
             if(modUserAdminCheck.isSelected()) u.setTipo(1);
             users.save(u);
             Refresh(userTable, users.findAll());
             reset();
        }
    }
    @FXML
    private void delete(){
        if(userTable.getSelectionModel().getSelectedItem() == null){
            error("Debe seleccionar un usuario de la tabla");
            delUserNameTF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        }else{
            users.delete(userTable.getSelectionModel().getSelectedItem());
            Refresh(userTable, users.findAll());
            reset();
        }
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
        if(userTable.getSelectionModel().getSelectedItem().getType().ordinal() == 0) 
            modUserAdminCheck.setSelected(false); 
        else modUserAdminCheck.setSelected(true);
        delUserNameTF.setText(userTable.getSelectionModel().getSelectedItem().getUsername());
        
        resetStyle();
    }
    
    @FXML
    private void addUserNameTyped (){
         resetStyle();
    }
    @FXML
    private void addUserPassTyped (){
         resetStyle();
    }
    @FXML
    private void modUserNameTyped(){
         resetStyle();
    }
    @FXML
    private void modUserPassTyped(){
        resetStyle();
    }
    
    private void reset(){
        addUserNameTF.setText("");
        addUserPassTF.setText("");
        addUserAdminCheck.setSelected(false);
        
        modUserNameTF.setText("");
        modUserPassTF.setText("");
        modUserAdminCheck.setSelected(false);
        
        delUserNameTF.setText("");
        
        resetStyle();
    }
    
    private void resetStyle(){
        addUserNameTF.setStyle("");
        addUserPassTF.setStyle("");
        modUserNameTF.setStyle("");
        modUserPassTF.setStyle("");
        delUserNameTF.setStyle("");
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();
        
        idColumn.setCellValueFactory(new PropertyValueFactory<User, Long>("id"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<User, User.UserType>("type"));
        userColumn.setCellValueFactory(new PropertyValueFactory<User, String>("username"));
        
        
        for(User user:users.findAll()){
            userTable.getItems().add(user);
        }
        
    }    
    
}
