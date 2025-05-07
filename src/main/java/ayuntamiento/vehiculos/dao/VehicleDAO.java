
package ayuntamiento.vehiculos.dao;

import ayuntamiento.vehiculos.model.Vehicle;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Cristian
 */
public class VehicleDAO {
      public List<Vehicle> obtenerTodos() throws SQLException {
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
        }

        return lista;
    }

    public void insertar(Vehicle vehiculo) throws SQLException {
        String sql = "INSERT INTO vehiculos(matricula, marca, modelo) VALUES(?, ?, ?)";
        try (Connection conn = SQLiteDataBase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, vehiculo.getMatricula());
            stmt.setString(2, vehiculo.getMarca());
            stmt.setString(3, vehiculo.getModelo());
            stmt.executeUpdate();
        }
    }
}
