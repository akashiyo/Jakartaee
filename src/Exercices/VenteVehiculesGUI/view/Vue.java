package Exercices.VenteVehiculesGUI.view;

import Exercices.VenteVehiculesGUI.ui.Dialogues;

import javax.swing.JPanel;
import java.awt.LayoutManager;

/**
 * Base des écrans. Une vue ne fait qu'afficher et signaler les actions de l'utilisateur :
 * elle ne connaît ni les services ni les règles métier, c'est le contrôleur qui décide.
 */
public abstract class Vue extends JPanel {

    protected Vue(LayoutManager disposition) {
        super(disposition);
    }

    public void erreur(String message) {
        Dialogues.erreur(this, message);
    }

    public void information(String titre, String message) {
        Dialogues.information(this, titre, message);
    }

    public boolean confirmer(String titre, String message, String boutonOui) {
        return Dialogues.confirmer(this, titre, message, boutonOui);
    }

    /** Renvoie le texte saisi, ou null si l'utilisateur annule. */
    public String saisirTexte(String titre, String message, String boutonOui) {
        return Dialogues.saisirTexte(this, titre, message, boutonOui);
    }
}
