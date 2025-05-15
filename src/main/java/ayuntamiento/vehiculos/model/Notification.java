
package ayuntamiento.vehiculos.model;

/**
 *
 * @author Ramón Iglesias
 */
public class Notification {
    
    private String tipo;
    private String aviso;
    private String matricula;
    
    public Notification(){
        
    }
    
    public Notification(String tipo, String aviso, String matricula){
        this.tipo = tipo;
        this.aviso = aviso;
        this.matricula = matricula;
    }
    
    public String getTipo(){ return tipo; }
    public void setTipo(String tipo){ this.tipo = tipo; }
    
    public String getAviso(){ return aviso; }
    public void setAviso(String aviso){ this.aviso = aviso; }
    
    public String getMatricula(){ return matricula; }
    public void setMatricula(String tipo){ this.matricula = matricula; }
}
