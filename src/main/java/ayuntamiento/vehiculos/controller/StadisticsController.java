package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.model.Vehicle;
import ayuntamiento.vehiculos.model.Vehicle.VehicleStatus;
import ayuntamiento.vehiculos.model.Vehicle.VehicleType;
import ayuntamiento.vehiculos.service.VehicleService;
import java.net.URL;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.Node;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.StackedBarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.paint.Color;

/**
 * Clase controladora que se encarga de la vista de estadísticas, se controla
 * las labels, los stackedbar charts y los pie charts
 *
 * @author Cristian Delgado Cruz
 * @since 2025-05-14
 * @version 1.4
 */
public class StadisticsController extends BaseController implements Initializable {

    @FXML private PieChart pieChart;
    @FXML private StackedBarChart<String, Number> ITV_RentSBC;
    @FXML private StackedBarChart<String, Number> insuranceSBC;

    @FXML private Label chooseVehicles;
    @FXML private ToggleButton filterTBC;

    @FXML private Label totalVehicles;
    @FXML private Label kmVehicles;
    @FXML private Label lastcheckVehicles;
    @FXML private Label useVehicles;

    private VehicleService vehicleS;
    private List<Vehicle> listVehicles;

    private Object selectedValue;

    private VehicleFilter filter;

    private enum VehicleFilter {
        STATUS,
        TYPE,
    }

    private static final List<String> CATEGORIES = List.of("> 2 años", "2 años - 1 año", "1 año - 6 meses", "< 6 meses", "Sin datos");
    private static final Color[] COLORS = {
        Color.RED,
        Color.DARKRED,
        Color.ORANGERED,
        Color.CRIMSON,
        Color.TOMATO,
        Color.BROWN
    };

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        showUserOption();

        selectedValue = null;
        vehicleS = new VehicleService();
        listVehicles = vehicleS.findAll();

        filter = VehicleFilter.STATUS;

