package Exercices.Musique;

public enum Genre {
    POP("Pop"),
    ROCK("Rock"),
    RAP("Rap"),
    JAZZ("Jazz"),
    ELECTRO("Électro"),
    CLASSIQUE("Classique"),
    RNB("R&B");

    private final String libelle;

    Genre(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
