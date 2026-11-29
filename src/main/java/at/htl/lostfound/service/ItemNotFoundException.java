package at.htl.lostfound.service;

public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(long id) {
        super(String.format("Item %s not found", id)); // TODO (Aufgabe 3): Meldung exakt "Item <id> not found"
    }
}