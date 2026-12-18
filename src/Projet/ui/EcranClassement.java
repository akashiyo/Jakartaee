package Projet.ui;

import Projet.model.Difficulte;
import Projet.model.Score;
import Projet.ui.composants.Theme;

import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Consumer;

/** Les 10 meilleurs scores d'une difficulté. Les lignes du joueur connecté sont en gras. */
public class EcranClassement extends EcranTableau {

    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final SelecteurDifficulte selecteur = new SelecteurDifficulte();
    private String pseudoConnecte = "";

    public EcranClassement() {
        super("Classement", "Rang", "Joueur", "Score", "Date");
        selecteur.setPreferredSize(new Dimension(360, 48));
        ajouterSousLeTitre(selecteur);
        table.getColumnModel().getColumn(0).setMaxWidth(80);

        // Rendu des cellules : en gras pour les scores du joueur connecté
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valeur, boolean selectionne,
                                                           boolean focus, int ligne, int colonne) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(t, valeur, selectionne, false, ligne, colonne);
                label.setBorder(new EmptyBorder(0, 12, 0, 12));
                boolean moi = pseudoConnecte.equalsIgnoreCase(String.valueOf(t.getValueAt(ligne, 1)));
                label.setFont(Theme.police(moi ? Font.BOLD : Font.PLAIN, 14));
                return label;
            }
        });
    }

    /** Remplit le tableau avec les scores fournis par le contrôleur. */
    public void afficher(Difficulte difficulte, List<Score> scores, String pseudoConnecte) {
        this.pseudoConnecte = pseudoConnecte;
        selecteur.selectionner(difficulte, false);
        modele.setRowCount(0);
        int rang = 1;
        for (Score score : scores) {
            modele.addRow(new Object[]{rang++, score.pseudo(), score.points(), score.date().format(FORMAT_DATE)});
        }
        sousTitre.setText(scores.isEmpty()
                ? "Aucun score en " + difficulte.getLibelle() + " pour l'instant : à toi de jouer !"
                : "Les " + scores.size() + " meilleurs scores en " + difficulte.getLibelle()
                + ". Tes scores sont en gras.");
    }

    /** Le contrôleur est prévenu quand le joueur choisit une autre difficulté. */
    public void setActionChangerDifficulte(Consumer<Difficulte> action) {
        selecteur.setSurChangement(action);
    }
}
