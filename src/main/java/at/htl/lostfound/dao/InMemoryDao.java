package at.htl.lostfound.dao;

import at.htl.lostfound.service.ItemNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.TreeMap;

// TODO (Aufgabe 2): private Felder ergänzen: TreeMap<Long, T> entities, long nextId = 1
// Tipp: Methoden synchronized machen (Bean ist @ApplicationScoped, Requests laufen parallel)
public class InMemoryDao<T extends Entity<T>> implements Dao<T> {

    private TreeMap<Long, T> entities = new TreeMap<>();
    private long nextId = 1;

    @Override
    public synchronized List<T> findAll() {
        return new ArrayList<>(entities.values());
    }

    @Override
    public synchronized Optional<T> findById(long id) {
        return Optional.ofNullable(entities.get(id));
    }

    @Override
    public synchronized T insert(T entity) {
        T saved = entity.withId(nextId++);
        entities.put(saved.id(), saved);
        return saved;
    }

    @Override
    public synchronized Optional<T> update(T entity) {
        Long id = entity.id();
        if(id == null || !entities.containsKey(id)) {
            return Optional.empty();
        }
        entities.put(id, entity);
        return Optional.of(entity);
    }
}