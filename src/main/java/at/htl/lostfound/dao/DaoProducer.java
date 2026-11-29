package at.htl.lostfound.dao;

import at.htl.lostfound.model.FoundItem;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Produces;

// TODO (Aufgabe 2): @ApplicationScoped auf die Klasse,
// @Produces @ApplicationScoped auf die Methode.
// Das ist die einzige Klasse, die die DAO-Implementierung kennen darf!
@ApplicationScoped
public class DaoProducer {

    @Produces
    @ApplicationScoped
    Dao<FoundItem> foundItemDao() {
        return new InMemoryDao<>();
    }
}