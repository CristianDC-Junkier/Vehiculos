package ayuntamiento.vehiculos.service;

import ayuntamiento.vehiculos.dao.VehicleDAO;
import ayuntamiento.vehiculos.model.Vehicle;

import java.util.List;

public class VehicleService {
    private final VehicleDAO vehiculoDAO = new VehicleDAO();
    private final static List<Vehicle> listavehiculos;


    // Bloque de inicialización estático para cargar los vehiculos solo una vez
    static {
        listavehiculos = new VehicleDAO().findAll();  // Carga los vehiculos al iniciar
        
        /*listavehiculos.add(new Vehicle("1234ABC", "Peugeot", "306", "2025-08-13"));
        listavehiculos.add(new Vehicle("4567ABC", "Peugeot", "307", "2024-08-13"));
        listavehiculos.add(new Vehicle("7899ABC", "Peugeot", "308", "2025-07-13"));
        listavehiculos.add(new Vehicle("9999ABC", "Citroen", "C5", "2025-06-13"));
        listavehiculos.add(new Vehicle("0000ABC", "Seat", "Pandilla", "2025-11-13"));*/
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
