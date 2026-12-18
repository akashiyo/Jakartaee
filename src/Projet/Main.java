package Projet;

import Projet.controller.ControleurApplication;
import Projet.exceptions.PersistanceException;
import Projet.service.GenerateurObstacles;
import Projet.service.MoteurJeu;
import Projet.service.ServiceScores;
import Projet.service.ServiceUtilisateurs;
import Projet.ui.composants.Theme;

import javax.swing.SwingUtilities;
import java.nio.file.Path;
import java.util.Random;

/**
 * Point d'entrée du jeu "Nuit Blanche".
 * On crée les services, on les donne au contrôleur principal, puis on ouvre la fenêtre.
 */
public class Main {

    /** Dossier où sont enregistrés les comptes et les scores (créé automatiquement). */
    private static final Path DOSSIER_DONNEES = Path.of("donnees");

    public static void main(String[] args) {
        ServiceUtilisateurs utilisateurs;
        ServiceScores scores;
        try {
            utilisateurs = new ServiceUtilisateurs(DOSSIER_DONNEES.resolve("joueurs.csv"));
            scores = new ServiceScores(DOSSIER_DONNEES.resolve("scores.csv"));
        } catch (PersistanceException e) {
            // Sans les fichiers de données, le jeu ne peut pas fonctionner : on s'arrête proprement
            System.err.println(e.getMessage());
            System.exit(1);
            return;
        }
        MoteurJeu moteur = new MoteurJeu(new GenerateurObstacles(new Random()));

        // Swing doit être manipulé depuis son propre fil d'exécution (Event Dispatch Thread)
        SwingUtilities.invokeLater(() -> {
            Theme.appliquer();
            new ControleurApplication(utilisateurs, scores, moteur).demarrer();
        });
    }
}
