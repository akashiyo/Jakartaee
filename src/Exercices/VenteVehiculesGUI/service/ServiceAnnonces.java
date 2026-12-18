package Exercices.VenteVehiculesGUI.service;

import Exercices.VenteVehicules.Annonce;
import Exercices.VenteVehicules.Carburant;
import Exercices.VenteVehicules.GestionAnnonces;
import Exercices.VenteVehicules.Vehicule;
import Exercices.VenteVehiculesGUI.model.Session;

import java.time.Year;
import java.util.List;

/** Consultation, publication, modification et suppression des annonces. */
public class ServiceAnnonces {

    public static final int PRIX_MAX = 10_000_000;
    public static final int KM_MAX = 2_000_000;
    public static final int ANNEE_MIN = 1900;

    private final GestionAnnonces annonces;
    private final ServiceMessagerie messagerie;
    private final Session session;

    public ServiceAnnonces(GestionAnnonces annonces, ServiceMessagerie messagerie, Session session) {
        this.annonces = annonces;
        this.messagerie = messagerie;
        this.session = session;
    }

    // ---------- Consultation ----------

    /** Recherche par marque ou modèle ; prixMax null = sans limite. */
    public List<Annonce> rechercher(String texte, Integer prixMax) {
        int limite = prixMax == null ? Integer.MAX_VALUE
                : Validation.entre(prixMax, "Prix max", 0, Integer.MAX_VALUE);
        return annonces.rechercher(texte == null ? "" : texte.trim(), limite);
    }

    public int nombreTotal() {
        return annonces.getAnnonces().size();
    }

    public List<Annonce> mesAnnonces() {
        return annonces.getAnnoncesDe(session.getUtilisateur());
    }

    public boolean estMienne(Annonce annonce) {
        return annonce.appartientA(session.getUtilisateur());
    }

    public boolean peutSupprimerToutesLesAnnonces() {
        return session.estAdmin();
    }

    // ---------- Actions ----------

    public Annonce publier(String marque, String modele, int annee, Carburant carburant,
                           int kilometrage, int prix, String description) {
        String marqueValide = Validation.obligatoire(marque, "Marque");
        String modeleValide = Validation.obligatoire(modele, "Modèle");
        Validation.entre(annee, "Année", ANNEE_MIN, Year.now().getValue());
        Validation.entre(kilometrage, "Kilométrage", 0, KM_MAX);
        Validation.entre(prix, "Prix", 1, PRIX_MAX);
        String descriptionValide = Validation.obligatoire(description, "Description");
        if (carburant == null) {
            throw new IllegalArgumentException("Choisis un carburant.");
        }
        Vehicule vehicule = new Vehicule(marqueValide, modeleValide, annee, carburant, kilometrage);
        return annonces.publier(session.getUtilisateur(), vehicule, prix, descriptionValide);
    }

    public void modifier(Annonce annonce, int prix, int kilometrage, String description) {
        verifierProprietaire(annonce);
        Validation.entre(prix, "Prix", 1, PRIX_MAX);
        Validation.entre(kilometrage, "Kilométrage", 0, KM_MAX);
        String descriptionValide = Validation.obligatoire(description, "Description");
        annonce.setPrix(prix);
        annonce.getVehicule().setKilometrage(kilometrage);
        annonce.setDescription(descriptionValide);
    }

    /** Le vendeur retire sa propre annonce (par exemple si le véhicule est vendu). */
    public void retirer(Annonce annonce) {
        verifierProprietaire(annonce);
        annonces.supprimer(annonce);
    }

    /** L'administrateur supprime une annonce ; le vendeur est prévenu par message. */
    public void supprimerParAdmin(Annonce annonce) {
        if (!session.estAdmin()) {
            throw new IllegalStateException("Seul un administrateur peut supprimer l'annonce d'un autre.");
        }
        annonces.supprimer(annonce);
        if (!estMienne(annonce)) {
            messagerie.envoyer(annonce.getVendeur().getPseudo(), annonce.getTitre(),
                    "Votre annonce a été supprimée par un administrateur.");
        }
    }

    public void contacterVendeur(Annonce annonce, String message) {
        if (estMienne(annonce)) {
            throw new IllegalArgumentException("Tu ne peux pas te contacter toi-même.");
        }
        messagerie.envoyer(annonce.getVendeur().getPseudo(), annonce.getTitre(),
                Validation.obligatoire(message, "Message"));
    }

    private void verifierProprietaire(Annonce annonce) {
        if (!estMienne(annonce)) {
            throw new IllegalStateException("Cette annonce ne t'appartient pas.");
        }
    }
}
