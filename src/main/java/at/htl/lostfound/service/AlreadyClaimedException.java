package at.htl.lostfound.service;

public class AlreadyClaimedException extends RuntimeException {
    public AlreadyClaimedException(long id) {
        super(String.format("Item %s is already claimed", id)); // TODO (Aufgabe 3): Meldung exakt "Item <id> is already claimed"
    }
}