package Exercices.VenteVehicules;

/**
 * Un administrateur est un super utilisateur : il hérite de tout ce que peut faire
 * un utilisateur, et peut en plus supprimer des annonces et des utilisateurs.
 */
public class Administrateur extends Utilisateur {

    public Administrateur(String pseudo, String motDePasse, String telephone) {
        super(pseudo, motDePasse, telephone);
    }

    @Override
    public boolean estAdmin() {
        return true;
    }
}
