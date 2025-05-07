package ayuntamiento.vehiculos.service;

import ayuntamiento.vehiculos.dao.VehicleDAO;
import ayuntamiento.vehiculos.model.Vehicle;

import java.sql.SQLException;
import java.util.List;

public class VehicleService {
    private final VehicleDAO vehiculoDAO = new VehicleDAO();

    public List<Vehicle> listarVehiculos() {
        try {
            return vehiculoDAO.obtenerTodos();
        } catch (SQLException e) {
            e.printStackTrace();
            return List.of(); // Lista vacía en caso de error
        }
    }

    public boolean registrarVehiculo(String matricula, String marca, String modelo) {
        Vehicle vehiculo = new Vehicle(matricula, marca, modelo);
        try {
            vehiculoDAO.insertar(vehiculo);
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
