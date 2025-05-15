package ayuntamiento.vehiculos.service;

import ayuntamiento.vehiculos.dao.VehicleDAO;
import ayuntamiento.vehiculos.model.Vehicle;

import java.util.List;

public class VehicleService {

    private final VehicleDAO vehiculoDAO = new VehicleDAO();
    private final static List<Vehicle> listVehicles;

    // Bloque de inicialización estático para cargar los vehiculos solo una vez
    static {
        listVehicles = new VehicleDAO().findAll();  // Carga los vehiculos al iniciar

        listVehicles.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        listVehicles.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        listVehicles.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        listVehicles.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        listVehicles.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        listVehicles.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        listVehicles.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        listVehicles.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        listVehicles.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        listVehicles.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        listVehicles.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        listVehicles.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        listVehicles.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        listVehicles.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        listVehicles.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        listVehicles.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        listVehicles.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        listVehicles.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        listVehicles.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        listVehicles.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        listVehicles.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        listVehicles.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        listVehicles.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        listVehicles.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        listVehicles.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        listVehicles.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        listVehicles.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        listVehicles.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        listVehicles.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        listVehicles.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        listVehicles.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        listVehicles.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        listVehicles.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        listVehicles.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        listVehicles.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        listVehicles.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        listVehicles.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        listVehicles.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        listVehicles.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        listVehicles.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
    }

    public Vehicle registrarVehiculo(Vehicle vehiculo) {
        // Verifica si el usuario ya está en la lista antes de guardarlo
        boolean vehicleExists = listVehicles.stream()
                .anyMatch(vehicle -> vehicle.getId() == vehiculo.getId());  // Comparación con "=="
        if (vehicleExists) {
            // El vehiculo ya existe en la lista, puedes decidir qué hacer aquí (por ejemplo, devolver un mensaje o actualizar el usuario)
            return null; // O puedes lanzar una excepción si prefieres que sea un error
        }
        // Si no existe, lo agrega a la lista y luego guarda en la base de datos
        listVehicles.add(vehiculo);
        vehiculoDAO.save(vehiculo);
        return vehiculo;
    }

    public Vehicle modify(Vehicle vehiculo) {
        vehiculoDAO.modify(vehiculo);  // Modifica el vehiculo en la base de datos
        return vehiculo;
    }

    public boolean delete(Vehicle entity) {
        boolean deleted = vehiculoDAO.delete(entity);  // Elimina el vehiculo
        if (deleted) {
        }
        return deleted;
    }

    public List<Vehicle> findAll() {
        return listVehicles;  // Devuelve la lista de vehiculos
    }
}
