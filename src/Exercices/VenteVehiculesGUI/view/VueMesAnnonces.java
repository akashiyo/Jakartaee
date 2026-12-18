package Exercices.VenteVehiculesGUI.view;

import Exercices.VenteVehicules.Annonce;
import Exercices.VenteVehiculesGUI.ui.BoutonArrondi;
import Exercices.VenteVehiculesGUI.ui.CarteArrondie;
import Exercices.VenteVehiculesGUI.ui.Formulaire;
import Exercices.VenteVehiculesGUI.ui.Theme;
import Exercices.VenteVehiculesGUI.util.Saisie;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

/** Les annonces de l'utilisateur et le formulaire pour modifier celle qui est sélectionnée. */
public class VueMesAnnonces extends Vue {

    private final JLabel sousTitre = Theme.sousTitre("");
    private final DefaultTableModel modele = Theme.modeleTableau("N°", "Véhicule", "Année", "Kilométrage", "Prix");
    private final JTable table = new JTable(modele);

    private final JLabel vehicule = new JLabel(" ");
    private final JTextField prix = Theme.champTexte(10);
    private final JTextField kilometrage = Theme.champTexte(10);
    private final JTextArea description = Theme.zoneTexte(2);
    private final BoutonArrondi enregistrer = new BoutonArrondi("Enregistrer les modifications", BoutonArrondi.Style.PLEIN);
    private final BoutonArrondi retirer = new BoutonArrondi("Retirer l'annonce", BoutonArrondi.Style.CONTOUR);

    public VueMesAnnonces() {
        super(new BorderLayout(20, 0));
        setBorder(Theme.marges(28));

        add(Theme.entete("Mes annonces", sousTitre), BorderLayout.NORTH);

        Theme.styliserTableau(table);
        table.getColumnModel().getColumn(0).setMaxWidth(55);
        table.getColumnModel().getColumn(1).setPreferredWidth(200);
        add(Theme.defilement(table), BorderLayout.CENTER);
        add(panneauEdition(), BorderLayout.EAST);
    }

    private JPanel panneauEdition() {
        vehicule.setFont(Theme.police(Font.BOLD, 17));

        JPanel boutons = new JPanel(new GridLayout(2, 1, 0, 10));
        boutons.setOpaque(false);
        boutons.add(enregistrer);
        boutons.add(retirer);

        JComponent zoneDescription = Theme.defilement(description);
        zoneDescription.setPreferredSize(new Dimension(0, 140));

        Formulaire formulaire = new Formulaire()
                .ligne(vehicule)
                .champ("Prix (€)", prix)
                .champ("Kilométrage", kilometrage)
                .champ("Description", zoneDescription)
                .composant(boutons)
                .finir();

        CarteArrondie carte = new CarteArrondie(new BorderLayout());
        carte.setPreferredSize(new Dimension(340, 0));
        carte.add(formulaire, BorderLayout.CENTER);
        return carte;
    }

    // ---------- Événements ----------

    public void surSelection(Runnable action) {
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                action.run();
            }
        });
    }

    public void surEnregistrement(Runnable action) {
        enregistrer.addActionListener(e -> action.run());
    }

    public void surRetrait(Runnable action) {
        retirer.addActionListener(e -> action.run());
    }

    // ---------- Affichage ----------

    public void afficherAnnonces(List<Annonce> annonces, String texteSousTitre) {
        modele.setRowCount(0);
        for (Annonce a : annonces) {
            modele.addRow(new Object[]{
                    a.getId(),
                    a.getVehicule().getMarque() + " " + a.getVehicule().getModele(),
                    a.getVehicule().getAnnee(),
                    Saisie.formater(a.getVehicule().getKilometrage()) + " km",
                    a.getPrixFormate()});
        }
        sousTitre.setText(texteSousTitre);
    }

    public int getLigneSelectionnee() {
        return table.getSelectedRow();
    }

    public void selectionnerLigne(int ligne) {
        table.setRowSelectionInterval(ligne, ligne);
    }

    public void effacerSelection() {
        table.clearSelection();
    }

    /** Remplit le formulaire avec l'annonce (null = aucune : formulaire grisé). */
    public void afficherEdition(Annonce annonce) {
        boolean active = annonce != null;
        vehicule.setText(active ? annonce.getTitre() : "Aucune annonce sélectionnée");
        vehicule.setForeground(active ? Theme.NOIR : Theme.GRIS);
        prix.setText(active ? String.valueOf(annonce.getPrix()) : "");
        kilometrage.setText(active ? String.valueOf(annonce.getVehicule().getKilometrage()) : "");
        description.setText(active ? annonce.getDescription() : "");
        for (JComponent c : new JComponent[]{prix, kilometrage, description, enregistrer, retirer}) {
            c.setEnabled(active);
        }
    }

    // ---------- Valeurs saisies ----------

    public String getPrix() {
        return prix.getText();
    }

    public String getKilometrage() {
        return kilometrage.getText();
    }

    public String getDescription() {
        return description.getText();
    }
}
