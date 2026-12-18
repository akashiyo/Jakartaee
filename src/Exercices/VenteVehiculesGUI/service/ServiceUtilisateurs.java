package Exercices.VenteVehiculesGUI.service;

import Exercices.VenteVehicules.GestionAnnonces;
import Exercices.VenteVehicules.GestionUtilisateurs;
import Exercices.VenteVehicules.Utilisateur;
import Exercices.VenteVehiculesGUI.model.Session;

import java.util.List;

/** Gestion des comptes, réservée à l'administrateur. */
public class ServiceUtilisateurs {

    private final GestionUtilisateurs utilisateurs;
    private final GestionAnnonces annonces;
    private final Session session;

    public ServiceUtilisateurs(GestionUtilisateurs utilisateurs, GestionAnnonces annonces, Session session) {
        this.utilisateurs = utilisateurs;
        this.annonces = annonces;
        this.session = session;
    }

    public List<Utilisateur> lister() {
        return utilisateurs.getUtilisateurs();
    }

    public int nombreAnnonces(Utilisateur utilisateur) {
        return annonces.getAnnoncesDe(utilisateur).size();
    }

    public boolean estUtilisateurConnecte(Utilisateur utilisateur) {
        return session.estUtilisateurConnecte(utilisateur);
    }

    /** L'administrateur peut supprimer tous les comptes, sauf le sien. */
    public boolean peutSupprimer(Utilisateur utilisateur) {
        return session.estAdmin() && !estUtilisateurConnecte(utilisateur);
    }

    /** Supprime le compte et toutes ses annonces. */
    public void supprimer(Utilisateur utilisateur) {
        if (!peutSupprimer(utilisateur)) {
            throw new IllegalStateException("Suppression de ce compte non autorisée.");
        }
        annonces.supprimerAnnoncesDe(utilisateur);
        utilisateurs.supprimer(utilisateur);
    }
}
