package Projet.exceptions;

/** Aucun compte ne correspond à ce pseudo. */
public class UtilisateurIntrouvableException extends CompteException {

    public UtilisateurIntrouvableException(String pseudo) {
        super("Aucun joueur nommé « " + pseudo + " ».");
    }
}
