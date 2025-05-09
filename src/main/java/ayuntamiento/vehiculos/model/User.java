package ayuntamiento.vehiculos.model;

/**
 *
 * @author Cristian
 */
public class User {

    private long id;
    private TipoUsuario tipo;
    private String usuario;
    private String contrasena;

    //Enumerado
    public enum TipoUsuario {
        TRABAJADOR,
        ADMINISTRADOR
    }

    // Constructores
    public User() {
    }

    public User(int tipo, String usuario, String contrasena) {
        this.tipo = TipoUsuario.values()[tipo];
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    // Getters y setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public TipoUsuario getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = TipoUsuario.values()[tipo];
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContraseña(String contrasena) {
        this.contrasena = contrasena;
    }

}
