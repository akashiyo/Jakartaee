package Projet.model;

/**
 * Un compte joueur. Le mot de passe n'est jamais gardé en clair :
 * on stocke un "sel" aléatoire et le hash SHA-256 de (sel + mot de passe).
 */
public class Utilisateur {

    private final String pseudo;
    private final String sel;
    private final String motDePasseHache;

    public Utilisateur(String pseudo, String sel, String motDePasseHache) {
        this.pseudo = pseudo;
        this.sel = sel;
        this.motDePasseHache = motDePasseHache;
    }

    /** Un simple joueur n'est pas administrateur ; la classe Administrateur redéfinit cette méthode. */
    public boolean estAdmin() {
        return false;
    }

    public String getPseudo() {
        return pseudo;
    }

    public String getSel() {
        return sel;
    }

    public String getMotDePasseHache() {
        return motDePasseHache;
    }
}
