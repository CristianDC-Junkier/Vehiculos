
package ayuntamiento.vehiculos.dao;

import java.util.List;
import java.util.Optional;

/**
 *
 * @author Cristian
 */
public interface IDao <T> {
    T save(T entity);
    T modify(T entity);
    boolean delete(T entity);
        
    Optional<T> findById(Long id);
    Optional<T> findByType(int type);

    List<T> findAll();
    List<T> findAllByType(int type);
}