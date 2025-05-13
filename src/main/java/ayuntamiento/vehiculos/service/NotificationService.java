/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayuntamiento.vehiculos.service;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

import ayuntamiento.vehiculos.model.Notification;
import ayuntamiento.vehiculos.model.Vehicle;


/**
 *
 * @author Ramón Iglesias
 */
public class NotificationService {
    
    private VehicleService vs = new VehicleService();
    private List<Notification> notificaciones = new ArrayList<>();
    private LocalDate hoy = LocalDate.now();
    private List<Vehicle> vehiculos = vs.findAll();
    
    public List<Notification> generate(){
    
        for(Vehicle vehicle:vehiculos){
            LocalDate itv = LocalDate.parse(vehicle.getItv());
            
            if(hoy.getYear() == itv.getYear()){
                switch(itv.getMonthValue() - hoy.getMonthValue()){
                    case 1:
                        Notification n = new Notification("ITV", 1, vehicle.getMatricula());
                        notificaciones.add(n);
                        break;
                    case 3: 
                        Notification o = new Notification("ITV", 3, vehicle.getMatricula());
                        notificaciones.add(o);
                        break;
                    case 6:
                        Notification t = new Notification("ITV", 6, vehicle.getMatricula());
                        notificaciones.add(t);
                        break;
                    //default:
                }
            }
        }
        return notificaciones;
    }
        
}
