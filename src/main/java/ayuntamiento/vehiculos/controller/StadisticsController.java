package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.app.App;
import ayuntamiento.vehiculos.service.UserService;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.StackedBarChart;
import javafx.scene.chart.XYChart;

/**
 * FXML Controller class
 *
 * @author Cristian
 */
public class StadisticsController implements Initializable {

    @FXML
    private PieChart pieChart;
    @FXML
    private StackedBarChart<String, Number> stackedBarChart;
    @FXML
    private BarChart<String, Number> barChart;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        stackedBarChartConf();
        barChartChartConf();
        piechartConf();
    }
    
    @FXML
    private void userspanel() throws IOException {
        App.setRoot("user");
    }
    
    @FXML
    private void backpanel() throws IOException {
        App.setRoot("home");
    }
    
    @FXML
    public void privacity() {
        //SIN HACER
        System.out.println("Términos de privacidad clickeados");
    }
    
    @FXML
    private void exit() throws IOException {
        UserService.setUsuarioLog(null);
        App.setRoot("login");
    }

    private void stackedBarChartConf() {
         // StackedBarChart de ejemplo
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.getCategories().addAll("> 2 años", "1-2 años", "1 año", "6 meses", "< 6 meses");

        NumberAxis yAxis = new NumberAxis();
        
        // Crear las series para cada tipo de vehículo
        XYChart.Series<String, Number> rentedSeries = new XYChart.Series<>();
        rentedSeries.setName("Alquilados");
        rentedSeries.getData().add(new XYChart.Data<>("> 2 años", 15));
        rentedSeries.getData().add(new XYChart.Data<>("1-2 años", 10));
        rentedSeries.getData().add(new XYChart.Data<>("1 año", 5));
        rentedSeries.getData().add(new XYChart.Data<>("6 meses", 2));
        rentedSeries.getData().add(new XYChart.Data<>("< 6 meses", 3));

        XYChart.Series<String, Number> loanedSeries = new XYChart.Series<>();
        loanedSeries.setName("Prestados");
        loanedSeries.getData().add(new XYChart.Data<>("> 2 años", 8));
        loanedSeries.getData().add(new XYChart.Data<>("1-2 años", 5));
        loanedSeries.getData().add(new XYChart.Data<>("1 año", 7));
        loanedSeries.getData().add(new XYChart.Data<>("6 meses", 4));
        loanedSeries.getData().add(new XYChart.Data<>("< 6 meses", 3));

        XYChart.Series<String, Number> boughtSeries = new XYChart.Series<>();
        boughtSeries.setName("Comprados");
        boughtSeries.getData().add(new XYChart.Data<>("> 2 años", 20));
        boughtSeries.getData().add(new XYChart.Data<>("1-2 años", 12));
        boughtSeries.getData().add(new XYChart.Data<>("1 año", 8));
        boughtSeries.getData().add(new XYChart.Data<>("6 meses", 6));
        boughtSeries.getData().add(new XYChart.Data<>("< 6 meses", 4));

        // Asignar las series al gráfico
        stackedBarChart.getData().addAll(rentedSeries, loanedSeries, boughtSeries);
    }

    private void barChartChartConf() {
        // Ejemplo de BarChart para la ocupación de vehículos
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.getCategories().addAll("Alquilados", "Prestados", "Comprados");

        NumberAxis yAxis = new NumberAxis();

        // Crear las series para los vehículos ocupados y libres
        XYChart.Series<String, Number> occupiedSeries = new XYChart.Series<>();
        occupiedSeries.setName("Ocupados");
        occupiedSeries.getData().add(new XYChart.Data<>("Alquilados", 20));  // Ejemplo: 20 ocupados
        occupiedSeries.getData().add(new XYChart.Data<>("Prestados", 10));  // Ejemplo: 10 ocupados
        occupiedSeries.getData().add(new XYChart.Data<>("Comprados", 5));   // Ejemplo: 5 ocupados

        XYChart.Series<String, Number> freeSeries = new XYChart.Series<>();
        freeSeries.setName("Libres");
        freeSeries.getData().add(new XYChart.Data<>("Alquilados", 15));  // Ejemplo: 15 libres
        freeSeries.getData().add(new XYChart.Data<>("Prestados", 5));   // Ejemplo: 5 libres
        freeSeries.getData().add(new XYChart.Data<>("Comprados", 10));  // Ejemplo: 10 libres

        // Asignar las series al gráfico
        barChart.getData().addAll(occupiedSeries, freeSeries);
    }

    private void piechartConf() {
        // PieChart de ejemplo con distribución de tipos de vehículos
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
                new PieChart.Data("Alquilados", 40),
                new PieChart.Data("Prestados", 35),
                new PieChart.Data("Comprados", 25)
        );
        pieChart.setData(pieChartData);
    }

}
