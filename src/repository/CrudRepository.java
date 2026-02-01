package repository;

import java.util.List;

public interface CrudRepository<T> {
    T findById(int id);
    List<T> findAll();
}
