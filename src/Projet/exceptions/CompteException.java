package Projet.exceptions;

/** Erreur liée à un compte joueur : inscription, connexion ou suppression. */
public class CompteException extends JeuException {

    public CompteException(String message) {
        super(message);
    }
}
