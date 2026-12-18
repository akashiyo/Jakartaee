package Exercices.VenteVehicules;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class GestionUtilisateurs {

    private final Map<String, Utilisateur> comptes = new LinkedHashMap<>();

    /** Crée un compte. Lève une exception si une des informations est invalide. */
    public Utilisateur inscrire(String pseudo, String motDePasse, String telephone) {
        verifierPseudoLibre(pseudo);
        if (motDePasse.length() < 4) {
            throw new IllegalArgumentException("Le mot de passe doit faire au moins 4 caractères.");
        }
        String telephoneNettoye = telephone.replaceAll("[ .-]", "");
        if (!telephoneNettoye.matches("\\+?\\d{10,12}")) {
            throw new IllegalArgumentException("Numéro de téléphone invalide (ex : 06 12 34 56 78).");
        }
        Utilisateur utilisateur = new Utilisateur(pseudo, motDePasse, telephoneNettoye);
        comptes.put(pseudo.toLowerCase(), utilisateur);
        return utilisateur;
    }

    public void ajouterAdministrateur(String pseudo, String motDePasse, String telephone) {
        verifierPseudoLibre(pseudo);
        comptes.put(pseudo.toLowerCase(), new Administrateur(pseudo, motDePasse, telephone));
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

    public void supprimer(Utilisateur utilisateur) {
        comptes.remove(utilisateur.getPseudo().toLowerCase());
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
