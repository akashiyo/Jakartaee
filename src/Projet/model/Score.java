package Projet.model;

import java.time.LocalDateTime;

/** Résultat d'une partie terminée, enregistré dans le classement. */
public record Score(String pseudo, int points, Difficulte difficulte, LocalDateTime date) {
}
