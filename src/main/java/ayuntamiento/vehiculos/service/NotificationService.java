package ayuntamiento.vehiculos.service;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

import ayuntamiento.vehiculos.model.Notification;
import ayuntamiento.vehiculos.model.Vehicle;
import java.time.Period;

/**
 *
 * @author Ramón Iglesias
 */
public class NotificationService {

    private final static VehicleService vehicleS;
    private static final List<Notification> notificationsList;
    private static List<Vehicle> vehiclesList;

    static {
        vehicleS = new VehicleService();
        notificationsList = new ArrayList<Notification>();
    }

    public NotificationService() {
        vehiclesList = vehicleS.findAll();
        for (Vehicle vehicle : vehiclesList) {
            String warning = getNotificationCategory(vehicle.getItvDate());
            if (warning != null) {
                notificationsList.add(new Notification("ITV", warning, vehicle.getMatricula()));
            }
        }
    }

    public List<Notification> getNotificationsList() {
        return notificationsList;
    }

    private String getNotificationCategory(LocalDate futureDate) {
        LocalDate today = LocalDate.now();
        if (futureDate == null) {
            return null;
        }

        if (futureDate.isBefore(today)) {
            return "Vencida";
        }

        Period period = Period.between(today, futureDate);
        int totalMonths = period.getYears() * 12 + period.getMonths();

        if (totalMonths <= 1) {
            return "Vence en 1 mes o menos";
        } else if (totalMonths <= 3) {
            return "Vence en 3 meses o menos";
        } else if (totalMonths <= 6) {
            return "Vence en 6 meses o menos";
        } else {
            return null; // Más de 6 meses, no notificar
        }
    }

}
