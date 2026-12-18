package Exercices.VenteVehiculesGUI;

import Exercices.VenteVehiculesGUI.controller.ControleurPrincipal;
import Exercices.VenteVehiculesGUI.model.Donnees;
import Exercices.VenteVehiculesGUI.service.Services;
import Exercices.VenteVehiculesGUI.ui.Theme;

import javax.swing.SwingUtilities;

/**
 * Version graphique (Swing) du gestionnaire d'annonces de voitures, organisée en MVC :
 * model (données) → service (règles métier) → controller (événements) → view (écrans), avec ui (composants).
 * Les classes métier viennent du package Exercices.VenteVehicules (version console).
 */
public class VenteVehiculesGUI {

    public static void main(String[] args) {
        // Swing doit être manipulé depuis son propre fil d'exécution (Event Dispatch Thread)
        SwingUtilities.invokeLater(() -> {
            Theme.appliquer();
            Services services = Services.creer(Donnees.avecDemo());
            new ControleurPrincipal(services).demarrer();
        });
    }
}
