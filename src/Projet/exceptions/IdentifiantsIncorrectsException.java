package Projet.exceptions;

/**
 * Connexion refusée. Le message ne dit volontairement pas si c'est le pseudo
 * ou le mot de passe qui est faux, pour ne pas révéler quels comptes existent.
 */
public class IdentifiantsIncorrectsException extends CompteException {

    public IdentifiantsIncorrectsException() {
        super("Pseudo ou mot de passe incorrect.");
    }
}
