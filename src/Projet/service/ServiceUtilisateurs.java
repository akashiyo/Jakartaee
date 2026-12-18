package Projet.service;

import Projet.exceptions.IdentifiantsIncorrectsException;
import Projet.exceptions.MotDePasseInvalideException;
import Projet.exceptions.PersistanceException;
import Projet.exceptions.PseudoDejaPrisException;
import Projet.exceptions.PseudoInvalideException;
import Projet.exceptions.UtilisateurIntrouvableException;
import Projet.model.Administrateur;
import Projet.model.Utilisateur;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Gestion des comptes : inscription, connexion, suppression.
 * Les comptes sont enregistrés dans un fichier texte, une ligne par joueur :
 * pseudo;sel;hash;ROLE
 */
public class ServiceUtilisateurs {

    private static final String SEPARATEUR = ";";
    private static final String ROLE_ADMIN = "ADMIN";
    private static final String ROLE_JOUEUR = "JOUEUR";
    private static final int LONGUEUR_MIN_MOT_DE_PASSE = 4;

    private final Path fichier;
    /** Les comptes, indexés par pseudo en minuscules (la casse ne compte pas). */
    private final Map<String, Utilisateur> comptes = new LinkedHashMap<>();

    public ServiceUtilisateurs(Path fichier) {
        this.fichier = fichier;
        charger();
        // Au tout premier lancement, on crée un administrateur pour pouvoir gérer le jeu
        if (comptes.values().stream().noneMatch(Utilisateur::estAdmin)) {
            String sel = Securite.genererSel();
            ajouter(new Administrateur("admin", sel, Securite.hacher("admin", sel)));
            sauvegarder();
        }
    }

    /**
     * Crée un compte joueur.
     *
     * @throws PseudoInvalideException     si le pseudo ne respecte pas le format
     * @throws PseudoDejaPrisException     si un compte porte déjà ce pseudo
     * @throws MotDePasseInvalideException si le mot de passe est trop court
     * @throws PersistanceException        si le fichier des comptes ne peut pas être écrit
     */
    public Utilisateur inscrire(String pseudo, String motDePasse) {
        if (!pseudo.matches("[A-Za-z0-9_-]{3,15}")) {
            throw new PseudoInvalideException();
        }
        if (comptes.containsKey(pseudo.toLowerCase())) {
            throw new PseudoDejaPrisException(pseudo);
        }
        if (motDePasse.length() < LONGUEUR_MIN_MOT_DE_PASSE) {
            throw new MotDePasseInvalideException(LONGUEUR_MIN_MOT_DE_PASSE);
        }
        String sel = Securite.genererSel();
        Utilisateur utilisateur = new Utilisateur(pseudo, sel, Securite.hacher(motDePasse, sel));
        ajouter(utilisateur);
        sauvegarder();
        return utilisateur;
    }

    /**
     * Renvoie le compte si le pseudo et le mot de passe sont corrects.
     *
     * @throws IdentifiantsIncorrectsException si le pseudo est inconnu ou le mot de passe faux
     */
    public Utilisateur connecter(String pseudo, String motDePasse) {
        Utilisateur utilisateur = comptes.get(pseudo.toLowerCase());
        if (utilisateur == null
                || !utilisateur.getMotDePasseHache().equals(Securite.hacher(motDePasse, utilisateur.getSel()))) {
            throw new IdentifiantsIncorrectsException();
        }
        return utilisateur;
    }

    public List<Utilisateur> getUtilisateurs() {
        return List.copyOf(comptes.values());
    }

    /**
     * Supprime un compte.
     *
     * @throws UtilisateurIntrouvableException si aucun compte ne porte ce pseudo
     */
    public void supprimer(String pseudo) {
        if (comptes.remove(pseudo.toLowerCase()) == null) {
            throw new UtilisateurIntrouvableException(pseudo);
        }
        sauvegarder();
    }

    private void ajouter(Utilisateur utilisateur) {
        comptes.put(utilisateur.getPseudo().toLowerCase(), utilisateur);
    }

    // ---------- Lecture et écriture du fichier ----------

    private void charger() {
        if (!Files.exists(fichier)) {
            return; // premier lancement : pas encore de fichier
        }
        try {
            for (String ligne : Files.readAllLines(fichier, StandardCharsets.UTF_8)) {
                String[] champs = ligne.split(SEPARATEUR);
                if (champs.length != 4) {
                    continue; // ligne abîmée : on l'ignore plutôt que de planter
                }
                ajouter(ROLE_ADMIN.equals(champs[3])
                        ? new Administrateur(champs[0], champs[1], champs[2])
                        : new Utilisateur(champs[0], champs[1], champs[2]));
            }
        } catch (IOException e) {
            throw new PersistanceException("de lire", fichier, e);
        }
    }

    private void sauvegarder() {
        List<String> lignes = new ArrayList<>();
        for (Utilisateur u : comptes.values()) {
            lignes.add(String.join(SEPARATEUR, u.getPseudo(), u.getSel(), u.getMotDePasseHache(),
                    u.estAdmin() ? ROLE_ADMIN : ROLE_JOUEUR));
        }
        try {
            Files.createDirectories(fichier.toAbsolutePath().getParent());
            Files.write(fichier, lignes, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new PersistanceException("d'écrire", fichier, e);
        }
    }
}
