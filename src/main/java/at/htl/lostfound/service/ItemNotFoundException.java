package at.htl.lostfound.service;

public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(long id) {
        super("TODO"); // TODO (Aufgabe 3): Meldung exakt "Item <id> not found"
    }
}