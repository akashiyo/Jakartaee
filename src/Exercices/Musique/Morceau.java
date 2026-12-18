package Exercices.Musique;

import java.util.Set;

/**
 * Un morceau de musique. Les humeurs indiquent dans quelles situations
 * le morceau convient : elles sont utilisées par le RecommandeurIA.
 */
public record Morceau(String titre, Artiste artiste, Genre genre, int dureeSecondes, Set<Humeur> humeurs) {

    public String getDureeFormatee() {
        return String.format("%d:%02d", dureeSecondes / 60, dureeSecondes % 60);
    }

    @Override
    public String toString() {
        return titre + " - " + artiste + " [" + genre.getLibelle() + ", " + getDureeFormatee() + "]";
    }
}
