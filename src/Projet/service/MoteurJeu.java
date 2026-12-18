package Projet.service;

import Projet.model.Bonus;
import Projet.model.Entite;
import Projet.model.EtatPartie;
import Projet.model.Joueur;
import Projet.model.Obstacle;
import Projet.model.Partie;

import java.util.Iterator;

/**
 * Les règles du jeu. À chaque image, le contrôleur appelle mettreAJour() :
 * le moteur fait avancer la route, les entités, le joueur, puis vérifie les collisions.
 */
public class MoteurJeu {

    private final GenerateurObstacles generateur;

    public MoteurJeu(GenerateurObstacles generateur) {
        this.generateur = generateur;
    }

    /**
     * Fait avancer la partie de dt secondes.
     * Rien ne bouge pendant la pause ou après l'accident.
     */
    public void mettreAJour(Partie partie, double dt) {
        switch (partie.getEtat()) {
            case DECOMPTE -> partie.avancerDecompte(dt);
            case EN_COURS -> avancer(partie, dt);
            case PAUSE, TERMINEE -> {
                // le temps est arrêté
            }
        }
    }

    /** Commandes du joueur, ignorées si la partie n'est pas en cours. */
    public void changerVoie(Partie partie, int direction) {
        if (partie.getEtat() == EtatPartie.EN_COURS) {
            partie.getJoueur().changerVoie(direction);
        }
    }

    public void sauter(Partie partie) {
        if (partie.getEtat() == EtatPartie.EN_COURS) {
            partie.getJoueur().sauter();
        }
    }

    private void avancer(Partie partie, double dt) {
        partie.accelerer(dt);
        partie.parcourir(partie.getVitesse() * dt);
        partie.getJoueur().mettreAJour(dt);

        for (Entite entite : partie.getEntites()) {
            entite.descendre(partie.getVitesse(), dt);
        }
        partie.getEntites().removeIf(Entite::estSortie);

        generateur.generer(partie, dt);
        verifierCollisions(partie);
    }

    /** Ramasse les bonus touchés ; termine la partie si un obstacle arrête le joueur. */
    private void verifierCollisions(Partie partie) {
        Joueur joueur = partie.getJoueur();
        Iterator<Entite> iterateur = partie.getEntites().iterator();
        while (iterateur.hasNext()) {
            Entite entite = iterateur.next();
            if (!joueur.touche(entite)) {
                continue;
            }
            if (entite instanceof Bonus) {
                partie.ajouterBonus();
                iterateur.remove();
            } else if (entite instanceof Obstacle obstacle && obstacle.bloque(joueur)) {
                partie.terminer();
                return;
            }
        }
    }
}
