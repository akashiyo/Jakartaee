package Projet.exceptions;

/** Action refusée par les règles de l'application, par exemple un administrateur qui se supprime lui-même. */
public class OperationInterditeException extends JeuException {

    public OperationInterditeException(String message) {
        super(message);
    }
}
