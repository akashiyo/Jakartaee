package Exercices.Entreprise;

import java.util.ArrayList;
import java.util.List;

public class EmployeeTest {

    public static void afficherParGenre(String nomEquipe, Employee[] equipe) {
        List<String> femmes = new ArrayList<>();
        List<String> hommes = new ArrayList<>();

        for (Employee employe : equipe) {
            if ("f".equalsIgnoreCase(employe.getGenre())) {
                femmes.add(employe.getNom());
            } else if ("h".equalsIgnoreCase(employe.getGenre())) {
                hommes.add(employe.getNom());
            }
        }

        System.out.println("Dans " + nomEquipe + " :");
        System.out.println("Les femmes de l'équipe sont : " + String.join(", ", femmes));
        System.out.println("Les hommes sont : " + String.join(", ", hommes));
    }

    public static void main(String[] args) {
        Employee[] equipeA = {
                new Employee("Camille", 30, "Duellist", 45000, 5, "f"),
                new Employee("Noah", 24, "Initiator", 32000, 3, "h"),
                new Employee("Maya", 21, "Controller", 28000, 1, "f"),
                new Employee("Eli", 25, "Sentinel", 34000, 4, "h"),
                new Employee("Jules", 23, "Duellist", 31000, 2, "h")
        };

        Employee[] equipeB = {
                new Employee("Nina", 22, "Initiator", 29000, 2, "f"),
                new Employee("Adam", 26, "Controller", 35000, 5, "h"),
                new Employee("Zoé", 24, "Sentinel", 33000, 3, "f"),
                new Employee("Léo", 21, "Duellist", 27000, 1, "h"),
                new Employee("Iris", 25, "Controller", 34000, 4, "f")
        };

        afficherParGenre("l'équipe A : \n", equipeA);
        System.out.println();
        afficherParGenre("l'équipe B en genre : \n", equipeB);

        Employee Castille = new Employee();
        Castille.setNom("Castille"); Castille.setAge(19); Castille.setPoste("Smoker"); Castille.setSalaire(50000); Castille.setGenre("f");
        System.out.println("\n");
        System.out.println("Notre meilleure employé de l'année dernière qui n'est plus là était : \n"); Castille.printOneEmployee();

    }
}

/* idées : réduire/augmenter le salaire / l'âge |
* ajouter des ID et permettre la sélection au hasard pour une réprimande / augmentation or sum
* */