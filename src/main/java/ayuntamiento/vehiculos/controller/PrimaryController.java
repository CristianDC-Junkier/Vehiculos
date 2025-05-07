package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.app.App;
import ayuntamiento.vehiculos.dao.SQLiteDataBase;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

public class PrimaryController implements Initializable{

    /*//////////
    // FIELDS //
    //////////*/
    @FXML
    private Label ex;
    
    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ex.setText(String.valueOf(SQLiteDataBase.online));
    }
    
    
}
