
package ayuntamiento.vehiculos.dao;

import ayuntamiento.vehiculos.model.User;
import ayuntamiento.vehiculos.model.Vehicle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author Cristian
 */
public class VehicleDAO implements IDao<Vehicle>{
      
    @Override
    public Vehicle save(Vehicle vehiculo) {
        String sql = "INSERT INTO vehiculos(matricula, marca, modelo) VALUES(?, ?, ?)";
        try (Connection conn = SQLiteDataBase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, vehiculo.getMatricula());
            stmt.setString(2, vehiculo.getMarca());
            stmt.setString(3, vehiculo.getModelo());
            stmt.executeUpdate();
        }catch(SQLException s){
            System.out.println("Las excepciones deben ser manejadas tambien a nivel superior");
        }
        return vehiculo;
    }

    @Override
    public Vehicle modify(Vehicle entity) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        String sql = "UPDATE vehiculos SET";
    }

    @Override
    public boolean delete(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Optional<Vehicle> findById(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Optional<Vehicle> findByType(int type) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Vehicle> findAll() {
        List<Vehicle> lista = new ArrayList<>();
        String sql = "SELECT * FROM vehiculos";

        try (Connection conn = SQLiteDataBase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Vehicle v = new Vehicle();
                v.setId(rs.getInt("id"));
                v.setMatricula(rs.getString("matricula"));
                v.setMarca(rs.getString("marca"));
                v.setModelo(rs.getString("modelo"));
                lista.add(v);
            }
        }catch(SQLException s){
            System.out.println("Las excepciones deben ser manejadas tambien a nivel superior");
        }

        return lista;
    }

    @Override
    public List<Vehicle> findAllByType(int type) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
