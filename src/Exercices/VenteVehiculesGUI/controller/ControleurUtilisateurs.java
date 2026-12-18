package Exercices.VenteVehiculesGUI.controller;

import Exercices.VenteVehicules.Utilisateur;
import Exercices.VenteVehiculesGUI.service.ServiceUtilisateurs;
import Exercices.VenteVehiculesGUI.view.VueUtilisateurs;

import java.util.List;

/** Gestion des comptes par l'administrateur. */
public class ControleurUtilisateurs implements ControleurPage {

    public static final String NOM = "Utilisateurs";

    private final ServiceUtilisateurs service;
    private final VueUtilisateurs vue = new VueUtilisateurs();
    private List<Utilisateur> affiches = List.of();

    public ControleurUtilisateurs(ServiceUtilisateurs service) {
        this.service = service;
        vue.surSelection(this::selectionChangee);
        vue.surSuppression(this::supprimer);
    }

    @Override
    public String getNom() {
        return NOM;
    }

    @Override
    public VueUtilisateurs getVue() {
        return vue;
    }

    @Override
    public void afficher() {
        affiches = service.lister();
        List<VueUtilisateurs.Ligne> lignes = affiches.stream()
                .map(u -> new VueUtilisateurs.Ligne(
                        u.getPseudo(),
                        u.estAdmin() ? "Administrateur" : "Utilisateur",
                        u.getTelephone(),
                        service.nombreAnnonces(u)))
                .toList();
        vue.afficherUtilisateurs(lignes,
                affiches.size() + " compte(s). Supprimer un utilisateur supprime aussi toutes ses annonces.");
        selectionChangee();
    }

    private Utilisateur selection() {
        int ligne = vue.getLigneSelectionnee();
        return ligne >= 0 && ligne < affiches.size() ? affiches.get(ligne) : null;
    }

    private void selectionChangee() {
        Utilisateur u = selection();
        vue.afficherBoutonSuppression(u != null && service.peutSupprimer(u),
                u != null && service.estUtilisateurConnecte(u));
    }

    private void supprimer() {
        Utilisateur cible = selection();
        if (cible == null) {
            return;
        }
        int nbAnnonces = service.nombreAnnonces(cible);
        if (!vue.confirmer("Supprimer " + cible.getPseudo(),
                "Supprimer le compte de " + cible.getPseudo() + " et ses " + nbAnnonces
                        + " annonce(s) ?\nCette action est définitive.", "Supprimer")) {
            return;
        }
        service.supprimer(cible);
        vue.effacerSelection();
        afficher();
    }
}
