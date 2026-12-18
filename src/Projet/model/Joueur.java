package Projet.model;

/**
 * La voiture du joueur. Elle reste en bas de l'écran ; le joueur peut changer de voie
 * (déplacement fluide vers la voie visée) et sauter pour passer au-dessus des barrières.
 */
public class Joueur extends Entite {

    public static final double LARGEUR_VOITURE = 56;
    public static final double HAUTEUR_VOITURE = 96;

    /** Vitesse du glissement latéral lors d'un changement de voie (unités par seconde). */
    private static final double VITESSE_LATERALE = 900;
    /** Durée d'un saut, en secondes. */
    private static final double DUREE_SAUT = 0.7;

    private int voie = 1; // on démarre au milieu
    private double tempsSautRestant;

    public Joueur() {
        super(0, Route.HAUTEUR - 150, LARGEUR_VOITURE, HAUTEUR_VOITURE);
        x = cibleX();
    }

    /** Change de voie : -1 vers la gauche, +1 vers la droite. Sans effet au bord de la route. */
    public void changerVoie(int direction) {
        voie = Math.max(0, Math.min(Route.NB_VOIES - 1, voie + direction));
    }

    /** Lance un saut, sauf si la voiture est déjà en l'air. */
    public void sauter() {
        if (!estEnSaut()) {
            tempsSautRestant = DUREE_SAUT;
        }
    }

    /** Fait avancer les animations du joueur (glissement latéral et saut). */
    public void mettreAJour(double dt) {
        double cible = cibleX();
        double pas = VITESSE_LATERALE * dt;
        if (Math.abs(cible - x) <= pas) {
            x = cible;
        } else {
            x += Math.signum(cible - x) * pas;
        }
        tempsSautRestant = Math.max(0, tempsSautRestant - dt);
    }

    public boolean estEnSaut() {
        return tempsSautRestant > 0;
    }

    /**
     * Hauteur du saut entre 0 (au sol) et 1 (point le plus haut).
     * Suit une demi-sinusoïde : la voiture monte puis redescend en douceur.
     */
    public double getHauteurSaut() {
        if (!estEnSaut()) {
            return 0;
        }
        double progression = 1 - tempsSautRestant / DUREE_SAUT;
        return Math.sin(Math.PI * progression);
    }

    public int getVoie() {
        return voie;
    }

    /** Abscisse que la voiture doit atteindre pour être centrée dans sa voie. */
    private double cibleX() {
        return Route.centreVoie(voie) - largeur / 2;
    }
}
