package Exercices.Musique;

/**
 * Un administrateur est un super utilisateur : il hérite de tout ce que peut faire
 * un utilisateur, et a en plus accès aux fonctions de gestion (catalogue, comptes).
 */
public class Administrateur extends Utilisateur {

    public Administrateur(String pseudo, String motDePasse) {
        super(pseudo, motDePasse);
    }

    @Override
    public boolean estAdmin() {
        return true;
    }
}
