package Exercices.VenteVehiculesGUI.controller;

import Exercices.VenteVehicules.Utilisateur;
import Exercices.VenteVehiculesGUI.service.ServiceMessagerie;
import Exercices.VenteVehiculesGUI.service.Services;
import Exercices.VenteVehiculesGUI.view.VueApplication;

import java.util.LinkedHashMap;
import java.util.Map;

/** Construit le menu selon le rôle de l'utilisateur et gère la navigation entre les pages. */
public class ControleurApplication {

    private final ServiceMessagerie messagerie;
    private final VueApplication vue;
    private final Map<String, ControleurPage> pages = new LinkedHashMap<>();

    public ControleurApplication(Services services, Runnable surDeconnexion) {
        this.messagerie = services.messagerie();
        Utilisateur utilisateur = services.authentification().getUtilisateurConnecte();
        boolean admin = services.authentification().estAdmin();

        vue = new VueApplication(utilisateur.getPseudo(), admin);
        vue.surNavigation(this::afficher);
        vue.surDeconnexion(surDeconnexion);

        ajouter(new ControleurAnnonces(services.annonces()));
        ajouter(new ControleurVente(services.annonces(), () -> afficher(ControleurMesAnnonces.NOM)));
        ajouter(new ControleurMesAnnonces(services.annonces()));
        ajouter(new ControleurMessagerie(messagerie, this::mettreAJourCompteur));

        // L'administrateur est un super utilisateur : mêmes pages, plus la gestion des comptes
        if (admin) {
            vue.ajouterSection("ADMINISTRATION");
            ajouter(new ControleurUtilisateurs(services.utilisateurs()));
        }

        afficher(ControleurAnnonces.NOM);
    }

    public VueApplication getVue() {
        return vue;
    }

    private void ajouter(ControleurPage page) {
        pages.put(page.getNom(), page);
        vue.ajouterPage(page.getNom(), page.getVue());
    }

    public void afficher(String nom) {
        pages.get(nom).afficher();
        vue.montrerPage(nom);
        mettreAJourCompteur();
    }

    /** Affiche le nombre de messages non lus dans le menu. */
    private void mettreAJourCompteur() {
        long nonLus = messagerie.nombreNonLus();
        vue.setLibelleMenu(ControleurMessagerie.NOM,
                nonLus > 0 ? ControleurMessagerie.NOM + "  (" + nonLus + ")" : ControleurMessagerie.NOM);
    }
}
