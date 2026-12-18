package Projet.service;

import Projet.exceptions.PersistanceException;
import Projet.model.Difficulte;
import Projet.model.Score;
import Projet.model.StatistiquesJoueur;
import Projet.model.Utilisateur;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Enregistrement des scores et calcul du classement.
 * Les scores sont gardés dans un fichier texte, une ligne par partie :
 * pseudo;points;DIFFICULTE;date
 */
public class ServiceScores {

    private static final String SEPARATEUR = ";";

    private final Path fichier;
    private final List<Score> scores = new ArrayList<>();

    public ServiceScores(Path fichier) {
        this.fichier = fichier;
        charger();
    }

    /** Ajoute le score d'une partie terminée et l'enregistre aussitôt dans le fichier. */
    public void enregistrer(Score score) {
        scores.add(score);
        sauvegarder();
    }

    /** Les meilleurs scores d'une difficulté, du plus haut au plus bas. */
    public List<Score> meilleurs(Difficulte difficulte, int nombre) {
        return scores.stream()
                .filter(s -> s.difficulte() == difficulte)
                .sorted(Comparator.comparingInt(Score::points).reversed()
                        .thenComparing(Score::date))
                .limit(nombre)
                .toList();
    }

    /** Meilleur score du joueur dans une difficulté (0 s'il n'a jamais joué). */
    public int record(String pseudo, Difficulte difficulte) {
        return scores.stream()
                .filter(s -> s.difficulte() == difficulte && s.pseudo().equalsIgnoreCase(pseudo))
                .mapToInt(Score::points)
                .max()
                .orElse(0);
    }

    /** Statistiques d'un joueur toutes difficultés confondues, pour la page d'administration. */
    public StatistiquesJoueur statistiques(Utilisateur utilisateur) {
        List<Score> siens = scores.stream()
                .filter(s -> s.pseudo().equalsIgnoreCase(utilisateur.getPseudo()))
                .toList();
        int meilleur = siens.stream().mapToInt(Score::points).max().orElse(0);
        return new StatistiquesJoueur(utilisateur.getPseudo(), utilisateur.estAdmin(), siens.size(), meilleur);
    }

    /** Supprime tous les scores d'un joueur (quand son compte est supprimé). */
    public void supprimerScoresDe(String pseudo) {
        scores.removeIf(s -> s.pseudo().equalsIgnoreCase(pseudo));
        sauvegarder();
    }

    /** Vide complètement le classement. */
    public void reinitialiser() {
        scores.clear();
        sauvegarder();
    }

    // ---------- Lecture et écriture du fichier ----------

    private void charger() {
        if (!Files.exists(fichier)) {
            return;
        }
        try {
            for (String ligne : Files.readAllLines(fichier, StandardCharsets.UTF_8)) {
                String[] champs = ligne.split(SEPARATEUR);
                if (champs.length != 4) {
                    continue;
                }
                try {
                    scores.add(new Score(champs[0], Integer.parseInt(champs[1]),
                            Difficulte.valueOf(champs[2]), LocalDateTime.parse(champs[3])));
                } catch (IllegalArgumentException | DateTimeParseException e) {
                    // Ligne abîmée (nombre, difficulté ou date invalide) : on l'ignore
                }
            }
        } catch (IOException e) {
            throw new PersistanceException("de lire", fichier, e);
        }
    }

    private void sauvegarder() {
        List<String> lignes = scores.stream()
                .map(s -> String.join(SEPARATEUR, s.pseudo(), String.valueOf(s.points()),
                        s.difficulte().name(), s.date().toString()))
                .toList();
        try {
            Files.createDirectories(fichier.toAbsolutePath().getParent());
            Files.write(fichier, lignes, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new PersistanceException("d'écrire", fichier, e);
        }
    }
}
