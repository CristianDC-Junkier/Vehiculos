/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ayuntamiento.vehiculos.model;

/**
 *
 * @author Ramón Iglesias
 */
public class Notification {
    
    private String tipo;
    private int meses;
    private String matricula;
    
    public Notification(){
        
    }
    
    public Notification(String tipo, int meses, String matricula){
        this.tipo = tipo;
        this.meses = meses;
        this.matricula = matricula;
    }
    
    public String getTipo(){ return tipo; }
    public void setTipo(String tipo){ this.tipo = tipo; }
    
    public int getMeses(){ return meses; }
    public void setMeses(String tipo){ this.meses = meses; }
    
    public String getMatricula(){ return matricula; }
    public void setMatricula(String tipo){ this.matricula = matricula; }
}
