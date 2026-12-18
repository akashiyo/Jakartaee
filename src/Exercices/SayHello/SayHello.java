package Exercices.SayHello;

import java.util.Scanner;

public class SayHello {
    public static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("HELLOOO, c'est quoi ton nom ? ");
        String nom = scanner.nextLine().trim();

        if (nom.isEmpty()) {
            System.out.println("Entrée refusée heh : tu n'as pas saisi de nom.");
        } else if (nom.matches(".*\\d.*")) {
            System.out.println("Entrée refusée ah : le nom ne doit pas contenir de chiffres.");
        } else {
            System.out.println("Cool, hello " + nom + " !");
        }

        scanner.close();
    }
}
