package Projet.exceptions;

/**
 * Exception de base du jeu : toutes les erreurs propres à l'application en héritent.
 * Elle est non vérifiée (RuntimeException) ; le contrôleur peut toutes les attraper d'un coup
 * et afficher leur message, qui est rédigé pour être lu par le joueur.
 */
public class JeuException extends RuntimeException {

    public JeuException(String message) {
        super(message);
    }

    public JeuException(String message, Throwable cause) {
        super(message, cause);
    }
}
