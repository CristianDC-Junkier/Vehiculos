package ayuntamiento.vehiculos.service;

import ayuntamiento.vehiculos.common.BackupUtil;
import ayuntamiento.vehiculos.common.LoggerUtil;
import ayuntamiento.vehiculos.common.SecurityUtil;
import ayuntamiento.vehiculos.dao.UserDAO;
import ayuntamiento.vehiculos.exception.LoginException;
import ayuntamiento.vehiculos.model.User;
import java.util.List;
import java.util.Optional;

/**
 * Lo unico realizado de esta clase es save y findbycredentials
 *
 * @author Cristian
 * @version 1.0
 * @since 2025-05-09
 */
public class UserService {

    private final UserDAO usuarioDAO = new UserDAO();
    private static List<User> usuariosList;
    private static User userLog;

    public UserService() {
        usuariosList = new UserDAO().findAll();
    }

    public static User getUsuarioLog() {
        return userLog;
    }

    public static void setUsuarioLog(User usuarioLog) {
        UserService.userLog = usuarioLog;
    }

    public User save(User entity) {
        boolean userExists = usuariosList.stream()
                .anyMatch(user -> user.getUsuario() == entity.getUsuario());
        if (userExists) {
            return null;
        }
        //Hash de contraseña
        entity.setContraseña(SecurityUtil.hashPassword(entity.getContrasena()));
        usuariosList.add(entity);
        usuarioDAO.save(entity);
        return entity;
    }

    public User modify(User entity) {
        boolean userExists = usuariosList.stream()
                .anyMatch(user -> user.getUsuario() == entity.getUsuario());
        if (userExists) {
            return null;
        }
        //Hash de contraseña
        entity.setContraseña(SecurityUtil.hashPassword(entity.getContrasena()));
        usuarioDAO.modify(entity);
        for(int i = 0; i<usuariosList.size(); i++){
            if(usuariosList.get(i).getId() == entity.getId())
                usuariosList.set(i, entity);
        }
        return entity;
    }

    public boolean delete(User entity) {
        boolean deleted = usuarioDAO.delete(entity);
        if (deleted) {
            usuariosList.remove(entity);
        }
        return deleted;
    }

    //REALIZADO
    public User findBycredentials(String usuario, String contrasena) throws LoginException {
        User credential = usuariosList.stream()
                .filter(user -> user.getUsuario().equals(usuario))
                .findFirst()
                .orElse(null);
        if (credential == null) {
            throw new LoginException("El Nombre de Usuario no ha sido encontrado", 1000);
        } else {
            if (!SecurityUtil.verifyPassword(contrasena, credential.getContrasena())) {
                throw new LoginException("La Contraseña no es valida", 2000);
            } else {
                userLog = credential;
                if(userLog.getTipo().ordinal() == 0){
                    usuariosList = null;
                }
                LoggerUtil.log("Conectado", userLog);
                BackupUtil.createBackup();
            }
        }
        return userLog;
    }

    public Optional<User> findByType(int type) {
        return usuarioDAO.findByType(type);  // Busca usuarios por tipo
    }

    public List<User> findAll() {
        return usuariosList;  // Devuelve la lista de usuarios
    }

    public List<User> findAllByType(int type) {
        return usuarioDAO.findAllByType(type);  // Busca usuarios por tipo en el DAO
    }
}
