package wallet.assignment.repository;



import wallet.assignment.model.BaseEntity;
import java.util.*;


public class InMemoryRepository<T extends BaseEntity> implements Repository<T> {


    private final Map<Long, T> store = new HashMap<>();


    @Override
    public void save(T entity) {
        store.put(entity.getId(), entity);
    }


    @Override
    public T findById(Long id) {
        return store.get(id);
    }


    @Override
    public List<T> findAll() {
        return new ArrayList<>(store.values());
    }


    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}
