package Projet.model;

/**
 * Un administrateur est un super utilisateur : il peut jouer comme tout le monde
 * et a en plus accès à la page d'administration (suppression de joueurs, remise à zéro du classement).
 */
public class Administrateur extends Utilisateur {

    public Administrateur(String pseudo, String sel, String motDePasseHache) {
        super(pseudo, sel, motDePasseHache);
    }

    @Override
    public boolean estAdmin() {
        return true;
    }
}
