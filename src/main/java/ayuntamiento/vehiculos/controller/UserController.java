package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.app.App;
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
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;




/**
 * FXML Controller class
 *
 * @author Ramón Iglesias
 */
public class UserController extends BaseController implements Initializable {

    private final UserService userS;
    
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
    
    
    public UserController(){
        userS = new UserService();
    }
    
    
    @FXML
    private void add(){
        if(addUserNameTF.getText().isBlank()){
            addUserNameTF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        }else if(addUserPassTF.getText().isBlank()){
            addUserPassTF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        }else if(addUserNameTF.getText().length() > 16){
            addUserPassTF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
            error("El nombre no debe contener más de 16 carácteres");
        }else if(addUserPassTF.getText().length() > 16){
            addUserPassTF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
            error("La contraseña no debe contener más de 16 carácteres");
        }else{
            User u = new User(0, addUserNameTF.getText(), addUserPassTF.getText());
             if(addUserAdminCheck.isSelected()) u.setTipo(1);
             if(userS.save(u) == null){
                 error("El nombre de usuario ya existe");
             }
             else{
                 Refresh(userTable, userS.findAll());
                 reset();
             }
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
        }else if(modUserNameTF.getText().length() > 16){
            modUserNameTF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
            error("El nombre no debe contener más de 16 carácteres");
        }else if(modUserPassTF.getText().length() > 16){
            modUserPassTF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
            error("La contraseña no debe contener más de 16 carácteres");
        }else{
            User u = new User(0, modUserNameTF.getText(), modUserPassTF.getText());
            u.setId(userTable.getSelectionModel().getSelectedItem().getId());
             if(modUserAdminCheck.isSelected()) u.setTipo(1);
             User userMod = userS.modify(u);
             if(userMod == null){
                 error("El nombre de usuario ya existe");
             }
             else{
                 // NO FUNCIONA BIEN
                if(UserService.getUsuarioLog().getId() == userMod.getId() 
                        && userMod.getType().ordinal() == 0){
                    try {
                        App.setRoot("profile", "Mi Perfil");
                    } catch (IOException ex) {
                        //Mostrar error
                    }
                }
                else{
                    Refresh(userTable, userS.findAll());
                    reset();
                }
             }
        }
    }
    @FXML
    private void delete(){
        if(userTable.getSelectionModel().getSelectedItem() == null){
            error("Debe seleccionar un usuario de la tabla");
            delUserNameTF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        }else{
            if(userS.delete(userTable.getSelectionModel().getSelectedItem())){
               Refresh(userTable, userS.findAll());
                reset(); 
            }
            else{
                error("Ocurrio un error al intentar borrar el usuario seleccionado");
            }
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
    

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();
        
        idColumn.setCellValueFactory(new PropertyValueFactory<User, Long>("id"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<User, User.UserType>("type"));
        userColumn.setCellValueFactory(new PropertyValueFactory<User, String>("username"));
        
        userTable.setItems(FXCollections.observableList(userS.findAll()));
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
    
    private void resetStyle(){
        addUserNameTF.setStyle("");
        addUserPassTF.setStyle("");
        modUserNameTF.setStyle("");
        modUserPassTF.setStyle("");
        delUserNameTF.setStyle("");
    }
    
}
