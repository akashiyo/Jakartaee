package Exercices.VenteVehiculesGUI.service;

import Exercices.VenteVehicules.GestionUtilisateurs;
import Exercices.VenteVehicules.Utilisateur;
import Exercices.VenteVehiculesGUI.model.Session;

/** Connexion, inscription et déconnexion. */
public class ServiceAuthentification {

    private final GestionUtilisateurs utilisateurs;
    private final Session session;

    public ServiceAuthentification(GestionUtilisateurs utilisateurs, Session session) {
        this.utilisateurs = utilisateurs;
        this.session = session;
    }

    /** Ouvre la session si le pseudo et le mot de passe sont corrects, sinon lève une exception. */
    public Utilisateur connecter(String pseudo, String motDePasse) {
        Utilisateur utilisateur = utilisateurs.connecter(pseudo.trim(), motDePasse)
                .orElseThrow(() -> new IllegalArgumentException("Pseudo ou mot de passe incorrect."));
        session.ouvrir(utilisateur);
        return utilisateur;
    }

    /** Crée le compte puis ouvre la session. Lève une exception si une information est invalide. */
    public Utilisateur inscrire(String pseudo, String motDePasse, String telephone) {
        Utilisateur utilisateur = utilisateurs.inscrire(pseudo.trim(), motDePasse, telephone.trim());
        session.ouvrir(utilisateur);
        return utilisateur;
    }

    public void deconnecter() {
        session.fermer();
    }

    public Utilisateur getUtilisateurConnecte() {
        return session.getUtilisateur();
    }

    public boolean estAdmin() {
        return session.estAdmin();
    }
}
