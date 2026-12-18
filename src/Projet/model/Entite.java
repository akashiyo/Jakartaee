package Projet.model;

import java.awt.geom.Rectangle2D;

/**
 * Classe mère de tout ce qui apparaît sur la route : le joueur, les obstacles et les bonus.
 * Une entité a une position (coin haut gauche) et une taille.
 * Elle ne sait pas se dessiner : c'est le rôle de la vue (principe MVC).
 */
public abstract class Entite {

    /** Marge retirée de chaque côté pour la collision : le jeu est plus agréable s'il pardonne un peu. */
    private static final double MARGE_COLLISION = 6;

    protected double x;
    protected double y;
    protected final double largeur;
    protected final double hauteur;

    protected Entite(double x, double y, double largeur, double hauteur) {
        this.x = x;
        this.y = y;
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    /**
     * Vitesse propre de l'entité, qui s'ajoute au défilement de la route.
     * 0 par défaut (l'entité est immobile sur la route) ; une voiture en sens inverse la redéfinit.
     */
    protected double vitessePropre() {
        return 0;
    }

    /** Fait descendre l'entité à l'écran : la route défile vers le bas. */
    public void descendre(double vitesseRoute, double dt) {
        y += (vitesseRoute + vitessePropre()) * dt;
    }

    /** Zone utilisée pour tester les collisions, un peu plus petite que le dessin. */
    public Rectangle2D getZoneCollision() {
        return new Rectangle2D.Double(x + MARGE_COLLISION, y + MARGE_COLLISION,
                largeur - 2 * MARGE_COLLISION, hauteur - 2 * MARGE_COLLISION);
    }

    /** Indique si cette entité en touche une autre. */
    public boolean touche(Entite autre) {
        return getZoneCollision().intersects(autre.getZoneCollision());
    }

    /** Indique si l'entité est sortie par le bas de l'écran (on peut alors la supprimer). */
    public boolean estSortie() {
        return y > Route.HAUTEUR;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getLargeur() {
        return largeur;
    }

    public double getHauteur() {
        return hauteur;
    }
}
