package Exercices.VenteVehiculesGUI.controller;

import Exercices.VenteVehiculesGUI.service.Services;
import Exercices.VenteVehiculesGUI.view.FenetrePrincipale;

/** Gère la fenêtre : écran de connexion, puis application, puis retour à la connexion. */
public class ControleurPrincipal {

    private final Services services;
    private final ControleurConnexion connexion;
    private final FenetrePrincipale fenetre;

    public ControleurPrincipal(Services services) {
        this.services = services;
        this.connexion = new ControleurConnexion(services.authentification(), this::ouvrirSession);
        this.fenetre = new FenetrePrincipale(connexion.getVue());
    }

    public void demarrer() {
        fenetre.setVisible(true);
    }

    private void ouvrirSession() {
        // L'application est recréée à chaque connexion : le menu dépend du rôle (admin ou non)
        ControleurApplication application = new ControleurApplication(services, this::fermerSession);
        fenetre.afficherApplication(application.getVue());
    }

    private void fermerSession() {
        services.authentification().deconnecter();
        connexion.reinitialiser();
        fenetre.afficherConnexion();
    }
}
