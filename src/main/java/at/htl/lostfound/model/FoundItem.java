package at.htl.lostfound.model;

import at.htl.lostfound.dao.Entity;

// TODO (Aufgabe 2): Validierung ergänzen -> description/category: @NotBlank, floor: @Min(0) @Max(4)
public record FoundItem(
        Long id,
        String description,
        String category,
        int floor,
        String claimedBy
) implements Entity<FoundItem> {

    @Override
    public FoundItem withId(long newId) {
        throw new UnsupportedOperationException("TODO: neue Instanz mit newId, restliche Werte unverändert");
    }

    public FoundItem withClaimedBy(String owner) {
        throw new UnsupportedOperationException("TODO: neue Instanz mit owner als claimedBy");
    }
}