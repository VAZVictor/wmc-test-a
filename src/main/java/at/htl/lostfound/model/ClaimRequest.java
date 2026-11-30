package at.htl.lostfound.model;

import jakarta.validation.constraints.NotBlank;

// TODO (Aufgabe 2): owner mit @NotBlank validieren
public record ClaimRequest(@NotBlank String owner) {
}