package Exercices.VenteVehiculesGUI.model;

import Exercices.VenteVehicules.DonneesDemo;
import Exercices.VenteVehicules.GestionAnnonces;
import Exercices.VenteVehicules.GestionUtilisateurs;
import Exercices.VenteVehicules.Messagerie;

/**
 * Les données de l'application, gardées en mémoire : comptes, annonces et messages.
 * Les classes métier (Utilisateur, Annonce, Vehicule, Message…) viennent du package console
 * Exercices.VenteVehicules : elles forment le modèle et ne sont pas réécrites ici.
 */
public class Donnees {

    private final GestionUtilisateurs utilisateurs = new GestionUtilisateurs();
    private final GestionAnnonces annonces = new GestionAnnonces();
    private final Messagerie messagerie = new Messagerie();

    /** Crée des données vides. */
    public Donnees() {
    }

    /** Crée les données avec les comptes et annonces de démonstration. */
    public static Donnees avecDemo() {
        Donnees donnees = new Donnees();
        DonneesDemo.charger(donnees.utilisateurs, donnees.annonces);
        return donnees;
    }

    public GestionUtilisateurs getUtilisateurs() {
        return utilisateurs;
    }

    public GestionAnnonces getAnnonces() {
        return annonces;
    }

    public Messagerie getMessagerie() {
        return messagerie;
    }
}
