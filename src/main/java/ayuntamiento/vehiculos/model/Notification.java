package ayuntamiento.vehiculos.model;


/**
 *
 * @author Ramón Iglesias
 */
public class Notification {
    
    private String matricula;
    private String marca;
    private String modelo;
    private String tipo;
    private String aviso;

    public Notification() {}

    public Notification(String matricula, String marca, String modelo, String tipo, String aviso) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.aviso = aviso;
    }

    
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getAviso() { return aviso; }
    public void setAviso(String aviso) { this.aviso = aviso; }


}


