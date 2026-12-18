package Projet.exceptions;

/** Le pseudo choisi à l'inscription ne respecte pas le format demandé. */
public class PseudoInvalideException extends CompteException {

    public PseudoInvalideException() {
        super("Le pseudo doit faire 3 à 15 caractères : lettres sans accent, chiffres, - ou _.");
    }
}