        updateAllCharts(listVehicles);
    }

    private void updateAllCharts(List<Vehicle> vehicles) {
        pieChartConf(vehicles);
        insuranceConfig(vehicles);
        itvRentConfig(vehicles);
        rechargeLabels(vehicles);
    }

    //**************//
    //** INSURANCE **//
    //**************//
    private void insuranceConfig(List<Vehicle> vehicles) {
        configureStackedBarChart(insuranceSBC, vehicles, Vehicle::getInsuranceDate);
    }

    //*************//
    //** ITV/RENT **//
    //*************//
    private void itvRentConfig(List<Vehicle> vehicles) {
        configureStackedBarChart(ITV_RentSBC, vehicles, Vehicle::getItv_RentDate);
    }

    private void configureStackedBarChart(StackedBarChart<String, Number> chart, List<Vehicle> vehicles, Function<Vehicle, LocalDate> dateGetter) {
        chart.setAnimated(false);
        Function<Vehicle, ?> classifier = getClassifierByFilter(filter);

        Map<String, Map<String, Long>> groupedData = vehicles.stream()
            .filter(v -> classifier.apply(v) != null)
            .collect(Collectors.groupingBy(
                v -> classifier.apply(v).toString(),
                Collectors.groupingBy(
                    v -> CATEGORIES.get(getCategoryByDate(dateGetter.apply(v))),
                    Collectors.counting()
                )
            ));

        List<XYChart.Series<String, Number>> seriesList = groupedData.entrySet().stream()
            .filter(e -> e.getValue().values().stream().mapToLong(Long::longValue).sum() > 0)
            .map(e -> {
                XYChart.Series<String, Number> series = new XYChart.Series<>();
                series.setName(e.getKey());
                for (String cat : CATEGORIES) {
                    long count = e.getValue().getOrDefault(cat, 0L);
                    series.getData().add(new XYChart.Data<>(cat, count));
                }
                return series;
            })
            .collect(Collectors.toList());

        chart.getData().setAll(seriesList);
        chart.setAnimated(true);

        applyColorsToStackedBarChart(chart);
    }

    private void applyColorsToStackedBarChart(StackedBarChart<String, Number> chart) {
        Platform.runLater(() -> {
            int index = 0;
            for (XYChart.Series<String, Number> series : chart.getData()) {
                Color color = COLORS[index % COLORS.length];
                String rgb = toRgbString(color);
                String style = "-fx-bar-fill: " + rgb + ";";

                for (XYChart.Data<String, Number> data : series.getData()) {
                    Node node = data.getNode();
                    if (node != null) {
                        node.setStyle(style);
                        String type = series.getName();
                        node.setOnMouseClicked(e -> onFilterValueClick(type));
                    }
                }

                setLegendColor(chart, series.getName(), rgb);
                index++;
            }
        });
    }

    private void setLegendColor(StackedBarChart<String, Number> chart, String label, String rgb) {
        for (Node legend : chart.lookupAll("Label.chart-legend-item")) {
            if (legend instanceof Label labelNode && label.equals(labelNode.getText())) {
                Node symbol = labelNode.getGraphic();
                if (symbol != null) {
                    symbol.setStyle("-fx-background-color: " + rgb + ";");
                }
            }
        }
    }

    //**********//
    //** PIE **//
    //**********//
    private void pieChartConf(List<Vehicle> vehicles) {
        Function<Vehicle, ?> classifier = getClassifierByFilter(filter);

        Map<Object, Long> counts = vehicles.stream()
            .filter(v -> classifier.apply(v) != null)
            .collect(Collectors.groupingBy(classifier, Collectors.counting()));

        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList();
        counts.forEach((key, value) -> pieData.add(new PieChart.Data(key.toString(), value)));

        pieChart.setData(pieData);
        pieChart.setLegendVisible(true);

        applyColorsToPieChart();
    }

    private void applyColorsToPieChart() {
        Platform.runLater(() -> {
            int index = 0;
            for (PieChart.Data data : pieChart.getData()) {
                if (index >= COLORS.length) break;
                Color color = COLORS[index];
                String rgb = toRgbString(color);

                Node node = data.getNode();
                if (node != null) {
                    node.setStyle("-fx-pie-color: " + rgb + ";");
                    final String type = data.getName();
                    node.setOnMouseClicked(e -> onFilterValueClick(type));
                    setLegendColor(pieChart, type, rgb);
                }
                index++;
            }
        });
    }

    private void setLegendColor(PieChart chart, String label, String rgb) {
        for (Node legend : chart.lookupAll("Label.chart-legend-item")) {
            if (legend instanceof Label labelNode && label.equals(labelNode.getText())) {
                Node symbol = labelNode.getGraphic();
                if (symbol != null) {
                    symbol.setStyle("-fx-background-color: " + rgb + ";");
                }
            }
        }
    }

    //************//
    //** LABELS **//
    //************//
    private void rechargeLabels(List<Vehicle> vehicles) {
        List<Vehicle> filtered = vehicles.stream()
            .filter(this::matchesFilter)
            .toList();

        int filteredCount = filtered.size();

        int totalKms = filtered.stream()
            .filter(v -> v.getKms_last_check() != null)
            .mapToInt(Vehicle::getKms_last_check)
            .sum();

        long lastCheckCount = filtered.stream()
            .map(Vehicle::getLast_CheckDate)
            .filter(d -> {
                int cat = getCategoryByDate(d);
                return cat == 0 || cat == 1;
            })
            .count();

        long useVehiclesCount = filtered.stream()
            .filter(v -> !v.getDestination().isBlank() && !v.getAllocation().isBlank())
            .count();

        int averageKms = filteredCount > 0 ? totalKms / filteredCount : 0;
        int percentLastCheck = filteredCount > 0 ? Math.round((float) lastCheckCount / filteredCount * 100) : 0;
        int percentUse = filteredCount > 0 ? Math.round((float) useVehiclesCount / filteredCount * 100) : 0;

        totalVehicles.setText(String.valueOf(filteredCount));
        kmVehicles.setText(String.valueOf(averageKms));
        lastcheckVehicles.setText(percentLastCheck + "%");
        useVehicles.setText(percentUse + "%");
    }

    //***********//
    //** UTILS **//
    //***********//
    private void onFilterValueClick(String valueStr) {
        if (selectedValue != null && valueStr.equals(selectedValue.toString())) {
            selectedValue = null;
            chooseVehicles.setText("Todos los Vehículos");
            updateAllCharts(listVehicles);
        } else {
            switch (filter) {
                case TYPE -> {
                    selectedValue = VehicleType.valueOf(valueStr);
                    chooseVehicles.setText("Vehículos - " + valueStr);
                }
                case STATUS -> {
                    selectedValue = VehicleStatus.valueOf(valueStr.replace(' ', '_'));
                    chooseVehicles.setText("Vehículos - " + valueStr);
                }
            }

            List<Vehicle> filtered = listVehicles.stream()
                .filter(this::matchesFilter)
                .collect(Collectors.toList());

            updateAllCharts(filtered);
        }
    }

    @FXML
    private void filterTBChange() {
        if (filterTBC.isSelected()) {
            filter = VehicleFilter.TYPE;
            filterTBC.setText("Titularidad");
            pieChart.setTitle("Distribución por Titularidad");
        } else {
            filter = VehicleFilter.STATUS;
            filterTBC.setText("Estado");
            pieChart.setTitle("Distribución por Estado");
        }
        selectedValue = null;
        chooseVehicles.setText("Todos los Vehículos");
        updateAllCharts(listVehicles);
    }

    private int getCategoryByDate(LocalDate date) {
        if (date == null) return 4;
        long days = Math.abs(ChronoUnit.DAYS.between(LocalDate.now(), date));
        if (days > 730) return 0;
        if (days > 365) return 1;
        if (days > 180) return 2;
        return 3;
    }

    private Function<Vehicle, ?> getClassifierByFilter(VehicleFilter filter) {
        return switch (filter) {
            case STATUS -> Vehicle::getStatus;
            case TYPE -> Vehicle::getType;
        };
    }

    private boolean matchesFilter(Vehicle v) {
        if (selectedValue == null) return true;
        return switch (filter) {
            case TYPE -> v.getType().equals(selectedValue);
            case STATUS -> v.getStatus().equals(selectedValue);
        };
    }

    private String toRgbString(Color color) {
        return String.format("rgb(%d,%d,%d)",
            (int) (color.getRed() * 255),
            (int) (color.getGreen() * 255),
            (int) (color.getBlue() * 255));
    }
}
