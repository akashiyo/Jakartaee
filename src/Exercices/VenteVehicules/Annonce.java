package Exercices.VenteVehicules;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Annonce {

    private final int id;
    private final Utilisateur vendeur;
    private final Vehicule vehicule;
    private final LocalDate datePublication = LocalDate.now();
    private int prix;
    private String description;

    public Annonce(int id, Utilisateur vendeur, Vehicule vehicule, int prix, String description) {
        this.id = id;
        this.vendeur = vendeur;
        this.vehicule = vehicule;
        this.prix = prix;
        this.description = description;
    }

    public boolean appartientA(Utilisateur utilisateur) {
        return vendeur == utilisateur;
    }

    /** Titre court, utilisé dans les listes et dans les messages. */
    public String getTitre() {
        return "#" + id + " " + vehicule.getMarque() + " " + vehicule.getModele();
    }

    public String getPrixFormate() {
        return String.format("%,d", prix).replace(',', ' ') + " €";
    }

    public String getDetail() {
        return "Annonce " + getTitre() + "\n"
                + "  Véhicule    : " + vehicule + "\n"
                + "  Prix        : " + getPrixFormate() + "\n"
                + "  Vendeur     : " + vendeur.getPseudo() + "\n"
                + "  Publiée le  : " + datePublication.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "\n"
                + "  Description : " + description;
    }

    public int getId() {
        return id;
    }

    public Utilisateur getVendeur() {
        return vendeur;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return getTitre() + " - " + vehicule.getAnnee() + ", "
                + String.format("%,d", vehicule.getKilometrage()).replace(',', ' ') + " km, "
                + vehicule.getCarburant().getLibelle() + " - " + getPrixFormate()
                + " (vendeur : " + vendeur.getPseudo() + ")";
    }
}
