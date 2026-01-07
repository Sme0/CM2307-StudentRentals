package repositories;

/**
 * Generic repository interface to store specific types of data.
 * @param <T> the type of entity stored in the repository
 */
public interface Repository<T> {

    /**
     * Registers a new entity to the repository.
     *
     * @param entity the entity to register
     */
    void register(T entity);

    /**
     * Finds an entity by its unique identifier.
     *
     * @param id the unique identifier of the entity
     * @return the found entity, null if not found
     */
    T find(String id);

    /**
     * Deletes an entity by its unique identifier.
     *
     * @param id the unique identifier of the entity
     * @return the deleted entity, or null if not found
     */
    T delete(String id);

    /**
     * Checks if an entity with the given identifier exists.
     *
     * @param id the unique identifier to check
     * @return true if the entity exists, false otherwise
     */
    boolean isExisting(String id);

    /**
     * Returns the total number of entities stored in the repository.
     *
     * @return the count of entities
     */
    int count();

    /**
     * Deletes all entities from the repository.
     */
    void deleteAll();
}