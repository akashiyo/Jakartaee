package Exercices.VenteVehicules;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class Utilisateur {

    private final String pseudo;
    private final String telephone;
    private final String sel;
    private final String motDePasseHache;

    public Utilisateur(String pseudo, String motDePasse, String telephone) {
        this.pseudo = pseudo;
        this.telephone = telephone;
        // Le mot de passe n'est jamais stocké en clair : on garde un hash SHA-256 salé
        this.sel = genererSel();
        this.motDePasseHache = hacher(motDePasse, sel);
    }

    public boolean verifierMotDePasse(String motDePasse) {
        return motDePasseHache.equals(hacher(motDePasse, sel));
    }

    public boolean estAdmin() {
        return false;
    }

    public String getPseudo() {
        return pseudo;
    }

    public String getTelephone() {
        return telephone;
    }

    private static String genererSel() {
        byte[] octets = new byte[16];
        new SecureRandom().nextBytes(octets);
        return Base64.getEncoder().encodeToString(octets);
    }

    private static String hacher(String motDePasse, String sel) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest((sel + motDePasse).getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 indisponible", e);
        }
    }
}
