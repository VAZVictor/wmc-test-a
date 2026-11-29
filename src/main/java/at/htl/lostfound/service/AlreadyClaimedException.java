package at.htl.lostfound.service;

public class AlreadyClaimedException extends RuntimeException {
    public AlreadyClaimedException(long id) {
        super("TODO"); // TODO (Aufgabe 3): Meldung exakt "Item <id> is already claimed"
    }
}