package Exercices.Musique;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * "IA" de recommandation : un système de score simple, sans appel à un vrai modèle.
 *
 * Seuls les morceaux qui correspondent à l'humeur sont retenus. Chacun reçoit ensuite
 * un score selon les goûts de l'utilisateur :
 *   +3 artiste auquel l'utilisateur est abonné
 *   +2 artiste en favori
 *   +2 genre présent dans ses morceaux favoris
 *   +1 morceau déjà en favori
 * Les morceaux à score égal sont mélangés, pour que la liste varie d'une fois sur l'autre.
 */
public class RecommandeurIA {

    private static final int TAILLE_PLAYLIST = 5;

    public List<Morceau> recommander(Utilisateur utilisateur, Humeur humeur, List<Morceau> catalogue) {
        Set<Genre> genresAimes = utilisateur.getMorceauxFavoris().stream()
                .map(Morceau::genre)
                .collect(Collectors.toSet());

        List<Morceau> candidats = new ArrayList<>(
                catalogue.stream().filter(m -> m.humeurs().contains(humeur)).toList());
        Collections.shuffle(candidats);

        Map<Morceau, Integer> scores = new HashMap<>();
        for (Morceau morceau : candidats) {
            int score = 0;
            if (utilisateur.getAbonnements().contains(morceau.artiste())) score += 3;
            if (utilisateur.getArtistesFavoris().contains(morceau.artiste())) score += 2;
            if (genresAimes.contains(morceau.genre())) score += 2;
            if (utilisateur.getMorceauxFavoris().contains(morceau)) score += 1;
            scores.put(morceau, score);
        }

        // Tri stable : à score égal, l'ordre aléatoire du mélange est conservé
        candidats.sort(Comparator.comparing(scores::get).reversed());
        return candidats.subList(0, Math.min(TAILLE_PLAYLIST, candidats.size()));
    }

    /** Petite phrase d'accompagnement, pour donner un ton "assistant" à la recommandation. */
    public String message(Humeur humeur) {
        return switch (humeur) {
            case JOYEUX -> "Tu as la pêche ! Voici de quoi garder le sourire :";
            case TRISTE -> "Un coup de mou ? Ces morceaux vont t'accompagner :";
            case ENERGIQUE -> "Plein d'énergie ? On monte le volume :";
            case DETENDU -> "Mode chill activé. Installe-toi confortablement :";
            case CONCENTRE -> "Besoin de te concentrer ? Ces morceaux t'aideront à rester focus :";
            case ROMANTIQUE -> "Une ambiance romantique, rien que pour toi :";
        };
    }
}
