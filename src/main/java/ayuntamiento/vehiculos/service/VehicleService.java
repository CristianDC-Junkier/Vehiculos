package ayuntamiento.vehiculos.service;

import ayuntamiento.vehiculos.dao.VehicleDAO;
import ayuntamiento.vehiculos.model.Vehicle;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import java.util.List;
import java.util.stream.Collectors;

public class VehicleService {

    private static final VehicleDAO vehicleDAO;
    private static List<Vehicle> vehicleList;

    // Bloque de inicialización estático para cargar los vehiculos solo una vez
    static {
        vehicleDAO = new VehicleDAO();
        vehicleList = vehicleDAO.findAll();
        
/*
        vehicleList.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        vehicleList.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        vehicleList.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        vehicleList.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        vehicleList.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        vehicleList.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        vehicleList.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        vehicleList.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        vehicleList.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        vehicleList.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        vehicleList.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        vehicleList.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        vehicleList.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        vehicleList.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        vehicleList.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        vehicleList.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        vehicleList.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        vehicleList.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        vehicleList.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        vehicleList.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        vehicleList.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        vehicleList.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        vehicleList.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        vehicleList.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        vehicleList.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        vehicleList.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        vehicleList.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        vehicleList.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        vehicleList.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        vehicleList.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        vehicleList.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        vehicleList.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        vehicleList.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        vehicleList.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        vehicleList.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));
        vehicleList.add(new Vehicle("1234ABC", "Peugeot", "Alquilado", "09/2040"));
        vehicleList.add(new Vehicle("4567ABC", "Peugeot", "Prestado", "10/2025"));
        vehicleList.add(new Vehicle("7899ABC", "Peugeot", "Propio", "08/2026"));
        vehicleList.add(new Vehicle("9999ABC", "Citroen", "Propio", "10/2027"));
        vehicleList.add(new Vehicle("0000ABC", "Seat", "Alquilado", "03/2026"));*/
    }

    public Vehicle save(Vehicle vehicule) {
        // Verifica si el usuario ya está en la lista antes de guardarlo
        boolean vehicleExists = vehicleList.stream()
                .anyMatch(vehicle -> vehicle.getId() == vehicule.getId());  // Comparación con "=="
        if (vehicleExists) {
            // El vehiculo ya existe en la lista, puedes decidir qué hacer aquí (por ejemplo, devolver un mensaje o actualizar el usuario)
            return null; // O puedes lanzar una excepción si prefieres que sea un error
        }
        // Si no existe, lo agrega a la lista y luego guarda en la base de datos
        vehicleList.add(vehicule);
        vehicleDAO.save(vehicule);
        return vehicule;
    }

    public Vehicle modify(Vehicle vehicule) {
        vehicleDAO.modify(vehicule);  // Modifica el vehiculo en la base de datos
        return vehicule;
    }

    public boolean delete(Vehicle vehicule) {
        boolean deleted = vehicleDAO.delete(vehicule);  // Elimina el vehiculo
        if (deleted) {
        }
        return deleted;
    }

    public List<Vehicle> findAll() {
        return vehicleList;  // Devuelve la lista de vehiculos
    }

    public List<Vehicle> findByType(String type) {
        return vehicleList.stream()
                .filter(v -> v.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    public List<Vehicle> findByWarning() {
        LocalDate today = LocalDate.now();

        return vehicleList.stream()
                .filter(v -> {
                    LocalDate itvDate = v.getItvDate();
                    LocalDate seguroDate = v.getInsuranceDate(); // Asegúrate de tener este método en Vehicle

                    boolean itvWarning = itvDate != null && ChronoUnit.DAYS.between(today, itvDate) <= 186;
                    boolean seguroWarning = seguroDate != null && ChronoUnit.DAYS.between(today, seguroDate) <= 186;

                    return itvWarning || seguroWarning;
                })
                .collect(Collectors.toList());
    }

    public void rechargeList() {
        vehicleList = vehicleDAO.findAll();
    }

}
