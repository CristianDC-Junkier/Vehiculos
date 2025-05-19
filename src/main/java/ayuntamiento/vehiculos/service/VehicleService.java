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

        /*vehicleList.add(new Vehicle("1234ABC", "Peugeot", "308", "Propio", "09/2026", "06/09/2030"));
        vehicleList.add(new Vehicle("5678DEF", "Ford", "Focus", "Alquilado", "03/2025", "15/08/2027"));
        vehicleList.add(new Vehicle("9012GHI", "Toyota", "Corolla", "Prestado", "11/2024", "01/01/2026"));
        vehicleList.add(new Vehicle("3456JKL", "Renault", "Clio", "Propio", "07/2025", "20/11/2028"));
        vehicleList.add(new Vehicle("7890MNO", "Volkswagen", "Golf", "Alquilado", "05/2026", "10/10/2029"));
        vehicleList.add(new Vehicle("1122PQR", "Seat", "Ibiza", "Prestado", "12/2023", "05/03/2025"));
        vehicleList.add(new Vehicle("3344STU", "Citroën", "C3", "Propio", "08/2027", "12/12/2031"));
        vehicleList.add(new Vehicle("5566VWX", "Hyundai", "i30", "Prestado", "04/2025", "03/07/2026"));
        vehicleList.add(new Vehicle("7788YZA", "Kia", "Ceed", "Alquilado", "06/2024", "09/09/2025"));
        vehicleList.add(new Vehicle("9900BCD", "Nissan", "Micra", "Propio", "10/2026", "11/11/2029"));*/

    }

    public Vehicle save(Vehicle vehicule) {
        // Verifica si el vehiculo ya está en la lista antes de guardarlo
        boolean vehicleExists = vehicleList.stream()
                .anyMatch(vehicle -> vehicle.getNameplate() == vehicule.getNameplate());  // Comparación con "=="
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
        // Verifica si el vehiculo ya está en la lista antes de guardarlo
        boolean vehicleExists = vehicleList.stream()
                .anyMatch(vehicle -> vehicle.getNameplate() == vehicule.getNameplate());  // Comparación con "=="
        if (vehicleExists) {
            // El vehiculo ya existe en la lista, puedes decidir qué hacer aquí (por ejemplo, devolver un mensaje o actualizar el usuario)
            return null; // O puedes lanzar una excepción si prefieres que sea un error
        }
        // Si no existe, lo agrega a la lista y luego guarda en la base de datos
        vehicleDAO.modify(vehicule);  // Modifica el vehiculo en la base de datos
        for (int i = 0; i < vehicleList.size(); i++) {
            if (vehicleList.get(i).getId() == vehicule.getId()) {
                vehicleList.set(i, vehicule);
            }
        }
        return vehicule;
    }

    public boolean delete(Vehicle vehicule) {
        boolean deleted = vehicleDAO.delete(vehicule);  // Elimina el vehiculo
        if (deleted) {
            vehicleList.remove(vehicule);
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
