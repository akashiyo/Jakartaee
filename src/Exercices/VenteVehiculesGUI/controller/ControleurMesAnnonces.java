package Exercices.VenteVehiculesGUI.controller;

import Exercices.VenteVehicules.Annonce;
import Exercices.VenteVehiculesGUI.service.ServiceAnnonces;
import Exercices.VenteVehiculesGUI.util.Saisie;
import Exercices.VenteVehiculesGUI.view.VueMesAnnonces;

import java.util.List;

/** Modification et retrait des annonces de l'utilisateur connecté. */
public class ControleurMesAnnonces implements ControleurPage {

    public static final String NOM = "Mes annonces";

    private final ServiceAnnonces service;
    private final VueMesAnnonces vue = new VueMesAnnonces();
    private List<Annonce> mesAnnonces = List.of();

    public ControleurMesAnnonces(ServiceAnnonces service) {
        this.service = service;
        vue.surSelection(this::selectionChangee);
        vue.surEnregistrement(this::enregistrer);
        vue.surRetrait(this::retirer);
    }

    @Override
    public String getNom() {
        return NOM;
    }

    @Override
    public VueMesAnnonces getVue() {
        return vue;
    }

    @Override
    public void afficher() {
        Annonce selection = selection();
        mesAnnonces = service.mesAnnonces();
        vue.afficherAnnonces(mesAnnonces, mesAnnonces.isEmpty()
                ? "Tu n'as aucune annonce en ligne. Utilise « Vendre mon véhicule » pour en publier une."
                : mesAnnonces.size() + " annonce(s) en ligne. Sélectionne-en une pour la modifier.");

        int index = mesAnnonces.indexOf(selection);
        if (index < 0 && !mesAnnonces.isEmpty()) {
            index = mesAnnonces.size() - 1; // par défaut, la plus récente
        }
        if (index >= 0) {
            vue.selectionnerLigne(index);
        }
        selectionChangee();
    }

    private Annonce selection() {
        int ligne = vue.getLigneSelectionnee();
        return ligne >= 0 && ligne < mesAnnonces.size() ? mesAnnonces.get(ligne) : null;
    }

    private void selectionChangee() {
        vue.afficherEdition(selection());
    }

    private void enregistrer() {
        Annonce annonce = selection();
        if (annonce == null) {
            return;
        }
        try {
            service.modifier(annonce,
                    Saisie.entier(vue.getPrix(), "Prix"),
                    Saisie.entier(vue.getKilometrage(), "Kilométrage"),
                    vue.getDescription());
            afficher();
            vue.information("Annonce modifiée",
                    "Les modifications de " + annonce.getTitre() + " sont enregistrées.");
        } catch (IllegalArgumentException e) {
            vue.erreur(e.getMessage());
        }
    }

    private void retirer() {
        Annonce annonce = selection();
        if (annonce == null || !vue.confirmer("Retirer l'annonce",
                "Retirer définitivement l'annonce " + annonce.getTitre() + " ?\n"
                        + "Par exemple si ton véhicule est vendu.", "Retirer")) {
            return;
        }
        service.retirer(annonce);
        vue.effacerSelection();
        afficher();
    }
}
