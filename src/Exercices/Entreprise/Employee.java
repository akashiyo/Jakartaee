package Exercices.Entreprise;

public class Employee {
    private String nom;
    private int age;
    private String poste;
    private int salaire;
    private int anciennete;
    private String genre;

    public Employee() {
    }

    public Employee(String nom, int age, String poste, int salaire,
                    int anciennete, String genre) {
        this.nom = nom;
        this.age = age;
        this.poste = poste;
        this.salaire = salaire;
        this.anciennete = anciennete;
        setGenre(genre);
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public void setSalaire(int salaire) {
        this.salaire = salaire;
    }

    public void setAnciennete(int anciennete) {
        this.anciennete = anciennete;
    }

    public void setGenre(String genre) {
        if (genre != null && (genre.equalsIgnoreCase("f") || genre.equalsIgnoreCase("h"))) {
            this.genre = genre.toLowerCase();
        } else {
            throw new IllegalArgumentException("Le genre doit être « f » ou « h ».");
        }
    }

    public String getNom() {
        return nom;
    }

    public String getGenre() {
        return genre;
    }

    public void printOneEmployee() {
        System.out.println("Nom : " + nom);
        System.out.println("Âge : " + age);
        System.out.println("Poste : " + poste);
        System.out.println("Salaire : " + salaire);
        System.out.println("Ancienneté : " + anciennete);
        System.out.println("Genre : " + genre);
    }
}

