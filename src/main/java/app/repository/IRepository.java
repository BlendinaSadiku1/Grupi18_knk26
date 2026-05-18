package app.repository;
import java.util.List;

public interface IRepository<T> {
    T getById(int id);

    List<T> getAll();

    T create(T obj);

    T update(T obj);

    boolean delete(int id);

    boolean delete(T obj);
}
