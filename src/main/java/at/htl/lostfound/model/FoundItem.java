package at.htl.lostfound.model;

import at.htl.lostfound.dao.Entity;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

// TODO (Aufgabe 2): Validierung ergänzen -> description/category: @NotBlank, floor: @Min(0) @Max(4)
public record FoundItem(
        Long id,
        @NotBlank
        String description,
        @NotBlank
        String category,
        @Min(0)
        @Max(4)
        int floor,
        String claimedBy
) implements Entity<FoundItem> {

    @Override
    public FoundItem withId(long newId) {
        return new FoundItem(newId, description, category, floor, claimedBy);
    }

    public FoundItem withClaimedBy(String owner) {
        return new FoundItem(id, description, category, floor, owner);
    }
}