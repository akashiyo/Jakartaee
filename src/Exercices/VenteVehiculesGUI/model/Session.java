package Exercices.VenteVehiculesGUI.model;

import Exercices.VenteVehicules.Utilisateur;

/** L'utilisateur actuellement connecté (null si personne ne l'est). */
public class Session {

    private Utilisateur utilisateur;

    public void ouvrir(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public void fermer() {
        utilisateur = null;
    }

    public boolean estOuverte() {
        return utilisateur != null;
    }

    public Utilisateur getUtilisateur() {
        if (utilisateur == null) {
            throw new IllegalStateException("Aucun utilisateur connecté.");
        }
        return utilisateur;
    }

    public String getPseudo() {
        return getUtilisateur().getPseudo();
    }

    public boolean estAdmin() {
        return utilisateur != null && utilisateur.estAdmin();
    }

    public boolean estUtilisateurConnecte(Utilisateur autre) {
        return utilisateur != null && utilisateur == autre;
    }
}
