package ayuntamiento.vehiculos.service;

import ayuntamiento.vehiculos.dao.VehicleDAO;
import ayuntamiento.vehiculos.model.Vehicle;

import java.sql.SQLException;
import java.util.List;

public class VehicleService {
    private final VehicleDAO vehiculoDAO = new VehicleDAO();
    private final static List<Vehicle> listavehiculos;


    // Bloque de inicialización estático para cargar los vehiculos solo una vez
    static {
        listavehiculos = new VehicleDAO().findAll();  // Carga los vehiculos al iniciar
    }

    public Vehicle registrarVehiculo(Vehicle vehiculo) {
        // Verifica si el usuario ya está en la lista antes de guardarlo
        boolean vehicleExists = listavehiculos.stream()
                .anyMatch(vehicle -> vehicle.getId() == vehiculo.getId());  // Comparación con "=="
        if (vehicleExists) {
            // El vehiculo ya existe en la lista, puedes decidir qué hacer aquí (por ejemplo, devolver un mensaje o actualizar el usuario)
            return null; // O puedes lanzar una excepción si prefieres que sea un error
        }
        // Si no existe, lo agrega a la lista y luego guarda en la base de datos
        listavehiculos.add(vehiculo);
        vehiculoDAO.save(vehiculo);
        return vehiculo;
    }
    
    public Vehicle modify(Vehicle vehiculo) {
        vehiculoDAO.modify(vehiculo);  // Modifica el vehiculo en la base de datos
        return vehiculo;
    }

    public boolean delete(Long id) {
        boolean deleted = vehiculoDAO.delete(id);  // Elimina el vehiculo
        if (deleted) {
        }
        return deleted;
    }
    
    public List<Vehicle> findAll() {
        return listavehiculos;  // Devuelve la lista de vehiculos
    }
}
