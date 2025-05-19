package ayuntamiento.vehiculos.model;


/**
 *
 * @author Ramón Iglesias
 */
public class Notification {
    
    private String numberplate;
    private String brand;
    private String model;
    private String type;
    private String warning;

    public Notification() {}

    public Notification(String numberplate, String brand, String model, String type, String warning) {
        this.numberplate = numberplate;
        this.brand = brand;
        this.model = model;
        this.type = type;
        this.warning = warning;
    }

    
    public String getNumberplate() { return numberplate; }
    public void setNumberplate(String matricula) { this.numberplate = matricula; }

    public String getBrand() { return brand; }
    public void setBrand(String marca) { this.brand = marca; }

    public String getModel() { return model; }
    public void setModel(String modelo) { this.model = modelo; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getWarning() { return warning; }
    public void setWarning(String warning) { this.warning = warning; }


}


