package Exercices.Musique;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class GestionUtilisateurs {

    private final Map<String, Utilisateur> comptes = new LinkedHashMap<>();

    /** Crée un compte utilisateur. Lève une exception si le pseudo ou le mot de passe est invalide. */
    public Utilisateur inscrire(String pseudo, String motDePasse) {
        verifierPseudoLibre(pseudo);
        if (motDePasse.length() < 4) {
            throw new IllegalArgumentException("Le mot de passe doit faire au moins 4 caractères.");
        }
        Utilisateur utilisateur = new Utilisateur(pseudo, motDePasse);
        comptes.put(pseudo.toLowerCase(), utilisateur);
        return utilisateur;
    }

    public void ajouterAdministrateur(String pseudo, String motDePasse) {
        verifierPseudoLibre(pseudo);
        comptes.put(pseudo.toLowerCase(), new Administrateur(pseudo, motDePasse));
    }

    /** Renvoie l'utilisateur si le pseudo et le mot de passe sont corrects. */
    public Optional<Utilisateur> connecter(String pseudo, String motDePasse) {
        Utilisateur utilisateur = comptes.get(pseudo.toLowerCase());
        if (utilisateur != null && utilisateur.verifierMotDePasse(motDePasse)) {
            return Optional.of(utilisateur);
        }
        return Optional.empty();
    }

    public List<Utilisateur> getUtilisateurs() {
        return List.copyOf(comptes.values());
    }

    public boolean supprimer(String pseudo) {
        return comptes.remove(pseudo.toLowerCase()) != null;
    }

    private void verifierPseudoLibre(String pseudo) {
        if (pseudo.isBlank() || pseudo.contains(" ")) {
            throw new IllegalArgumentException("Le pseudo ne doit être ni vide ni contenir d'espaces.");
        }
        if (comptes.containsKey(pseudo.toLowerCase())) {
            throw new IllegalArgumentException("Ce pseudo est déjà pris.");
        }
    }
}
