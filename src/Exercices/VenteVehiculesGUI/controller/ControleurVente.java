package Exercices.VenteVehiculesGUI.controller;

import Exercices.VenteVehicules.Annonce;
import Exercices.VenteVehiculesGUI.service.ServiceAnnonces;
import Exercices.VenteVehiculesGUI.util.Saisie;
import Exercices.VenteVehiculesGUI.view.VueVente;

/** Mise en vente d'un véhicule. */
public class ControleurVente implements ControleurPage {

    public static final String NOM = "Vendre mon véhicule";

    private final ServiceAnnonces service;
    private final Runnable apresPublication;
    private final VueVente vue = new VueVente();

    public ControleurVente(ServiceAnnonces service, Runnable apresPublication) {
        this.service = service;
        this.apresPublication = apresPublication;
        vue.surPublication(this::publier);
    }

    @Override
    public String getNom() {
        return NOM;
    }

    @Override
    public VueVente getVue() {
        return vue;
    }

    @Override
    public void afficher() {
        // Rien à recharger : on garde ce qui a déjà été saisi
    }

    private void publier() {
        try {
            Annonce annonce = service.publier(
                    vue.getMarque(),
                    vue.getModele(),
                    Saisie.entier(vue.getAnnee(), "Année"),
                    vue.getCarburant(),
                    Saisie.entier(vue.getKilometrage(), "Kilométrage"),
                    Saisie.entier(vue.getPrix(), "Prix"),
                    vue.getDescription());
            vue.effacer();
            vue.information("Annonce publiée", "Ton annonce " + annonce.getTitre()
                    + " est en ligne au prix de " + annonce.getPrixFormate() + ".");
            apresPublication.run();
        } catch (IllegalArgumentException e) {
            vue.erreur(e.getMessage());
        }
    }
}
