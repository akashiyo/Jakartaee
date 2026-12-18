package Exercices.Musique;

public enum Humeur {
    JOYEUX("Joyeux"),
    TRISTE("Triste"),
    ENERGIQUE("Énergique"),
    DETENDU("Détendu"),
    CONCENTRE("Concentré"),
    ROMANTIQUE("Romantique");

    private final String libelle;

    Humeur(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
