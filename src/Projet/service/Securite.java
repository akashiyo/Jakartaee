package Projet.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/** Outils de hachage des mots de passe. */
public final class Securite {

    private static final SecureRandom ALEATOIRE = new SecureRandom();

    private Securite() {
    }

    /** Génère un sel aléatoire : deux joueurs avec le même mot de passe n'auront pas le même hash. */
    public static String genererSel() {
        byte[] octets = new byte[16];
        ALEATOIRE.nextBytes(octets);
        return Base64.getEncoder().encodeToString(octets);
    }

    /** Calcule le hash SHA-256 de (sel + mot de passe), encodé en Base64. */
    public static String hacher(String motDePasse, String sel) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest((sel + motDePasse).getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 indisponible", e);
        }
    }
}
