package Exercices.Musique;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.LinkedHashSet;
import java.util.Set;

public class Utilisateur {

    private final String pseudo;
    private final String sel;
    private final String motDePasseHache;

    private final Set<Artiste> abonnements = new LinkedHashSet<>();
    private final Set<Morceau> morceauxFavoris = new LinkedHashSet<>();
    private final Set<Artiste> artistesFavoris = new LinkedHashSet<>();

    public Utilisateur(String pseudo, String motDePasse) {
        this.pseudo = pseudo;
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

    /** Abonne l'utilisateur à l'artiste, ou le désabonne s'il l'était déjà. Renvoie true si abonné. */
    public boolean basculerAbonnement(Artiste artiste) {
        return basculer(abonnements, artiste);
    }

    public boolean basculerMorceauFavori(Morceau morceau) {
        return basculer(morceauxFavoris, morceau);
    }

    public boolean basculerArtisteFavori(Artiste artiste) {
        return basculer(artistesFavoris, artiste);
    }

    public void retirerMorceau(Morceau morceau) {
        morceauxFavoris.remove(morceau);
    }

    public String getPseudo() {
        return pseudo;
    }

    public Set<Artiste> getAbonnements() {
        return Set.copyOf(abonnements);
    }

    public Set<Morceau> getMorceauxFavoris() {
        return Set.copyOf(morceauxFavoris);
    }

    public Set<Artiste> getArtistesFavoris() {
        return Set.copyOf(artistesFavoris);
    }

    private static <T> boolean basculer(Set<T> ensemble, T element) {
        if (ensemble.remove(element)) {
            return false;
        }
        ensemble.add(element);
        return true;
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
