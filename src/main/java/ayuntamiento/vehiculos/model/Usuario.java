/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayuntamiento.vehiculos.model;


import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class Usuario {

    private int id;
    
    private String nombre;
    private String contraseña;
    private final BooleanProperty administrador = new SimpleBooleanProperty();

    public Usuario(int id, String nombre, String contraseña, boolean administrador) {
        this.id = id;
        this.nombre = nombre;
        this.contraseña = contraseña;
        this.administrador.set(administrador);
    }

    public Usuario(String nombre, String contraseña, boolean administrador) {
        this.nombre = nombre;
        this.contraseña = contraseña;
        this.administrador.set(administrador);
    }
    
    public Usuario() {}

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getContraseña() { return contraseña; }
    public void setContraseña(String contraseña) { this.contraseña = contraseña; }

    // Usar BooleanProperty en lugar de un boolean
    public boolean isAdministrador() { return administrador.get(); }
    public void setAdministrador(boolean administrador) { this.administrador.set(administrador); }
    public BooleanProperty administradorProperty() { return administrador; }
}

