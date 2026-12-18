package Projet.exceptions;

import java.nio.file.Path;

/** Lecture ou écriture impossible d'un fichier de données (comptes ou scores). */
public class PersistanceException extends JeuException {

    public PersistanceException(String action, Path fichier, Throwable cause) {
        super("Impossible " + action + " le fichier " + fichier.toAbsolutePath() + ".", cause);
    }
}
