package Projet.model;

/**
 * Un obstacle sur la route. Chaque type d'obstacle décide lui-même s'il arrête le joueur :
 * c'est du polymorphisme, le moteur du jeu n'a pas besoin de connaître le type exact.
 */
public abstract class Obstacle extends Entite {

    protected Obstacle(double x, double y, double largeur, double hauteur) {
        super(x, y, largeur, hauteur);
    }

    /** Renvoie true si cet obstacle provoque un accident quand il touche le joueur. */
    public abstract boolean bloque(Joueur joueur);
}
