package Projet.model;

/** Résumé d'un joueur, affiché sur la page d'administration. */
public record StatistiquesJoueur(String pseudo, boolean admin, long nbParties, int meilleurScore) {
}
