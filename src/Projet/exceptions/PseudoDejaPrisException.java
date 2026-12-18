package Projet.exceptions;

/** Un compte existe déjà avec ce pseudo (sans tenir compte de la casse). */
public class PseudoDejaPrisException extends CompteException {

    public PseudoDejaPrisException(String pseudo) {
        super("Le pseudo « " + pseudo + " » est déjà pris.");
    }
}
