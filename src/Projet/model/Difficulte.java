package Projet.model;

/**
 * Niveaux de difficulté. Chacun règle la vitesse de départ, l'accélération
 * et la fréquence d'apparition des obstacles.
 */
public enum Difficulte {
    FACILE("Facile", 260, 6, 1.1),
    NORMAL("Normal", 320, 9, 0.9),
    DIFFICILE("Difficile", 400, 12, 0.7);

    private final String libelle;
    private final double vitesseInitiale;
    private final double acceleration;
    private final double intervalleApparition;

    Difficulte(String libelle, double vitesseInitiale, double acceleration, double intervalleApparition) {
        this.libelle = libelle;
        this.vitesseInitiale = vitesseInitiale;
        this.acceleration = acceleration;
        this.intervalleApparition = intervalleApparition;
    }

    public String getLibelle() {
        return libelle;
    }

    /** Vitesse de défilement au départ, en unités par seconde. */
    public double getVitesseInitiale() {
        return vitesseInitiale;
    }

    /** Gain de vitesse chaque seconde. */
    public double getAcceleration() {
        return acceleration;
    }

    /** Temps entre deux apparitions d'obstacles au départ, en secondes. */
    public double getIntervalleApparition() {
        return intervalleApparition;
    }
}
