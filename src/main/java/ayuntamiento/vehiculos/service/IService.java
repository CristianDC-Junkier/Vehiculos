
package ayuntamiento.vehiculos.service;

import java.util.List;
import java.util.Optional;

/**
 *
 * @author Cristian
 * @param <T>
 */
public interface IService <T> {
    T save(T entity);
    T modify(T entity);
    boolean delete(Long id);
        
    Optional<T> findById(Long id);
    Optional<T> findByType(int type);

    List<T> findAll();
    List<T> findAllByType(int type);
}
