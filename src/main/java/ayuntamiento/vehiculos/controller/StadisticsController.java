package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.model.Vehicle;
import ayuntamiento.vehiculos.service.VehicleService;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.Chart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.StackedBarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.paint.Color;

/**
 * FXML Controller class
 *
 * @author Cristian
 */
public class StadisticsController extends BaseController implements Initializable {

    @FXML
    private PieChart pieChart;
    @FXML
    private StackedBarChart<String, Number> stackedBarChart;
    @FXML
    private BarChart<String, Number> barChart;
    
    private VehicleService vehicleS;
    private List<Vehicle> listavehiculos;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        stackedBarChartConf();
        barChartChartConf();
        piechartConf();
        
        listavehiculos = vehicleS.findAll();
        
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
        // Ejemplo de BarChart para el seguro de los vehículos
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.getCategories().addAll("Alquilados", "Prestados", "Comprados");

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
        barChart.getData().addAll(rentedSeries, loanedSeries, boughtSeries);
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
