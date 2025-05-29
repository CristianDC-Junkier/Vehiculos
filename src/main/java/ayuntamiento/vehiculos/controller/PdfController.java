package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.common.PropertiesUtil;
import ayuntamiento.vehiculos.exception.ControledException;
import ayuntamiento.vehiculos.model.Vehicle;
import ayuntamiento.vehiculos.service.PDFService;
import ayuntamiento.vehiculos.service.VehicleService;

import java.io.File;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.stage.DirectoryChooser;

/**
 * Clase que se encarga del control de la vista de creación de pdfs así como de
 * comprobar que la carpeta donde se va a crear, y el nombre del fichero, son
 * correctos.
 *
 * @author Cristian Delgado Cruz
 * @since 2025-05-19
 * @version 1.1
 */
public class PdfController extends BaseController implements Initializable {

    @FXML
    private ChoiceBox boxPDF;
    @FXML
    private ChoiceBox typePDF;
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

    /**
     * Metodo que permite al usuario elegir una carpeta para colocar los pdf
     * creados
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();

        boxPDF.getItems().add("Todos");
        boxPDF.getItems().addAll(Arrays.asList(Vehicle.VehicleType.values()));
        boxPDF.getSelectionModel().selectFirst();

        typePDF.getItems().addAll("Notificaciones", "Listado", "Todo");
        typePDF.getSelectionModel().selectFirst();
        typePDF.setOnAction((event) -> {
            changePDFName();
        });

        String userHome = System.getProperty("user.home");
        File defaultDir = new File(userHome, "Downloads");
        dirPDF.setText(defaultDir.getAbsolutePath());

        namePDF.setText("Notificaciones-Vehiculos-"
                + LocalDate.now().format(dateformatter));
    }

    /**
     * Metodo que permite al usuario elegir una carpeta para colocar los pdf
     * creados
     */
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
            dirPDF.setStyle("");
            dirPDF.setText(selectedDirectory.getAbsolutePath());
        }
    }

    /**
     * Metodo que imprime el pdf, o muestra el error según donde el usuario se
     * equivocó
     */
    @FXML
    private void printPDF() {

        VehicleService vehicleS = new VehicleService();

        if (isNotValidFileName()) {
            namePDF.setStyle(errorStyle);
            error(new ControledException("El nombre del archivo PDF no puede contener carácteres especiales",
                    "PDFController - printPDF"));
        } else if (isNotValidFolderName()) {
            dirPDF.setStyle(errorStyle);
            error(new ControledException("La carpeta elegida no existe",
                    "PDFController - printPDF"));
        } else {
            try {
                String typeSelected = boxPDF.getValue().toString();
                switch (typeSelected) {
                    case "Todos" -> {
                        pdf.printAll(namePDF.getText(), dirPDF.getText(), typePDF.getValue().toString());
                    }
                    default -> {
                        pdf.printType(namePDF.getText(), dirPDF.getText(), typeSelected, typePDF.getValue().toString());
                    }
                }
            } catch (ControledException cE) {
                error(cE);
            } catch (Exception ex) {
                error(ex);
            }
        }
    }

    @FXML
    private void nameChangePDF() {
        namePDF.setStyle("");
    }

    @FXML
    private void dirChangePDF() {
        dirPDF.setStyle("");
    }

    /**
     * Cambia el nombre del PDF automáticamente
     */
    @FXML
    private void changePDFName() {
        if ("Todo".equals((String) typePDF.getValue())) {
            namePDF.setText("Informe-Completo-Vehiculos-"
                    + LocalDate.now().format(dateformatter));
        } else if ("Notificaciones".equals((String) typePDF.getValue())) {
            namePDF.setText("Notificaciones-Vehiculos-"
                    + LocalDate.now().format(dateformatter));
        } else {
            namePDF.setText("Listado-Vehiculos-"
                    + LocalDate.now().format(dateformatter));
        }

    }

    private boolean isNotValidFileName() {
        return namePDF.getText().matches(".*" + INVALID_FILENAME_CHARS + ".*");
    }

    private boolean isNotValidFolderName() {
        String folderPath = dirPDF.getText();
        Path path = Paths.get(folderPath);
        return !Files.exists(path) || !Files.isDirectory(path);
    }

}
