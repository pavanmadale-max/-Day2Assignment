package wallet.assignment.repository;



import wallet.assignment.model.BaseEntity;
import java.util.List;


public interface Repository<T extends BaseEntity> {
    void save(T entity);
    T findById(Long id);
    List<T> findAll();
    void delete(Long id);
}
