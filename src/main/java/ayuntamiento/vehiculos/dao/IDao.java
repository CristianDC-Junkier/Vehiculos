
package ayuntamiento.vehiculos.dao;

import java.util.List;
import java.util.Optional;

/**
 * SIN HACER
 * 
 * @author Cristian
 * @since 2025-05-08
 * @version 1.2
 */
public interface IDao <T> {
    T save(T entity);
    T modify(T entity);
    boolean delete(T entity);
        
    Optional<T> findById(Long id);

    List<T> findAll();
}