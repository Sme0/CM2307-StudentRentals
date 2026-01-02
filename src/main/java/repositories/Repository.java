package repositories;

public interface Repository<T> {
    void register(T entity);
    T find(String id);
    T delete(String id);
    boolean isExisting(String id);
    int count();
    void deleteAll();
}