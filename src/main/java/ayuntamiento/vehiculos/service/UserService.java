package ayuntamiento.vehiculos.service;

import ayuntamiento.vehiculos.dao.UserDAO;
import ayuntamiento.vehiculos.model.User;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author Cristian
 */
public class UserService implements IService<User> {

    private final UserDAO userDAO = new UserDAO();
    private final static List<User> UsersList;

    // Bloque de inicialización estático para cargar los usuarios solo una vez
    static {
        UsersList = new UserDAO().findAll();  // Carga los usuarios al iniciar
    }

    @Override
    public User save(User entity) {
        // Verifica si el usuario ya está en la lista antes de guardarlo
        boolean userExists = UsersList.stream()
                .anyMatch(user -> user.getId() == entity.getId());  // Comparación con "=="
        if (userExists) {
            // El usuario ya existe en la lista, puedes decidir qué hacer aquí (por ejemplo, devolver un mensaje o actualizar el usuario)
            return null; // O puedes lanzar una excepción si prefieres que sea un error
        }
        // Si no existe, lo agrega a la lista y luego guarda en la base de datos
        UsersList.add(entity);
        userDAO.save(entity);  // Guarda el usuario en la base de datos
        return entity;
    }

    @Override
    public User modify(User entity) {
        userDAO.modify(entity);  // Modifica el usuario en la base de datos
        return entity;
    }

    @Override
    public boolean delete(Long id) {
        boolean deleted = userDAO.delete(id);  // Elimina el usuario
        if (deleted) {
        }
        return deleted;
    }

    @Override
    public Optional<User> findById(Long id) {
        return userDAO.findById(id);  // Busca el usuario por ID
    }

    @Override
    public Optional<User> findByType(int type) {
        return userDAO.findByType(type);  // Busca usuarios por tipo
    }

    @Override
    public List<User> findAll() {
        return UsersList;  // Devuelve la lista de usuarios
    }

    @Override
    public List<User> findAllByType(int type) {
        return userDAO.findAllByType(type);  // Busca usuarios por tipo en el DAO
    }
}
