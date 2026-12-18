package Exercices.RechercheMot;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RechercheMot {

    private static final int NB_PHRASES = 3;
    private static final String MOT_STOP = "stop";
    private static final Path FICHIER_SORTIE = Paths.get("recherche_mot.txt");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Lecture des phrases, stockées dans un array
        String[] phrases = new String[NB_PHRASES];
        System.out.println("Écris-moi " + NB_PHRASES + " phrases :");
        for (int i = 0; i < NB_PHRASES; i++) {
            String phrase = "";
            while (phrase.isEmpty()) {
                System.out.print("Phrase " + (i + 1) + " : ");
                phrase = scanner.nextLine().trim();
                if (phrase.isEmpty()) {
                    System.out.println("Phrase vide refusée, recommence.");
                }
            }
            phrases[i] = phrase;
        }

        // 2. Questions : on demande des mots jusqu'à ce que l'utilisateur tape "stop"
        List<String> historique = new ArrayList<>();
        while (true) {
            System.out.print("\nDonne-moi un mot à chercher (ou \"" + MOT_STOP + "\" pour quitter) : ");
            String mot = scanner.nextLine().trim();

            if (mot.equalsIgnoreCase(MOT_STOP)) {
                break;
            }
            if (mot.isEmpty() || mot.contains(" ")) {
                System.out.println("Merci de saisir un seul mot.");
                continue;
            }

            String resultat = chercherMot(phrases, mot);
            System.out.println(resultat);
            historique.add(resultat);
        }

        // 3. Écriture du tout dans un fichier
        ecrireFichier(phrases, historique);
        scanner.close();
    }

    /**
     * Cherche le mot (mot entier, sans tenir compte de la casse) dans chaque phrase
     * et renvoie un message décrivant le résultat.
     */
    private static String chercherMot(String[] phrases, String mot) {
        List<Integer> phrasesTrouvees = new ArrayList<>();
        int occurrences = 0;

        for (int i = 0; i < phrases.length; i++) {
            // \P{L}+ = tout ce qui n'est pas une lettre (espaces, ponctuation...), accents gérés
            for (String motPhrase : phrases[i].split("\\P{L}+")) {
                if (motPhrase.equalsIgnoreCase(mot)) {
                    occurrences++;
                    if (!phrasesTrouvees.contains(i + 1)) {
                        phrasesTrouvees.add(i + 1);
                    }
                }
            }
        }

        if (occurrences == 0) {
            return "Le mot \"" + mot + "\" n'existe pas dans tes phrases.";
        }
        return "Le mot \"" + mot + "\" existe : " + occurrences + " occurrence(s), dans la/les phrase(s) "
                + phrasesTrouvees + ".";
    }

    private static void ecrireFichier(String[] phrases, List<String> historique) {
        List<String> lignes = new ArrayList<>();
        lignes.add("=== Session du "
                + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")) + " ===");
        lignes.add("");
        lignes.add("Phrases saisies :");
        for (int i = 0; i < phrases.length; i++) {
            lignes.add("  " + (i + 1) + ". " + phrases[i]);
        }
        lignes.add("");
        lignes.add("Recherches :");
        if (historique.isEmpty()) {
            lignes.add("  (aucune recherche)");
        } else {
            for (String ligne : historique) {
                lignes.add("  - " + ligne);
            }
        }

        try {
            Files.write(FICHIER_SORTIE, lignes, StandardCharsets.UTF_8);
            System.out.println("\nFin du programme. Tout a été écrit dans " + FICHIER_SORTIE.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Erreur lors de l'écriture du fichier : " + e.getMessage());
        }
    }
}
