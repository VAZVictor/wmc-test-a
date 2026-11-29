package at.htl.lostfound.repository;

import at.htl.lostfound.dao.Dao;
import at.htl.lostfound.model.FoundItem;

import java.util.List;
import java.util.Optional;

// TODO (Aufgabe 3): @ApplicationScoped + privates Feld Dao<FoundItem> + Konstruktor-Injection
// des INTERFACES (Feld-Injection mit @Inject ist gleichwertig)
public class FoundItemRepository {

    public List<FoundItem> findAll() {
        throw new UnsupportedOperationException("TODO: delegieren");
    }

    public Optional<FoundItem> findById(long id) {
        throw new UnsupportedOperationException("TODO: delegieren");
    }

    public List<FoundItem> findByCategory(String category) {
        throw new UnsupportedOperationException("TODO: findAll().stream(), equalsIgnoreCase-Filter, toList()");
    }

    public Optional<FoundItem> save(FoundItem item) {
        throw new UnsupportedOperationException("TODO: id == null -> insert, sonst update");
    }
}