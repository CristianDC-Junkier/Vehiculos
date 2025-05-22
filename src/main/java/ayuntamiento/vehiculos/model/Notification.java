package ayuntamiento.vehiculos.model;

import ayuntamiento.vehiculos.model.Vehicle.VehicleStatus;
import ayuntamiento.vehiculos.model.Vehicle.VehicleType;

/**
 * Clase entidad que se utiliza para guardar 
 * las notificaciones sobre los coches sin ITV
 * Alquiler o Seguro
 * 
 * @author Ramón Iglesias
 * @since 2025-05-12
 * @version 1.1
 */
public class Notification {
    
    private String numberplate;
    private String vehicle;
    private Vehicle.VehicleType type;
    private String warning;

    public Notification() {}

    public Notification(String numberplate, String vehicle, int type, String warning) {
        this.numberplate = numberplate;
        this.vehicle = vehicle;
        this.type = VehicleType.values()[type];
        this.warning = warning;
    }

    
    public String getNumberplate() { return numberplate; }
    public void setNumberplate(String matricula) { this.numberplate = matricula; }

    public String getVehicle() { return vehicle; }
    public void setVehicle(String vehicle) { this.vehicle = vehicle; }

    public VehicleType getType() { return type; }
    public void setType(int type) { this.type = VehicleType.values()[type]; }

    public String getWarning() { return warning; }
    public void setWarning(String warning) { this.warning = warning; }


}


