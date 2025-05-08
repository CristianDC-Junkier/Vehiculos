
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
    boolean delete(Long id);
        
    Optional<T> findById(Long id);
    Optional<T> findByType(int type);

    List<T> findAll();
    List<T> findAllByType(int type);
}