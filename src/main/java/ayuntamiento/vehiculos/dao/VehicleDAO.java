package ayuntamiento.vehiculos.dao;

import ayuntamiento.vehiculos.common.CipherUtil;
import ayuntamiento.vehiculos.model.Vehicle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que se encarga de hacer la conexión con la base de datos para el manejo
 * de los datos de los vehiculos
 *
 * @author Ramón Iglesias Granados
 * @since 2025-05-09
 * @version 1.2
 */
public class VehicleDAO implements IDao<Vehicle> {

    @Override
    public Vehicle save(Vehicle entity) throws SQLException {
        String sql = "INSERT INTO vehiculos (numplate, vehicle, destination, type, "
                + "status, allocation, kms_last_check, last_check, itv_rent, insurance) "
                + "VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = SQLiteDataBase.getConnection();

        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, CipherUtil.encrypt(entity.getNumplate()));
            ps.setString(2, CipherUtil.encrypt(entity.getVehicle()));
            ps.setString(3, CipherUtil.encrypt(entity.getDestination()));
            ps.setInt(4, entity.getType().ordinal());
            ps.setInt(5, entity.getStatus().ordinal());
            ps.setString(6, CipherUtil.encrypt(entity.getAllocation()));
            /*Object porque si no, no se come el nulo*/
            ps.setObject(7, entity.getKms_last_check());
            ps.setString(8, CipherUtil.encrypt(entity.getLast_check()));
            ps.setString(9, CipherUtil.encrypt(entity.getItv_rent()));
            ps.setString(10, CipherUtil.encrypt(entity.getInsurance()));
            int affectedRows = ps.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("No se pudo insertar el vehículo, ninguna fila afectada.");
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    entity.setId(rs.getLong(1));
                } else {
                    throw new SQLException("No se pudo obtener el ID del vehículo insertado.");
                }
            }
        } catch (Exception ex) {
            throw new SQLException(ex.getMessage());
        }
        return entity;
    }

    @Override
    public Vehicle modify(Vehicle entity) throws SQLException {
        String sql = "UPDATE vehiculos SET numplate = ?, vehicle = ?, destination = ?, "
                + "type = ?, status = ?, allocation = ?, kms_last_check = ?, last_check = ?, "
                + "itv_rent = ?, insurance = ? WHERE id = ?";
        Connection conn = SQLiteDataBase.getConnection();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, CipherUtil.encrypt(entity.getNumplate()));
            ps.setString(2, CipherUtil.encrypt(entity.getVehicle()));
            ps.setString(3, CipherUtil.encrypt(entity.getDestination()));
            ps.setInt(4, entity.getType().ordinal());
            ps.setInt(5, entity.getStatus().ordinal());
            ps.setString(6, CipherUtil.encrypt(entity.getAllocation()));
            ps.setObject(7, entity.getKms_last_check());
            ps.setString(8, CipherUtil.encrypt(entity.getLast_check()));
            ps.setString(9, CipherUtil.encrypt(entity.getItv_rent()));
            ps.setString(10, CipherUtil.encrypt(entity.getInsurance()));
            ps.setLong(11, entity.getId());

            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("No se pudo actualizar el vehículo,"
                        + " ninguna fila afectada.");
            }
        } catch (Exception ex) {
            throw new SQLException(ex.getMessage());
        }
        return entity;
    }

    @Override
    public boolean delete(Vehicle entity) throws SQLException {
        String sql = "DELETE FROM vehiculos WHERE id = ?";
        Connection conn = SQLiteDataBase.getConnection();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, entity.getId());
            int affectedRows = ps.executeUpdate();

            return affectedRows > 0;

        } catch (Exception ex) {
            throw new SQLException("No se pudo eliminar el vehiculo " + entity.getNumplate());
        }
    }

    @Override
    public List<Vehicle> findAll() throws SQLException {
        List<Vehicle> listV = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos";
        Connection conn = SQLiteDataBase.getConnection();

        try (Statement stmt = conn.createStatement()) {
            try (ResultSet rs = stmt.executeQuery(sql)) {

                while (rs.next()) {
                    Vehicle v = new Vehicle();
                    v.setId(rs.getInt("id"));
                    v.setNumplate(CipherUtil.decrypt(rs.getString("numplate")));
                    v.setVehicle(CipherUtil.decrypt(rs.getString("vehicle")));
                    v.setDestination(CipherUtil.decrypt(rs.getString("destination")));
                    v.setType(rs.getInt("type"));
                    v.setStatus(rs.getInt("status"));
                    v.setAllocation(CipherUtil.decrypt(rs.getString("allocation")));
                    int kms = rs.getInt("kms_last_check");
                    if (rs.wasNull()) {
                        v.setKms_last_check(null);
                    } else {
                        v.setKms_last_check(kms);
                    }
                    v.setLast_check(CipherUtil.decrypt(rs.getString("last_check")));
                    v.setItv_rent(CipherUtil.decrypt(rs.getString("itv_rent")));
                    v.setInsurance(CipherUtil.decrypt(rs.getString("insurance")));
                    listV.add(v);
                }
            }
        } catch (Exception ex) {
            throw new SQLException("No se pudo recoger la lista de vehiculos.");
        }

        return listV;
    }
}
