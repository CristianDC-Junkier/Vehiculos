package ayuntamiento.vehiculos.model;

/**
 *
 * @author Cristian
 */
public class User {

    private long id;
    private UserType type;
    private String username;
    private String password;

    //Enumerado
    public enum UserType {
        TRABAJADOR,
        ADMINISTRADOR
    }

    // Constructores
    public User() {
    }

    public User(int tipo, String usuario, String contrasena) {
        this.type = UserType.values()[tipo];
        this.username = usuario;
        this.password = contrasena;
    }

    // Getters y setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public UserType getType() {
        return type;
    }

    public void setTipo(int tipo) {
        this.type = UserType.values()[tipo];
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setContraseña(String contrasena) {
        this.password = contrasena;
    }

}
