package Projet.ui;

import Projet.model.StatistiquesJoueur;
import Projet.ui.composants.BoutonArrondi;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Page réservée à l'administrateur : liste des joueurs avec leurs statistiques,
 * suppression d'un joueur et remise à zéro du classement.
 */
public class EcranAdmin extends EcranTableau {

    private final BoutonArrondi supprimer = new BoutonArrondi("Supprimer le joueur", BoutonArrondi.Style.PLEIN);
    private final BoutonArrondi reinitialiser = new BoutonArrondi("Remettre le classement à zéro",
            BoutonArrondi.Style.CONTOUR);
    private List<StatistiquesJoueur> lignes = new ArrayList<>();
    private String pseudoConnecte = "";

    public EcranAdmin() {
        super("Administration", "Joueur", "Rôle", "Parties jouées", "Meilleur score");
        ajouterAction(reinitialiser);
        ajouterAction(supprimer);
        table.getSelectionModel().addListSelectionListener(e -> majBoutons());
    }

    /** Remplit le tableau avec les statistiques fournies par le contrôleur. */
    public void afficher(List<StatistiquesJoueur> statistiques, String pseudoConnecte) {
        this.lignes = statistiques;
        this.pseudoConnecte = pseudoConnecte;
        modele.setRowCount(0);
        for (StatistiquesJoueur s : statistiques) {
            modele.addRow(new Object[]{s.pseudo(), s.admin() ? "Administrateur" : "Joueur", s.nbParties(),
                    s.meilleurScore()});
        }
        sousTitre.setText(statistiques.size() + " compte(s). Supprimer un joueur efface aussi ses scores.");
        majBoutons();
    }

    /** Le bouton Supprimer n'est actif que si un autre joueur que soi est sélectionné. */
    private void majBoutons() {
        StatistiquesJoueur selection = selection();
        boolean moi = selection != null && selection.pseudo().equalsIgnoreCase(pseudoConnecte);
        supprimer.setEnabled(selection != null && !moi);
        supprimer.setText(moi ? "Impossible de te supprimer toi-même" : "Supprimer le joueur");
    }

    private StatistiquesJoueur selection() {
        int ligne = table.getSelectedRow();
        return ligne >= 0 && ligne < lignes.size() ? lignes.get(ligne) : null;
    }

    // ---------- Actions branchées par le contrôleur ----------

    public void setActionSupprimer(Consumer<String> action) {
        supprimer.addActionListener(e -> {
            StatistiquesJoueur selection = selection();
            if (selection != null) {
                action.accept(selection.pseudo());
            }
        });
    }

    public void setActionReinitialiser(Runnable action) {
        reinitialiser.addActionListener(e -> action.run());
    }
}
