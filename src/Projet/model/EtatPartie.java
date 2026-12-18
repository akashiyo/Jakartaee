package Projet.model;

/** Les différentes étapes d'une partie. */
public enum EtatPartie {
    /** Compte à rebours 3, 2, 1 avant le départ. */
    DECOMPTE,
    /** La partie est en cours. */
    EN_COURS,
    /** Le joueur a mis le jeu en pause. */
    PAUSE,
    /** Accident : la partie est finie. */
    TERMINEE
}
