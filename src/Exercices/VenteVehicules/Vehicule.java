package Exercices.VenteVehicules;

/**
 * Le véhicule mis en vente. La marque, le modèle, l'année et le carburant ne changent pas ;
 * le kilométrage peut être mis à jour par le vendeur.
 */
public class Vehicule {

    private final String marque;
    private final String modele;
    private final int annee;
    private final Carburant carburant;
    private int kilometrage;

    public Vehicule(String marque, String modele, int annee, Carburant carburant, int kilometrage) {
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.carburant = carburant;
        this.kilometrage = kilometrage;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public int getAnnee() {
        return annee;
    }

    public Carburant getCarburant() {
        return carburant;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public void setKilometrage(int kilometrage) {
        this.kilometrage = kilometrage;
    }

    @Override
    public String toString() {
        return marque + " " + modele + " (" + annee + ", " + carburant.getLibelle() + ", "
                + String.format("%,d", kilometrage).replace(',', ' ') + " km)";
    }
}
