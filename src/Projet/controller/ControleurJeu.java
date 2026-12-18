package Projet.controller;

import Projet.exceptions.PersistanceException;
import Projet.model.Difficulte;
import Projet.model.EtatPartie;
import Projet.model.Partie;
import Projet.model.Score;
import Projet.service.MoteurJeu;
import Projet.service.ServiceScores;
import Projet.ui.EcranJeu;
import Projet.ui.composants.Dialogues;

import javax.swing.Timer;
import java.time.LocalDateTime;

/**
 * Contrôleur d'une partie. Il fait tourner la "boucle de jeu" (environ 60 images par seconde),
 * transmet les touches du clavier au moteur, et enregistre le score à la fin.
 */
public class ControleurJeu {

    /** Délai entre deux images, en millisecondes (16 ms ≈ 60 images par seconde). */
    private static final int DELAI_IMAGE = 16;
    /** Pas de temps maximal : évite un "saut" des objets si l'ordinateur a ralenti un instant. */
    private static final double DT_MAX = 0.05;

    private final EcranJeu vue;
    private final MoteurJeu moteur;
    private final ServiceScores scores;
    private final Runnable retourMenu;
    private final Timer boucle;

    private Partie partie;
    private long dernierInstant;

    public ControleurJeu(EcranJeu vue, MoteurJeu moteur, ServiceScores scores, Runnable retourMenu) {
        this.vue = vue;
        this.moteur = moteur;
        this.scores = scores;
        this.retourMenu = retourMenu;
        this.boucle = new Timer(DELAI_IMAGE, e -> image());
        lierTouches();
    }

    /** Lance une nouvelle partie pour ce joueur. */
    public void demarrer(String pseudo, Difficulte difficulte) {
        partie = new Partie(pseudo, difficulte);
        vue.setPartie(partie);
        dernierInstant = System.nanoTime();
        boucle.start();
        vue.requestFocusInWindow();
    }

    /** Une image de la boucle de jeu : on avance le temps, puis on redessine. */
    private void image() {
        long maintenant = System.nanoTime();
        double dt = Math.min(DT_MAX, (maintenant - dernierInstant) / 1_000_000_000.0);
        dernierInstant = maintenant;

        EtatPartie avant = partie.getEtat();
        moteur.mettreAJour(partie, dt);
        if (avant != EtatPartie.TERMINEE && partie.getEtat() == EtatPartie.TERMINEE) {
            finDePartie();
        }
        vue.repaint();
    }

    /** Enregistre le score et note s'il bat le record du joueur dans cette difficulté. */
    private void finDePartie() {
        int ancienRecord = scores.record(partie.getPseudo(), partie.getDifficulte());
        partie.setNouveauRecord(partie.getScore() > ancienRecord);
        try {
            scores.enregistrer(new Score(partie.getPseudo(), partie.getScore(), partie.getDifficulte(),
                    LocalDateTime.now()));
        } catch (PersistanceException e) {
            Dialogues.erreur(vue, "Le score n'a pas pu être enregistré.\n" + e.getMessage());
        }
    }

    /** Associe chaque touche à une commande (plusieurs touches possibles pour la même commande). */
    private void lierTouches() {
        for (String touche : new String[]{"LEFT", "Q", "A"}) {
            vue.lierTouche(touche, () -> moteur.changerVoie(partie, -1));
        }
        for (String touche : new String[]{"RIGHT", "D"}) {
            vue.lierTouche(touche, () -> moteur.changerVoie(partie, 1));
        }
        for (String touche : new String[]{"SPACE", "UP", "Z", "W"}) {
            vue.lierTouche(touche, () -> moteur.sauter(partie));
        }
        vue.lierTouche("P", () -> partie.basculerPause());
        vue.lierTouche("ESCAPE", this::echap);
        vue.lierTouche("ENTER", this::entree);
    }

    /** Échap : met en pause pendant la partie, ou revient au menu si on est déjà en pause ou à la fin. */
    private void echap() {
        switch (partie.getEtat()) {
            case EN_COURS -> partie.basculerPause();
            case PAUSE, TERMINEE, DECOMPTE -> quitter();
        }
    }

    /** Entrée : rejoue directement après un accident. */
    private void entree() {
        if (partie.getEtat() == EtatPartie.TERMINEE) {
            demarrer(partie.getPseudo(), partie.getDifficulte());
        }
    }

    private void quitter() {
        boucle.stop();
        retourMenu.run();
    }
}
