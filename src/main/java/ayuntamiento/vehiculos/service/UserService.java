package ayuntamiento.vehiculos.service;

import ayuntamiento.vehiculos.dao.UserDAO;
import ayuntamiento.vehiculos.exception.LoginException;
import ayuntamiento.vehiculos.model.User;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author Cristian
 */
public class UserService {

    private final UserDAO usarioDAO = new UserDAO();
    private final static List<User> usuariosList;
    private static User usuarioLog;

    // Bloque de inicialización estático para cargar los usuarios solo una vez
    static {
        usuariosList = new UserDAO().findAll();  // Carga los usuarios al iniciar
    }

    public User save(User entity) {
        // Verifica si el usuario ya está en la lista antes de guardarlo
        boolean userExists = usuariosList.stream()
                .anyMatch(user -> user.getId() == entity.getId());  // Comparación con "=="
        if (userExists) {
            // El usuario ya existe en la lista, puedes decidir qué hacer aquí (por ejemplo, devolver un mensaje o actualizar el usuario)
            return null; // O puedes lanzar una excepción si prefieres que sea un error
        }
        // Si no existe, lo agrega a la lista y luego guarda en la base de datos
        usuariosList.add(entity);
        usarioDAO.save(entity);  // Guarda el usuario en la base de datos
        return entity;
    }

    public User modify(User entity) {
        usarioDAO.modify(entity);  // Modifica el usuario en la base de datos
        return entity;
    }

    public boolean delete(Long id) {
        boolean deleted = usarioDAO.delete(id);  // Elimina el usuario
        if (deleted) {
        }
        return deleted;
    }

    public Optional<User> findBycredentials(String usuario, String contrasena) throws LoginException {
        User credential = usuariosList.stream()
                .filter(user -> user.getUsuario().equals(usuario))
                .findFirst()
                .orElse(null);
        if(credential == null){
            throw new LoginException("El Nombre de Usuario no ha sido encontrado",1000);
        }else{
            if(credential.getContrasena().equals(usuario)){
                throw new LoginException("La Contraseña no es valida", 2000);
            }
            else{
                usuarioLog = credential;
            }
        }
        return null;
    }

    public Optional<User> findByType(int type) {
        return usarioDAO.findByType(type);  // Busca usuarios por tipo
    }

    public List<User> findAll() {
        return usuariosList;  // Devuelve la lista de usuarios
    }

    public List<User> findAllByType(int type) {
        return usarioDAO.findAllByType(type);  // Busca usuarios por tipo en el DAO
    }
}
