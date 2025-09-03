package ayuntamiento.vehiculos.model;

/**
 * Clase entidad que se encarga de los usuarios
 * 
 * @author Cristian Delgado Cruz
 * @since 2025-05-08
 * @version 1.0
 */
public class User {

    private long id;
    private UserType type;
    private String username;
    private String password;

    public enum UserType {
        TRABAJADOR,
        ADMINISTRADOR,
        SUPERADMIN
    }

    public User() {
    }

    public User(int tipo, String username, String contrasena) {
        this.type = UserType.values()[tipo];
        this.username = username;
        this.password = contrasena;
    }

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
