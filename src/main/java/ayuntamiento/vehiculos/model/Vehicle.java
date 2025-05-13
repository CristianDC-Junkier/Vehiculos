
package ayuntamiento.vehiculos.model;

public class Vehicle {
    private long id;
    private String matricula;
    private String marca;
    private String modelo;
    private String itv;

    // Constructores
    public Vehicle() {}

    public Vehicle(String matricula, String marca, String modelo, String itv) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.itv = itv;
    }

    // Getters y setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    
    public String getItv() { return itv; }
    public void setItv(String itv) { this.itv = itv; }
}


