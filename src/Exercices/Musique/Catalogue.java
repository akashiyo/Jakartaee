package Exercices.Musique;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class Catalogue {

    private final Map<String, Artiste> artistes = new LinkedHashMap<>();
    private final List<Morceau> morceaux = new ArrayList<>();

    /** Renvoie l'artiste portant ce nom (sans tenir compte de la casse), en le créant s'il n'existe pas. */
    public Artiste obtenirOuCreerArtiste(String nom) {
        return artistes.computeIfAbsent(nom.toLowerCase(), cle -> new Artiste(nom));
    }

    public Optional<Artiste> trouverArtiste(String nom) {
        return Optional.ofNullable(artistes.get(nom.toLowerCase()));
    }

    public Morceau ajouterMorceau(String titre, String nomArtiste, Genre genre, int dureeSecondes, Set<Humeur> humeurs) {
        Morceau morceau = new Morceau(titre, obtenirOuCreerArtiste(nomArtiste), genre, dureeSecondes,
                Set.copyOf(humeurs));
        morceaux.add(morceau);
        return morceau;
    }

    public void supprimerMorceau(Morceau morceau) {
        morceaux.remove(morceau);
    }

    public List<Morceau> getMorceaux() {
        return List.copyOf(morceaux);
    }

    public List<Morceau> getMorceauxParGenre(Genre genre) {
        return morceaux.stream().filter(m -> m.genre() == genre).toList();
    }

    public List<Morceau> getMorceauxDe(Artiste artiste) {
        return morceaux.stream().filter(m -> m.artiste().equals(artiste)).toList();
    }

    public List<Artiste> getArtistes() {
        return artistes.values().stream().sorted(Comparator.comparing(Artiste::nom)).toList();
    }

    /** Remplit le catalogue avec quelques morceaux de démonstration. */
    public void chargerDonneesDemo() {
        ajouterMorceau("Soleil levant", "Les Pastels", Genre.POP, 198, EnumSet.of(Humeur.JOYEUX, Humeur.DETENDU));
        ajouterMorceau("Été sans fin", "Les Pastels", Genre.POP, 214, EnumSet.of(Humeur.JOYEUX, Humeur.ROMANTIQUE));
        ajouterMorceau("Tonnerre", "Voltage", Genre.ROCK, 245, EnumSet.of(Humeur.ENERGIQUE));
        ajouterMorceau("Route 9", "Voltage", Genre.ROCK, 263, EnumSet.of(Humeur.ENERGIQUE, Humeur.JOYEUX));
        ajouterMorceau("Bitume", "MC Nova", Genre.RAP, 187, EnumSet.of(Humeur.ENERGIQUE, Humeur.CONCENTRE));
        ajouterMorceau("Nuit blanche", "MC Nova", Genre.RAP, 202, EnumSet.of(Humeur.TRISTE));
        ajouterMorceau("Blue Hour", "Quartet Lumen", Genre.JAZZ, 312, EnumSet.of(Humeur.DETENDU, Humeur.ROMANTIQUE));
        ajouterMorceau("Pluie d'automne", "Quartet Lumen", Genre.JAZZ, 287, EnumSet.of(Humeur.TRISTE, Humeur.DETENDU));
        ajouterMorceau("Pulse", "Neon Drift", Genre.ELECTRO, 236, EnumSet.of(Humeur.ENERGIQUE, Humeur.CONCENTRE));
        ajouterMorceau("Deep Focus", "Neon Drift", Genre.ELECTRO, 341, EnumSet.of(Humeur.CONCENTRE, Humeur.DETENDU));
        ajouterMorceau("Nocturne en ré", "Orchestre Aurore", Genre.CLASSIQUE, 298, EnumSet.of(Humeur.CONCENTRE, Humeur.TRISTE));
        ajouterMorceau("Valse du matin", "Orchestre Aurore", Genre.CLASSIQUE, 254, EnumSet.of(Humeur.JOYEUX, Humeur.DETENDU));
        ajouterMorceau("Velours", "Aya Moon", Genre.RNB, 221, EnumSet.of(Humeur.ROMANTIQUE, Humeur.DETENDU));
        ajouterMorceau("Cœur en verre", "Aya Moon", Genre.RNB, 209, EnumSet.of(Humeur.TRISTE, Humeur.ROMANTIQUE));
    }
}
