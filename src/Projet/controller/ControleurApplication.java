package Projet.controller;

import Projet.exceptions.AccesRefuseException;
import Projet.exceptions.JeuException;
import Projet.exceptions.OperationInterditeException;
import Projet.model.Difficulte;
import Projet.model.StatistiquesJoueur;
import Projet.model.Utilisateur;
import Projet.service.MoteurJeu;
import Projet.service.ServiceScores;
import Projet.service.ServiceUtilisateurs;
import Projet.ui.EcranAdmin;
import Projet.ui.EcranClassement;
import Projet.ui.EcranConnexion;
import Projet.ui.EcranJeu;
import Projet.ui.EcranMenu;
import Projet.ui.FenetrePrincipale;
import Projet.ui.composants.Dialogues;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Contrôleur principal : il relie les écrans (la vue) aux services (le modèle et les règles).
 * Les écrans ne connaissent pas les services ; ils déclenchent des actions que ce contrôleur traite,
 * puis il leur renvoie les données à afficher.
 */
public class ControleurApplication {

    private static final int TAILLE_CLASSEMENT = 10;

    // Noms des écrans dans la fenêtre
    private static final String CONNEXION = "connexion";
    private static final String MENU = "menu";
    private static final String JEU = "jeu";
    private static final String CLASSEMENT = "classement";
    private static final String ADMIN = "admin";

    private final ServiceUtilisateurs utilisateurs;
    private final ServiceScores scores;

    private final FenetrePrincipale fenetre = new FenetrePrincipale();
    private final EcranConnexion ecranConnexion = new EcranConnexion();
    private final EcranMenu ecranMenu = new EcranMenu();
    private final EcranJeu ecranJeu = new EcranJeu();
    private final EcranClassement ecranClassement = new EcranClassement();
    private final EcranAdmin ecranAdmin = new EcranAdmin();
    private final ControleurJeu controleurJeu;

    /** Joueur actuellement connecté (null sur l'écran de connexion). */
    private Utilisateur connecte;

    public ControleurApplication(ServiceUtilisateurs utilisateurs, ServiceScores scores, MoteurJeu moteur) {
        this.utilisateurs = utilisateurs;
        this.scores = scores;
        this.controleurJeu = new ControleurJeu(ecranJeu, moteur, scores, this::afficherMenu);

        fenetre.ajouterEcran(CONNEXION, ecranConnexion);
        fenetre.ajouterEcran(MENU, ecranMenu);
        fenetre.ajouterEcran(JEU, ecranJeu);
        fenetre.ajouterEcran(CLASSEMENT, ecranClassement);
        fenetre.ajouterEcran(ADMIN, ecranAdmin);
        brancherActions();
    }

    /** Ouvre la fenêtre sur l'écran de connexion. */
    public void demarrer() {
        fenetre.afficher(CONNEXION);
        fenetre.setVisible(true);
    }

    /** Relie chaque bouton des écrans à la méthode du contrôleur qui le traite. */
    private void brancherActions() {
        ecranConnexion.setActionConnexion(this::connecter);
        ecranConnexion.setActionInscription(this::inscrire);

        ecranMenu.setActionJouer(this::jouer);
        ecranMenu.setActionClassement(this::afficherClassement);
        ecranMenu.setActionAdministration(this::afficherAdmin);
        ecranMenu.setActionDeconnexion(this::deconnecter);

        ecranClassement.setActionChangerDifficulte(this::afficherClassement);
        ecranClassement.setActionRetour(this::afficherMenu);

        ecranAdmin.setActionSupprimer(this::supprimerJoueur);
        ecranAdmin.setActionReinitialiser(this::reinitialiserClassement);
        ecranAdmin.setActionRetour(this::afficherMenu);
    }

    // ---------- Connexion ----------

    private void connecter(String pseudo, String motDePasse) {
        try {
            ouvrirSession(utilisateurs.connecter(pseudo, motDePasse));
        } catch (JeuException e) {
            Dialogues.erreur(ecranConnexion, e.getMessage());
        }
    }

    private void inscrire(String pseudo, String motDePasse) {
        try {
            ouvrirSession(utilisateurs.inscrire(pseudo, motDePasse));
        } catch (JeuException e) {
            Dialogues.erreur(ecranConnexion, e.getMessage());
        }
    }

    private void ouvrirSession(Utilisateur utilisateur) {
        connecte = utilisateur;
        ecranConnexion.reinitialiser();
        afficherMenu();
    }

    private void deconnecter() {
        connecte = null;
        fenetre.afficher(CONNEXION);
    }

    // ---------- Navigation ----------

    /** Affiche le menu avec les records à jour du joueur. */
    private void afficherMenu() {
        Map<Difficulte, Integer> records = new EnumMap<>(Difficulte.class);
        for (Difficulte difficulte : Difficulte.values()) {
            records.put(difficulte, scores.record(connecte.getPseudo(), difficulte));
        }
        ecranMenu.afficher(connecte.getPseudo(), connecte.estAdmin(), records);
        fenetre.afficher(MENU);
    }

    private void jouer(Difficulte difficulte) {
        fenetre.afficher(JEU);
        controleurJeu.demarrer(connecte.getPseudo(), difficulte);
    }

    private void afficherClassement(Difficulte difficulte) {
        ecranClassement.afficher(difficulte, scores.meilleurs(difficulte, TAILLE_CLASSEMENT), connecte.getPseudo());
        fenetre.afficher(CLASSEMENT);
    }

    private void afficherAdmin() {
        try {
            verifierAdmin();
        } catch (AccesRefuseException e) {
            Dialogues.erreur(ecranMenu, e.getMessage());
            return;
        }
        List<StatistiquesJoueur> statistiques = utilisateurs.getUtilisateurs().stream()
                .map(scores::statistiques)
                .toList();
        ecranAdmin.afficher(statistiques, connecte.getPseudo());
        fenetre.afficher(ADMIN);
    }

    // ---------- Actions de l'administrateur ----------

    /**
     * Sécurité : même si les boutons sont cachés, on revérifie le rôle avant chaque action d'administration.
     *
     * @throws AccesRefuseException si le joueur connecté n'est pas administrateur
     */
    private void verifierAdmin() {
        if (connecte == null || !connecte.estAdmin()) {
            throw new AccesRefuseException();
        }
    }

    private void supprimerJoueur(String pseudo) {
        try {
            verifierAdmin();
            if (pseudo.equalsIgnoreCase(connecte.getPseudo())) {
                throw new OperationInterditeException("Vous ne pouvez pas supprimer votre propre compte.");
            }
            if (Dialogues.confirmer(ecranAdmin, "Supprimer " + pseudo,
                    "Supprimer le compte de " + pseudo + " et tous ses scores ?\nCette action est définitive.",
                    "Supprimer")) {
                scores.supprimerScoresDe(pseudo);
                utilisateurs.supprimer(pseudo);
                afficherAdmin();
            }
        } catch (JeuException e) {
            Dialogues.erreur(ecranAdmin, e.getMessage());
        }
    }

    private void reinitialiserClassement() {
        try {
            verifierAdmin();
            if (Dialogues.confirmer(ecranAdmin, "Remettre à zéro",
                    "Effacer tous les scores de tous les joueurs ?\nCette action est définitive.", "Tout effacer")) {
                scores.reinitialiser();
                afficherAdmin();
            }
        } catch (JeuException e) {
            Dialogues.erreur(ecranAdmin, e.getMessage());
        }
    }
}
