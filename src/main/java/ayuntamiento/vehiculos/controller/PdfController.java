package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.common.PropertiesUtil;
import static ayuntamiento.vehiculos.controller.ErrorController.showErrorDialog;
import ayuntamiento.vehiculos.service.PDFService;
import java.io.File;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Cristian
 */
public class PdfController extends BaseController implements Initializable {

    @FXML
    private Node father;
    @FXML
    private ChoiceBox boxPDF;
    @FXML
    private TextField namePDF;
    @FXML
    private TextField dirPDF;

    private final static PDFService pdf;

    private static final String INVALID_FILENAME_CHARS = "[\\\\/:*?\"<>|]";
    private static final String DATE_FORMAT = PropertiesUtil.getProperty("DATE_FORMAT");
    private static final DateTimeFormatter dateformatter = DateTimeFormatter.ofPattern(DATE_FORMAT);

    static {
        pdf = new PDFService();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();
        
        boxPDF.getItems().addAll("Todos", "Propios", "Alquilados");
        boxPDF.getSelectionModel().selectFirst();

        String userHome = System.getProperty("user.home");
        File defaultDir = new File(userHome, "Descargas");
        dirPDF.setText(defaultDir.getAbsolutePath());

        namePDF.setText("Informe-Vehiculos-"
                + LocalDate.now().format(dateformatter));
    }

    @FXML
    private void choosefolderPDF() {
        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle("Selecciona una carpeta");

        String userHome = System.getProperty("user.home");
        File defaultDir = new File(userHome, "Downloads");

        if (defaultDir.exists()) {
            chooser.setInitialDirectory(defaultDir);
        }

        File selectedDirectory = chooser.showDialog(dirPDF.getScene().getWindow());
        if (selectedDirectory != null) {
            dirPDF.setText(selectedDirectory.getAbsolutePath());
        }
    }

    @FXML
    private void printPDF() {

        if (isNotValidFileName()) {
            showErrorDialog((Stage) father.getScene().getWindow(),
                    "El nombre del archivo PDF no puede contener carácteres especiales");
            namePDF.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #e52d27, #b31217);");
        } else {

            switch ((String) boxPDF.getValue()) {
                case "Todos":
                    pdf.printAll(namePDF.getText(), dirPDF.getText());
                    break;
                case "Propios":
                    pdf.printAll(namePDF.getText(), dirPDF.getText());
                    break;
                case "Alquilados":
                    pdf.printAll(namePDF.getText(), dirPDF.getText());
                    break;
                default:
                    pdf.printAll(namePDF.getText(), dirPDF.getText());
                    break;
            }
        }
    }
    
    @FXML
    private void nameChangePDF(){
        namePDF.setStyle("");
    }

    private boolean isNotValidFileName() {
        return namePDF.getText().matches(".*" + INVALID_FILENAME_CHARS + ".*");
    }
    
    

}
