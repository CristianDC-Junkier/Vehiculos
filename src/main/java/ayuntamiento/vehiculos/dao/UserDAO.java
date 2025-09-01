package ayuntamiento.vehiculos.dao;

import ayuntamiento.vehiculos.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que se encarga de hacer la conexión con la base de datos para el manejo
 * de los datos de los usarios
 *
 * @author Cristian Delgado Cruz
 * @since 2025-05-09
 * @version 1.2
 */
public class UserDAO implements IDao<User> {
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    Statement stmt = null;

    @Override
    public User save(User entity) throws SQLException{
        String sql = "INSERT INTO usuarios (tipo, usuario, contrasena) VALUES (?, ?, ?)";

        try {
            conn = SQLiteDataBase.getConnection(); 
                ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, entity.getType().ordinal());
            ps.setString(2, entity.getUsername());
            ps.setString(3, entity.getPassword());

            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("No se pudo insertar el usuario, ninguna fila afectada.");
            }

            try {
                rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    entity.setId(rs.getLong(1));
                } else {
                    throw new SQLException("No se pudo obtener el ID del usuario insertado.");
                }
            }catch (Exception ex) {
            throw new SQLException(ex.getMessage());
        }

        } catch (Exception ex) {
            throw new SQLException(ex.getMessage());
        } finally {
            try {
                rs.close();
            } catch (Exception e) {
                /* Ignored */ }
            try {
                ps.close();
            } catch (Exception e) {
                /* Ignored */ }
            try {
                conn.close();
            } catch (Exception e) {
                /* Ignored */ }
        }

        return entity;
    }

    @Override
    public User modify(User entity) throws SQLException{
        String sql = "UPDATE usuarios SET tipo = ?, usuario = ?, contrasena = ? WHERE id = ?";

        try {
            conn = SQLiteDataBase.getConnection(); 
                PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, entity.getType().ordinal());
            ps.setString(2, entity.getUsername());
            ps.setString(3, entity.getPassword());
            ps.setLong(4, entity.getId());

            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("No se pudo actualizar el usuario, ninguna fila afectada.");
            }

        } catch (Exception ex) {
            throw new SQLException(ex.getMessage());
        } finally {
            try {
                rs.close();
            } catch (Exception e) {
                /* Ignored */ }
            try {
                ps.close();
            } catch (Exception e) {
                /* Ignored */ }
            try {
                conn.close();
            } catch (Exception e) {
                /* Ignored */ }
        }

        return entity;
    }

    @Override
    public boolean delete(User entity) throws SQLException{
        String sql = "DELETE FROM usuarios WHERE id = ?";

        try {
            conn = SQLiteDataBase.getConnection(); 
                ps = conn.prepareStatement(sql);

            ps.setLong(1, entity.getId());
            int affectedRows = ps.executeUpdate();

            return affectedRows > 0;

        } catch (SQLException sqlE) {
            throw new SQLException("No se pudo eliminar el usuario " + entity.getUsername());
        } finally {
            try {
                rs.close();
            } catch (Exception e) {
                /* Ignored */ }
            try {
                ps.close();
            } catch (Exception e) {
                /* Ignored */ }
            try {
                conn.close();
            } catch (Exception e) {
                /* Ignored */ }
        }
    }

    @Override
    public List<User> findAll() throws SQLException{
        List<User> listU = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try {
            conn = SQLiteDataBase.getConnection(); 
                stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                User u = new User(rs.getInt("tipo"),
                        rs.getString("usuario"),
                        rs.getString("contrasena"));
                u.setId(rs.getInt("id"));
                listU.add(u);
            }
        } catch (Exception ex) {
            throw new SQLException("No se pudo recoger la lista de usuarios.");
        } finally {
            try {
                rs.close();
            } catch (Exception e) {
                /* Ignored */ }
            try {
                stmt.close();
            } catch (Exception e) {
                /* Ignored */ }
            try {
                conn.close();
            } catch (Exception e) {
                /* Ignored */ }
        }

        return listU;
    }

}
