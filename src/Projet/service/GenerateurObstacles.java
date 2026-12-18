package Projet.service;

import Projet.model.Barriere;
import Projet.model.Bonus;
import Projet.model.Partie;
import Projet.model.Route;
import Projet.model.VoitureAdverse;

import java.util.Random;

/**
 * Fait apparaître les obstacles et les bonus en haut de la route.
 * Plus la voiture va vite, plus ils apparaissent souvent.
 */
public class GenerateurObstacles {

    /** Intervalle minimal entre deux apparitions, pour que le jeu reste jouable. */
    private static final double INTERVALLE_MIN = 0.35;

    private final Random aleatoire;

    public GenerateurObstacles(Random aleatoire) {
        this.aleatoire = aleatoire;
    }

    /** À appeler à chaque image : ajoute un élément quand l'intervalle est écoulé. */
    public void generer(Partie partie, double dt) {
        partie.ajouterTempsApparition(dt);
        if (partie.getTempsDepuisApparition() < intervalle(partie)) {
            return;
        }
        partie.reinitialiserTempsApparition();

        double tirage = aleatoire.nextDouble();
        if (tirage < 0.50) {
            partie.ajouterEntite(new VoitureAdverse(voieAleatoire()));
        } else if (tirage < 0.68) {
            ajouterDeuxVoitures(partie);
        } else if (tirage < 0.85) {
            if (barriereRecente(partie)) {
                // deux barrières trop rapprochées seraient injustes : on met une voiture à la place
                partie.ajouterEntite(new VoitureAdverse(voieAleatoire()));
            } else {
                partie.ajouterEntite(new Barriere());
            }
        } else {
            partie.ajouterEntite(new Bonus(voieAleatoire()));
        }
    }

    /**
     * Intervalle entre deux apparitions : celui de la difficulté au départ,
     * puis de plus en plus court à mesure que la vitesse augmente.
     */
    private double intervalle(Partie partie) {
        double rapportVitesse = partie.getDifficulte().getVitesseInitiale() / partie.getVitesse();
        return Math.max(INTERVALLE_MIN, partie.getDifficulte().getIntervalleApparition() * rapportVitesse);
    }

    /**
     * Deux voitures côte à côte, en laissant toujours une voie libre.
     * Au tout début de la partie, on se contente d'une seule voiture.
     */
    private void ajouterDeuxVoitures(Partie partie) {
        boolean debutDePartie = partie.getVitesse() < partie.getDifficulte().getVitesseInitiale() * 1.15;
        int voieLibre = voieAleatoire();
        for (int voie = 0; voie < Route.NB_VOIES; voie++) {
            if (voie != voieLibre) {
                partie.ajouterEntite(new VoitureAdverse(voie));
                if (debutDePartie) {
                    return;
                }
            }
        }
    }

    /**
     * Vrai si une barrière est encore dans la moitié haute de l'écran.
     * Sinon, à grande vitesse, la voiture pourrait retomber de son saut juste sur la barrière suivante.
     */
    private boolean barriereRecente(Partie partie) {
        return partie.getEntites().stream()
                .anyMatch(e -> e instanceof Barriere && e.getY() < Route.HAUTEUR / 2.0);
    }

    private int voieAleatoire() {
        return aleatoire.nextInt(Route.NB_VOIES);
    }
}
