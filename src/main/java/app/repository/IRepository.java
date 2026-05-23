package app.repository;

import java.util.List;
import java.util.Optional;

public interface IRepository<T> {
    List<T> findAll();
    Optional<T> findById(int id);
    T create(T entity);
    boolean update(T entity);
    boolean deleteById(int id);
    long count();
}
