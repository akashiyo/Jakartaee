package Exercices.Musique;

public record Artiste(String nom) {

    @Override
    public String toString() {
        return nom;
    }
}
