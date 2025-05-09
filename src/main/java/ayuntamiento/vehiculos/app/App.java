package ayuntamiento.vehiculos.app;

import ayuntamiento.vehiculos.common.PropertiesUtil;
import ayuntamiento.vehiculos.dao.SQLiteDataBase;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {

        try {
            scene = new Scene(loadFXML("/ayuntamiento/vehiculos/view/primary"), 640, 480);
            stage.setScene(scene);
            stage.show();

            /*Base de datos*/
            SQLiteDataBase.getConnection();
            SQLiteDataBase.initialize();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML("/ayuntamiento/vehiculos/view/" + fxml));

    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class
                .getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        
        // Cargar las propiedades al inicio
        PropertiesUtil PU = new PropertiesUtil();
        
        // Inicio de la App JavaFX
        launch();
    }

}
