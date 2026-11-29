package at.htl.lostfound.dao;

import at.htl.lostfound.model.FoundItem;

// TODO (Aufgabe 2): @ApplicationScoped auf die Klasse,
// @Produces @ApplicationScoped auf die Methode.
// Das ist die einzige Klasse, die die DAO-Implementierung kennen darf!
public class DaoProducer {

    Dao<FoundItem> foundItemDao() {
        throw new UnsupportedOperationException("TODO: new InMemoryDao<>() zurückgeben");
    }
}