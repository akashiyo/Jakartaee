package Exercices.VenteVehiculesGUI.controller;

import Exercices.VenteVehiculesGUI.service.ServiceAuthentification;
import Exercices.VenteVehiculesGUI.view.VueConnexion;

/** Connexion et inscription. */
public class ControleurConnexion {

    private final ServiceAuthentification authentification;
    private final Runnable apresConnexion;
    private final VueConnexion vue = new VueConnexion();

    public ControleurConnexion(ServiceAuthentification authentification, Runnable apresConnexion) {
        this.authentification = authentification;
        this.apresConnexion = apresConnexion;
        vue.surConnexion(this::connecter);
        vue.surInscription(this::inscrire);
    }

    public VueConnexion getVue() {
        return vue;
    }

    public void reinitialiser() {
        vue.reinitialiser();
    }

    private void connecter() {
        try {
            authentification.connecter(vue.getPseudoConnexion(), vue.getMotDePasseConnexion());
            reussite();
        } catch (IllegalArgumentException e) {
            vue.erreur(e.getMessage());
        }
    }

    private void inscrire() {
        try {
            authentification.inscrire(vue.getPseudoInscription(), vue.getMotDePasseInscription(),
                    vue.getTelephoneInscription());
            reussite();
        } catch (IllegalArgumentException e) {
            vue.erreur(e.getMessage());
        }
    }

    private void reussite() {
        vue.reinitialiser();
        apresConnexion.run();
    }
}
