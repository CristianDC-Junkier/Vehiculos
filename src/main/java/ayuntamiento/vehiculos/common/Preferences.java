package ayuntamiento.vehiculos.common;

/**
 *
 * @author Cristian
 */
// Clase interna para el objeto JSON
public class Preferences {

    private String remember;

    public Preferences(){
        this.remember = "";
    }
    
    public Preferences(String remember) {
        this.remember = remember;
    }

    
    
    public String getRemember() {
        return remember;
    }

    public void setRemember(String remember) {
        this.remember = remember;
    }
}
