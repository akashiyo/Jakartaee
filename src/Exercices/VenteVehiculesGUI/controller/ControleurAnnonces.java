package Exercices.VenteVehiculesGUI.controller;

import Exercices.VenteVehicules.Annonce;
import Exercices.VenteVehiculesGUI.service.ServiceAnnonces;
import Exercices.VenteVehiculesGUI.util.Saisie;
import Exercices.VenteVehiculesGUI.view.VueAnnonces;

import java.util.List;

/** Recherche des annonces, détail, contact du vendeur et suppression par l'administrateur. */
public class ControleurAnnonces implements ControleurPage {

    public static final String NOM = "Annonces";

    private final ServiceAnnonces service;
    private final VueAnnonces vue;
    private List<Annonce> affichees = List.of();

    public ControleurAnnonces(ServiceAnnonces service) {
        this.service = service;
        this.vue = new VueAnnonces(service.peutSupprimerToutesLesAnnonces());
        vue.surRecherche(this::afficher);
        vue.surToutAfficher(() -> {
            vue.viderFiltres();
            afficher();
        });
        vue.surSelection(this::selectionChangee);
        vue.surContact(this::contacterVendeur);
        vue.surSuppression(this::supprimerAnnonce);
    }

    @Override
    public String getNom() {
        return NOM;
    }

    @Override
    public VueAnnonces getVue() {
        return vue;
    }

    @Override
    public void afficher() {
        Annonce selection = selection();
        affichees = rechercher();

        int total = service.nombreTotal();
        vue.afficherAnnonces(affichees, affichees.size() == total
                ? total + " annonce(s) en ligne"
                : affichees.size() + " résultat(s) sur " + total + " annonce(s)");

        int index = affichees.indexOf(selection);
        if (index >= 0) {
            vue.selectionnerLigne(index);
        }
        selectionChangee();
    }

    /** Applique les filtres ; si le prix max est invalide, prévient et recherche sans limite de prix. */
    private List<Annonce> rechercher() {
        try {
            return service.rechercher(vue.getRecherche(), Saisie.entierOptionnel(vue.getPrixMax(), "Prix max"));
        } catch (IllegalArgumentException e) {
            vue.erreur(e.getMessage());
            vue.viderPrixMax();
            return service.rechercher(vue.getRecherche(), null);
        }
    }

    private Annonce selection() {
        int ligne = vue.getLigneSelectionnee();
        return ligne >= 0 && ligne < affichees.size() ? affichees.get(ligne) : null;
    }

    private void selectionChangee() {
        Annonce annonce = selection();
        vue.afficherDetail(annonce, annonce != null && service.estMienne(annonce));
    }

    private void contacterVendeur() {
        Annonce annonce = selection();
        if (annonce == null) {
            return;
        }
        String vendeur = annonce.getVendeur().getPseudo();
        String message = vue.saisirTexte("Contacter " + vendeur,
                "Ton message à propos de l'annonce " + annonce.getTitre() + " :", "Envoyer");
        if (message == null) {
            return;
        }
        try {
            service.contacterVendeur(annonce, message);
            vue.information("Message envoyé", "Ton message a été envoyé à " + vendeur
                    + ".\nTu peux aussi l'appeler au " + annonce.getVendeur().getTelephone() + ".");
        } catch (IllegalArgumentException e) {
            vue.erreur(e.getMessage());
        }
    }

    private void supprimerAnnonce() {
        Annonce annonce = selection();
        if (annonce == null || !vue.confirmer("Supprimer l'annonce",
                "Supprimer définitivement l'annonce " + annonce.getTitre() + " ?\n"
                        + "Le vendeur sera prévenu par message.", "Supprimer")) {
            return;
        }
        service.supprimerParAdmin(annonce);
        vue.effacerSelection();
        afficher();
    }
}
