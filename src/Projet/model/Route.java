package Projet.model;

/**
 * Dimensions de la route, en unités "logiques".
 * Le jeu calcule tout dans un espace fixe de 480 x 720 ; l'affichage l'agrandit
 * ou le réduit ensuite selon la taille de la fenêtre.
 */
public final class Route {

    /** Largeur totale de la zone de jeu (route + bas-côtés). */
    public static final int LARGEUR = 480;
    /** Hauteur totale de la zone de jeu. */
    public static final int HAUTEUR = 720;

    /** Position du bord gauche de la chaussée. */
    public static final int BORD_GAUCHE = 60;
    /** Largeur de la chaussée (les 3 voies). */
    public static final int LARGEUR_CHAUSSEE = 360;
    /** Nombre de voies. */
    public static final int NB_VOIES = 3;
    /** Largeur d'une voie. */
    public static final int LARGEUR_VOIE = LARGEUR_CHAUSSEE / NB_VOIES;

    private Route() {
        // Classe de constantes : on ne l'instancie pas
    }

    /** Renvoie l'abscisse du centre de la voie demandée (0 = gauche, 2 = droite). */
    public static double centreVoie(int voie) {
        return BORD_GAUCHE + LARGEUR_VOIE * voie + LARGEUR_VOIE / 2.0;
    }
}
