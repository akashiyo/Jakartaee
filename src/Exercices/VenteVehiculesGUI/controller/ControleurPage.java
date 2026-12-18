package Exercices.VenteVehiculesGUI.controller;

import javax.swing.JComponent;

/** Le contrôleur d'une page du menu. */
public interface ControleurPage {

    /** Nom affiché dans le menu, qui sert aussi d'identifiant de la page. */
    String getNom();

    JComponent getVue();

    /** Appelé à chaque fois que la page est affichée : recharge les données. */
    void afficher();
}
