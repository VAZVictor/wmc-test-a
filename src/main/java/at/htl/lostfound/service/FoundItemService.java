package at.htl.lostfound.service;

import at.htl.lostfound.model.FoundItem;
import at.htl.lostfound.repository.FoundItemRepository;

import java.util.List;

// TODO (Aufgabe 3): @ApplicationScoped + privates Feld FoundItemRepository + Konstruktor-Injection.
// ACHTUNG: kein HTTP / keine Statuscodes hier (-3 Punkte)!
public class FoundItemService {

    public List<FoundItem> list(String category) {
        throw new UnsupportedOperationException("TODO: null oder blank -> findAll(), sonst findByCategory(...)");
    }

    public FoundItem get(long id) {
        throw new UnsupportedOperationException("TODO: findById(...).orElseThrow(() -> new ItemNotFoundException(id))");
    }

    public FoundItem create(FoundItem item) {
        throw new UnsupportedOperationException("TODO: id und claimedBy vom Client IGNORIEREN (null), dann save");
    }

    public FoundItem claim(long id, String owner) {
        throw new UnsupportedOperationException("TODO: get(id); claimedBy != null -> AlreadyClaimedException; sonst withClaimedBy(owner) + save");
    }
}