package Exercices.VenteVehiculesGUI.view;

import Exercices.VenteVehiculesGUI.ui.BoutonArrondi;
import Exercices.VenteVehiculesGUI.ui.Theme;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;

/** Page réservée à l'administrateur : liste des comptes et suppression. */
public class VueUtilisateurs extends Vue {

    /** Une ligne du tableau, préparée par le contrôleur. */
    public record Ligne(String pseudo, String role, String telephone, int annonces) {
    }

    private final JLabel sousTitre = Theme.sousTitre("");
    private final DefaultTableModel modele = Theme.modeleTableau("Pseudo", "Rôle", "Téléphone", "Annonces en ligne");
    private final JTable table = new JTable(modele);
    private final BoutonArrondi supprimer = new BoutonArrondi("Supprimer l'utilisateur", BoutonArrondi.Style.PLEIN);

    public VueUtilisateurs() {
        super(new BorderLayout());
        setBorder(Theme.marges(28));

        add(Theme.entete("Utilisateurs", sousTitre), BorderLayout.NORTH);

        Theme.styliserTableau(table);
        add(Theme.defilement(table), BorderLayout.CENTER);

        JPanel bas = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        bas.setOpaque(false);
        bas.setBorder(new EmptyBorder(16, 0, 0, 0));
        bas.add(supprimer);
        add(bas, BorderLayout.SOUTH);
    }

    public void surSelection(Runnable action) {
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                action.run();
            }
        });
    }

    public void surSuppression(Runnable action) {
        supprimer.addActionListener(e -> action.run());
    }

    public void afficherUtilisateurs(List<Ligne> lignes, String texteSousTitre) {
        modele.setRowCount(0);
        for (Ligne l : lignes) {
            modele.addRow(new Object[]{l.pseudo(), l.role(), l.telephone(), l.annonces()});
        }
        sousTitre.setText(texteSousTitre);
    }

    public int getLigneSelectionnee() {
        return table.getSelectedRow();
    }

    public void effacerSelection() {
        table.clearSelection();
    }

    /**
     * @param actif    true si le compte sélectionné peut être supprimé
     * @param estMoi   true si le compte sélectionné est celui de l'administrateur connecté
     */
    public void afficherBoutonSuppression(boolean actif, boolean estMoi) {
        supprimer.setEnabled(actif);
        supprimer.setText(estMoi ? "Impossible de supprimer ton propre compte" : "Supprimer l'utilisateur");
    }
}
