package Projet.model;

/** Un jeton à ramasser sur la route : il rapporte des points en plus. */
public class Bonus extends Entite {

    public static final double TAILLE = 28;
    /** Points gagnés pour chaque bonus ramassé. */
    public static final int POINTS = 50;

    public Bonus(int voie) {
        super(Route.centreVoie(voie) - TAILLE / 2, -TAILLE, TAILLE, TAILLE);
    }
}
