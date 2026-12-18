package Projet.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Tout l'état d'une partie en cours : le joueur, les entités sur la route,
 * la vitesse, la distance parcourue et le score.
 * La partie ne contient pas les règles du jeu : elles sont dans le service MoteurJeu.
 */
public class Partie {

    /** Vitesse maximale, pour que le jeu reste jouable. */
    public static final double VITESSE_MAX = 900;
    /** Durée du compte à rebours avant le départ, en secondes. */
    private static final double DUREE_DECOMPTE = 3;

    private final String pseudo;
    private final Difficulte difficulte;
    private final Joueur joueur = new Joueur();
    private final List<Entite> entites = new ArrayList<>();

    private EtatPartie etat = EtatPartie.DECOMPTE;
    private double decompte = DUREE_DECOMPTE;
    private double vitesse;
    private double distance;
    private int nbBonus;
    private double tempsDepuisApparition;
    private boolean nouveauRecord;

    public Partie(String pseudo, Difficulte difficulte) {
        this.pseudo = pseudo;
        this.difficulte = difficulte;
        this.vitesse = difficulte.getVitesseInitiale();
    }

    /** Score = distance parcourue (1 point tous les 10 unités) + points des bonus. */
    public int getScore() {
        return (int) (distance / 10) + nbBonus * Bonus.POINTS;
    }

    /** Vitesse affichée au joueur, convertie en km/h pour que ce soit parlant. */
    public int getVitesseKmh() {
        return (int) (vitesse / 4);
    }

    /** Augmente la vitesse selon la difficulté, sans dépasser la vitesse maximale. */
    public void accelerer(double dt) {
        vitesse = Math.min(VITESSE_MAX, vitesse + difficulte.getAcceleration() * dt);
    }

    public void parcourir(double longueur) {
        distance += longueur;
    }

    public void ajouterBonus() {
        nbBonus++;
    }

    public void ajouterEntite(Entite entite) {
        entites.add(entite);
    }

    /** Fait avancer le compte à rebours ; lance la partie quand il arrive à zéro. */
    public void avancerDecompte(double dt) {
        decompte -= dt;
        if (decompte <= 0) {
            etat = EtatPartie.EN_COURS;
        }
    }

    /** Met en pause ou reprend la partie (sans effet pendant le décompte ou après l'accident). */
    public void basculerPause() {
        if (etat == EtatPartie.EN_COURS) {
            etat = EtatPartie.PAUSE;
        } else if (etat == EtatPartie.PAUSE) {
            etat = EtatPartie.EN_COURS;
        }
    }

    public void terminer() {
        etat = EtatPartie.TERMINEE;
    }

    // ---------- Gestion du minuteur d'apparition (utilisé par le générateur d'obstacles) ----------

    public void ajouterTempsApparition(double dt) {
        tempsDepuisApparition += dt;
    }

    public double getTempsDepuisApparition() {
        return tempsDepuisApparition;
    }

    public void reinitialiserTempsApparition() {
        tempsDepuisApparition = 0;
    }

    // ---------- Accesseurs ----------

    public String getPseudo() {
        return pseudo;
    }

    public Difficulte getDifficulte() {
        return difficulte;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    /** Liste modifiable des entités : le moteur y ajoute et retire des éléments. */
    public List<Entite> getEntites() {
        return entites;
    }

    public EtatPartie getEtat() {
        return etat;
    }

    /** Secondes restantes avant le départ. */
    public double getDecompte() {
        return decompte;
    }

    public double getVitesse() {
        return vitesse;
    }

    public double getDistance() {
        return distance;
    }

    public int getNbBonus() {
        return nbBonus;
    }

    public boolean isNouveauRecord() {
        return nouveauRecord;
    }

    public void setNouveauRecord(boolean nouveauRecord) {
        this.nouveauRecord = nouveauRecord;
    }
}
