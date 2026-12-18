package Projet.exceptions;

/** L'utilisateur connecté n'a pas le droit de faire cette action (réservée à l'administrateur). */
public class AccesRefuseException extends JeuException {

    public AccesRefuseException() {
        super("Cette action est réservée à l'administrateur.");
    }
}
