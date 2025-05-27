package ayuntamiento.vehiculos.controller;

import ayuntamiento.vehiculos.model.Vehicle;
import ayuntamiento.vehiculos.model.Vehicle.VehicleStatus;
import ayuntamiento.vehiculos.model.Vehicle.VehicleType;
import ayuntamiento.vehiculos.service.VehicleService;
import java.net.URL;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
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
 * SIN HACER
 * 
 * @author Cristian Delgado Cruz
 * @since 2025-05-14
 * @version 1.3
 */
public class StadisticsController extends BaseController implements Initializable {

    @FXML
    private PieChart pieChart;
    @FXML
    private StackedBarChart<String, Number> ITV_RentSBC;
    @FXML
    private StackedBarChart<String, Number> insuranceSBC;

    @FXML
    private Label chooseVehicles;
    @FXML
    private ToggleButton filterTBC;

    @FXML
    private Label totalVehicles;
    @FXML
    private Label kmVehicles;
    @FXML
    private Label lastcheckVehicles;
    @FXML
    private Label useVehicles;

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

        pieChartConf(listVehicles);
        insuranceConfig(listVehicles);
        itv_rentConfig(listVehicles);
        rechargeLabels();
    }

    //*****************//
    //**SEGUROS CHART**//
    //*****************//
    private void insuranceConfig(List<Vehicle> list) {
        insuranceSBC.setAnimated(false);

        Function<Vehicle, ?> classifier = getClassifierByFilter(filter);
        List<String> categories = CATEGORIES;

        Map<String, Map<String, Integer>> dataMap = new HashMap<>();

        for (Vehicle v : list) {
            Object keyObj = classifier.apply(v);
            if (keyObj == null) {
                continue;
            }

            String key = keyObj.toString();

            String cat = categories.get(getCategoryByDate(v.getInsuranceDate()));

            dataMap
                    .computeIfAbsent(key, k -> new HashMap<>())
                    .merge(cat, 1, Integer::sum);
        }

        List<XYChart.Series<String, Number>> seriesList = new ArrayList<>();

        for (String key : dataMap.keySet()) {
            Map<String, Integer> counts = dataMap.getOrDefault(key, Collections.emptyMap());

            boolean hasData = counts.values().stream().anyMatch(count -> count > 0);
            if (!hasData) {
                continue;
            }

            XYChart.Series<String, Number> series = new XYChart.Series<>();
            series.setName(key);

            for (String cat : categories) {
                int value = counts.getOrDefault(cat, 0);
                series.getData().add(new XYChart.Data<>(cat, value));
            }

            seriesList.add(series);
        }

        insuranceSBC.getData().setAll(seriesList);

        insuranceSBC.setAnimated(true);

        insuranceColor();
    }

    private void insuranceColor() {
        Platform.runLater(() -> {
            int index = 0;
            for (XYChart.Series<String, Number> series : insuranceSBC.getData()) {
                Color color = COLORS[index % COLORS.length];
                String rgb = toRgbString(color);
                String seriesStyle = "-fx-bar-fill: " + rgb + ";";

                for (XYChart.Data<String, Number> data : series.getData()) {
                    Node node = data.getNode();
                    if (node != null) {
                        node.setStyle(seriesStyle);

                        String type = series.getName();
                        node.setOnMouseClicked(e -> onFilterValueClick(type));
                    }
                }

                insuranceColorLegend(series.getName(), rgb);
                index++;
            }
        });
    }

    private void insuranceColorLegend(String label, String rgb) {
        for (Node legend : insuranceSBC.lookupAll("Label.chart-legend-item")) {
            if (legend instanceof Label labelNode) {
                if (label.equals(labelNode.getText())) {
                    Node symbol = labelNode.getGraphic();
                    if (symbol != null) {
                        symbol.setStyle("-fx-background-color: " + rgb + ";");
                    }
                }
            }
        }
    }

    //******************//
    //**STAKEDBARCHART**//
    //******************//
    private void itv_rentConfig(List<Vehicle> list) {
        ITV_RentSBC.setAnimated(false);

        // Obtener función clasificadora según el filtro
        Function<Vehicle, ?> classifier = getClassifierByFilter(filter);

        // Usamos categorías genéricas (pueden venir de algún lugar, o parametrizar)
        List<String> categories = CATEGORIES; // o pasa esto como parámetro

        // Map<Clave de agrupación, Map<Categoría, Cuenta>>
        Map<String, Map<String, Integer>> dataMap = new HashMap<>();

        for (Vehicle v : list) {
            Object keyObj = classifier.apply(v);
            if (keyObj == null) {
                continue;
            }

            String key = keyObj.toString();

            // Aquí calculamos la categoría según fecha o cualquier criterio
            String cat = CATEGORIES.get(getCategoryByDate(v.getItv_RentDate()));

            dataMap
                    .computeIfAbsent(key, k -> new HashMap<>())
                    .merge(cat, 1, Integer::sum);
        }

        List<XYChart.Series<String, Number>> seriesList = new ArrayList<>();

        // Para cada clave (tipo, estado, etc.) en dataMap, crear series
        for (String key : dataMap.keySet()) {
            Map<String, Integer> counts = dataMap.getOrDefault(key, Collections.emptyMap());

            boolean hasData = counts.values().stream().anyMatch(count -> count > 0);
            if (!hasData) {
                continue;
            }

            XYChart.Series<String, Number> series = new XYChart.Series<>();
            series.setName(key);

            for (String cat : categories) {
                int value = counts.getOrDefault(cat, 0);
                series.getData().add(new XYChart.Data<>(cat, value));
            }

            seriesList.add(series);
        }

        ITV_RentSBC.getData().setAll(seriesList);

        ITV_RentSBC.setAnimated(true);

        itv_rentColor();
    }

    private void itv_rentColor() {
        Platform.runLater(() -> {
            int index = 0;
            for (XYChart.Series<String, Number> series : ITV_RentSBC.getData()) {
                Color color = COLORS[index % COLORS.length];
                String rgb = toRgbString(color);
                String seriesStyle = "-fx-bar-fill: " + rgb + ";";

                for (XYChart.Data<String, Number> data : series.getData()) {
                    Node node = data.getNode();
                    if (node != null) {
                        node.setStyle(seriesStyle);

                        String type = series.getName();
                        node.setOnMouseClicked(e -> onFilterValueClick(type));
                    }
                }

                itv_rentColorLegend(series.getName(), rgb);
                index++;
            }
        });
    }

    private void itv_rentColorLegend(String label, String rgb) {
        for (Node legend : ITV_RentSBC.lookupAll("Label.chart-legend-item")) {
            if (legend instanceof Label labelNode) {
                if (label.equals(labelNode.getText())) {
                    Node symbol = labelNode.getGraphic();
                    if (symbol != null) {
                        symbol.setStyle("-fx-background-color: " + rgb + ";");
                    }
                }
            }
        }
    }

    //************//
    //**PIECHART**//
    //************//
    private void pieChartConf(List<Vehicle> list) {
        Function<Vehicle, ?> classifier = getClassifierByFilter(filter);
        Map<?, Integer> counts = countBy(classifier, list);

        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();

        for (Map.Entry<?, Integer> entry : counts.entrySet()) {
            String label = entry.getKey().toString();
            pieChartData.add(new PieChart.Data(label, entry.getValue()));
        }

        pieChart.setData(pieChartData);
        pieChart.setLegendVisible(true);

        colorPieChartSlices(COLORS);
    }

    private void colorPieChartSlices(Color[] colors) {
        Platform.runLater(() -> {
            int index = 0;
            for (PieChart.Data data : pieChart.getData()) {
                Node node = data.getNode();
                if (node != null && index < colors.length) {
                    String rgb = toRgbString(colors[index]);

                    node.setStyle("-fx-pie-color: " + rgb + ";");
                    data.getNode().setStyle("-fx-pie-color: " + rgb + ";");

                    final String type = data.getName();
                    node.setOnMouseClicked(e -> onFilterValueClick(type));

                    colorPieChartLegend(type, rgb);
                    index++;
                }
            }
        });
    }

    private void colorPieChartLegend(String label, String rgb) {
        for (Node legend : pieChart.lookupAll("Label.chart-legend-item")) {
            if (legend instanceof javafx.scene.control.Label labelNode) {
                if (labelNode.getText().equals(label)) {
                    Node symbol = labelNode.getGraphic();
                    if (symbol != null) {
                        symbol.setStyle("-fx-background-color: " + rgb + ";");
                    }
                }
            }
        }
    }

    //************//
    //***LABELS***//
    //************//
    private void rechargeLabels() {
        int filteredVehiclesCount = 0;
        int totalKms = 0;
        int lastcheckCount = 0;
        int useVehiclesCount = 0;

        for (Vehicle v : listVehicles) {
            boolean matches = matchesFilter(v);

            if (matches) {
                filteredVehiclesCount++;
                totalKms += v.getKms_last_check();
            }

            if (matches) {
                LocalDate checkDate = v.getLast_CheckDate();
                int category = getCategoryByDate(checkDate);
                if (category == 0 || category == 1) {
                    lastcheckCount++;
                }

                if (!v.getDestination().isBlank() && !v.getAllocation().isBlank()) {
                    useVehiclesCount++;
                }
            }
        }

        int averageKms = filteredVehiclesCount > 0 ? totalKms / filteredVehiclesCount : 0;
        int percentLastCheck = filteredVehiclesCount > 0 ? Math.round((float) lastcheckCount / filteredVehiclesCount * 100) : 0;
        int percentUse = filteredVehiclesCount > 0 ? Math.round((float) useVehiclesCount / filteredVehiclesCount * 100) : 0;

        totalVehicles.setText(String.valueOf(filteredVehiclesCount));
        kmVehicles.setText(String.valueOf(averageKms));
        lastcheckVehicles.setText(percentLastCheck + "%");
        useVehicles.setText(percentUse + "%");
    }

    @FXML
    //************//
    //****UTIL****//
    //************//
    private void onFilterValueClick(String valueStr) {
        // Si ya está seleccionado el mismo valor, se deselecciona y muestra todo
        if (selectedValue != null && valueStr.equals(selectedValue.toString())) {
            selectedValue = null;
            pieChartConf(listVehicles);
            insuranceConfig(listVehicles);
            itv_rentConfig(listVehicles);
            chooseVehicles.setText("Todos los Vehículos");
        } else {
            // Cambiar el selectedValue según el filtro activo
            switch (filter) {
                case TYPE -> {
                    selectedValue = VehicleType.valueOf(valueStr);
                    chooseVehicles.setText("Vehículos - " + valueStr);
                }
                case STATUS -> {
                    selectedValue = VehicleStatus.valueOf(valueStr.replace(' ', '_'));
                    chooseVehicles.setText("Vehículos - " + valueStr);
                }
                default -> {
                    chooseVehicles.setText("Todos los Vehículos");
                    selectedValue = null;
                    pieChartConf(listVehicles);
                    insuranceConfig(listVehicles);
                    itv_rentConfig(listVehicles);
                    return;
                }

            }

            // Filtrar la lista según filtro activo y valor seleccionado
            List<Vehicle> filtered = listVehicles.stream()
                    .filter(v -> {
                        return switch (filter) {
                            case TYPE ->
                                v.getType().equals(selectedValue);
                            case STATUS ->
                                v.getStatus().equals(selectedValue);
                            default ->
                                true;
                        };
                    })
                    .collect(Collectors.toList());

            // Actualizar gráficas con la lista filtrada
            pieChartConf(filtered);
            insuranceConfig(filtered);
            itv_rentConfig(filtered);
        }
        rechargeLabels();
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
        pieChartConf(listVehicles);
        insuranceConfig(listVehicles);
        itv_rentConfig(listVehicles);
        rechargeLabels();
    }

    private int getCategoryByDate(LocalDate date) {
        if (date == null) {
            return 4;
        }

        long days = Math.abs(ChronoUnit.DAYS.between(LocalDate.now(), date));

        if (days > 730) {
            return 0;
        } else if (days > 365) {
            return 1;
        } else if (days > 180) {
            return 2;
        } else {
            return 3;
        }
    }

    private Function<Vehicle, ?> getClassifierByFilter(VehicleFilter filter) {
        return switch (filter) {
            case STATUS ->
                Vehicle::getStatus;
            case TYPE ->
                Vehicle::getType;
        };
    }

    private boolean matchesFilter(Vehicle v) {
        if (selectedValue == null) {
            return true;
        }
        return switch (filter) {
            case TYPE ->
                v.getType().equals(selectedValue);
            case STATUS ->
                v.getStatus().equals(selectedValue);
        };
    }

    private static <T> Map<T, Integer> countBy(Function<Vehicle, T> classifier, List<Vehicle> list) {
        Map<T, Integer> countMap = new HashMap<>();
        for (Vehicle v : list) {
            T key = classifier.apply(v);
            countMap.put(key, countMap.getOrDefault(key, 0) + 1);
        }
        return countMap;
    }

    private String toRgbString(Color color) {
        return String.format("rgb(%d,%d,%d)",
                (int) (color.getRed() * 255),
                (int) (color.getGreen() * 255),
                (int) (color.getBlue() * 255));
    }

}
