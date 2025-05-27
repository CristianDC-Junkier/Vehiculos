package ayuntamiento.vehiculos.service;

import ayuntamiento.vehiculos.dao.VehicleDAO;
import ayuntamiento.vehiculos.model.Vehicle;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase que se encarga de dar a los controladores acceso a los vehiculos
 * siendo el servicio especifico de ello.
 *
 * @author Cristian Delgado Cruz
 * @since 2025-05-12
 * @version 1.3
 */
public class VehicleService {

    private static final VehicleDAO vehicleDAO;
    private static List<Vehicle> vehicleList;

    /* Bloque de inicialización estático para 
    cargar los vehiculos solo una vez */
    static {
        
        
        vehicleDAO = new VehicleDAO();
    }

    public Vehicle save(Vehicle entity) throws SQLException {
        boolean vehicleExists = vehicleList.stream()
                .anyMatch(vehicle -> vehicle.getNumplate().equalsIgnoreCase(entity.getNumplate()));
        if (vehicleExists) {
            return null;
        }
        vehicleList.add(entity);
        vehicleDAO.save(entity);
        return entity;
    }

    public Vehicle modify(Vehicle entity) throws SQLException {
        boolean vehicleExists = vehicleList.stream()
                .anyMatch(vehicle -> vehicle.getNumplate().equalsIgnoreCase(entity.getNumplate())
                && vehicle.getId() != entity.getId());
        if (vehicleExists) {
            return null;
        }
        vehicleDAO.modify(entity);
        for (int i = 0; i < vehicleList.size(); i++) {
            if (vehicleList.get(i).getId() == entity.getId()) {
                vehicleList.set(i, entity);
            }
        }
        return entity;
    }

    public boolean delete(Vehicle entity) throws SQLException {
        boolean deleted;
        deleted = vehicleDAO.delete(entity);
        if (deleted) {
            vehicleList.remove(entity);
        }
        return deleted;
    }

    public List<Vehicle> findAll() {
        return vehicleList;
    }

    public List<Vehicle> findByType(int type) {
        return vehicleList.stream()
                .filter(v -> v.getType().ordinal() == type)
                .collect(Collectors.toList());
    }

    /* FALTA POR EXPLICAR Y HACER LA PARTE DEL LAST CHECK*/
    public List<Vehicle> findByWarning() {
        LocalDate today = LocalDate.now();

        return vehicleList.stream()
                .filter(v -> {
                    LocalDate itvDate = v.getItv_RentDate();
                    LocalDate seguroDate = v.getInsuranceDate();

                    boolean itvWarning = itvDate != null && ChronoUnit.DAYS.between(today, itvDate) <= 186;
                    boolean seguroWarning = seguroDate != null && ChronoUnit.DAYS.between(today, seguroDate) <= 186;

                    return itvWarning || seguroWarning;
                })
                .collect(Collectors.toList());
    }

    public static void rechargeList() throws SQLException {
        vehicleList = vehicleDAO.findAll();
        Vehicle v = new Vehicle(
            "1234ABC",            // numplate
            "Citroën Berlingo",   // vehicle
            "Policía Local",      // destination
            0,                    // type (Propiedad)
            0,                    // status (Buen_Estado)
            "Garaje 3",           // allocation
            103450,               // kms_last_check
            "05/2022",            // last_check (YearMonth string, e.g., "2025-05")
            "02/2025",            // itv_rent
            "31/08/2025"          // insurance (LocalDate string)
        );

        vehicleList.add(v);

    }

}
