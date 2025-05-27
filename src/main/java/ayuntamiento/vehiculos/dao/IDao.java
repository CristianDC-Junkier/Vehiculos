
package ayuntamiento.vehiculos.dao;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz que se encarga de proveer metodos a los diferentes DAO
 * de control
 * 
 * @author Cristian
 * @since 2025-05-06
 * @version 1.2
 */
public interface IDao <T> {
    T save(T entity) throws Exception;
    T modify(T entity) throws Exception;
    boolean delete(T entity) throws Exception;
        
    List<T> findAll() throws Exception;
}