package Projet.model;

/**
 * Une voiture qui arrive en sens inverse, phares allumés.
 * Elle est trop haute pour être sautée : il faut changer de voie.
 */
public class VoitureAdverse extends Obstacle {

    /** Vitesse propre : elle roule vers le joueur, donc plus vite que le défilement de la route. */
    private static final double VITESSE = 140;

    public VoitureAdverse(int voie) {
        super(Route.centreVoie(voie) - Joueur.LARGEUR_VOITURE / 2, -Joueur.HAUTEUR_VOITURE,
                Joueur.LARGEUR_VOITURE, Joueur.HAUTEUR_VOITURE);
    }

    @Override
    protected double vitessePropre() {
        return VITESSE;
    }

    @Override
    public boolean bloque(Joueur joueur) {
        return true; // même en sautant, on ne passe pas au-dessus d'une voiture
    }
}
