package at.htl.lostfound.dao;

import java.util.List;
import java.util.Optional;

// TODO (Aufgabe 2): private Felder ergänzen: TreeMap<Long, T> entities, long nextId = 1
// Tipp: Methoden synchronized machen (Bean ist @ApplicationScoped, Requests laufen parallel)
public class InMemoryDao<T extends Entity<T>> implements Dao<T> {

    @Override
    public List<T> findAll() {
        throw new UnsupportedOperationException("TODO: neue Liste aller Entities, sortiert nach id");
    }

    @Override
    public Optional<T> findById(long id) {
        throw new UnsupportedOperationException("TODO: Optional.ofNullable(...)");
    }

    @Override
    public T insert(T entity) {
        throw new UnsupportedOperationException("TODO: id via withId(nextId++) vergeben, speichern, zurückgeben");
    }

    @Override
    public Optional<T> update(T entity) {
        throw new UnsupportedOperationException("TODO: empty wenn id null oder unbekannt, sonst ersetzen + Optional.of");
    }
}