package Projet.model;

/**
 * Une barrière de chantier qui barre toute la largeur de la route.
 * Impossible de l'éviter en changeant de voie : il faut sauter.
 */
public class Barriere extends Obstacle {

    public static final double HAUTEUR_BARRIERE = 26;

    public Barriere() {
        super(Route.BORD_GAUCHE, -HAUTEUR_BARRIERE, Route.LARGEUR_CHAUSSEE, HAUTEUR_BARRIERE);
    }

    @Override
    public boolean bloque(Joueur joueur) {
        return !joueur.estEnSaut(); // si la voiture est en l'air, elle passe au-dessus
    }
}
