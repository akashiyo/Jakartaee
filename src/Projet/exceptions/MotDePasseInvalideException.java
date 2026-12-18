package Projet.exceptions;

/** Le mot de passe choisi à l'inscription est trop faible. */
public class MotDePasseInvalideException extends CompteException {

    public MotDePasseInvalideException(int longueurMin) {
        super("Le mot de passe doit faire au moins " + longueurMin + " caractères.");
    }
}
