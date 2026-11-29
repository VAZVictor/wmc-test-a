package at.htl.lostfound.repository;

import at.htl.lostfound.dao.Dao;
import at.htl.lostfound.dao.DaoProducer;
import at.htl.lostfound.model.FoundItem;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;

// TODO (Aufgabe 3): @ApplicationScoped + privates Feld Dao<FoundItem> + Konstruktor-Injection
// des INTERFACES (Feld-Injection mit @Inject ist gleichwertig)
@ApplicationScoped
public class FoundItemRepository {

    private final Dao<FoundItem> dao;

    @Inject
    public FoundItemRepository(Dao<FoundItem> dao) {
        this.dao = dao;
    }


    public List<FoundItem> findAll() {
        return dao.findAll();
    }

    public Optional<FoundItem> findById(long id) {
        return dao.findById(id);
    }

    public List<FoundItem> findByCategory(String category) {
        return dao.findAll().stream()
                .filter(cat -> cat.category().equalsIgnoreCase(category))
                .toList();
    }

    public Optional<FoundItem> save(FoundItem item) {
        if(item.id() == null) {
            return Optional.of(dao.insert(item));
        }
        return dao.update(item);
    }
}