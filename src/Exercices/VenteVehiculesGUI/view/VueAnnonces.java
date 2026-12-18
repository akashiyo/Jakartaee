package Exercices.VenteVehiculesGUI.view;

import Exercices.VenteVehicules.Annonce;
import Exercices.VenteVehiculesGUI.ui.BoutonArrondi;
import Exercices.VenteVehiculesGUI.ui.CarteArrondie;
import Exercices.VenteVehiculesGUI.ui.Theme;
import Exercices.VenteVehiculesGUI.util.Saisie;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

/** Liste des véhicules à vendre, barre de recherche et fiche détaillée. */
public class VueAnnonces extends Vue {

    private final JLabel sousTitre = Theme.sousTitre("");
    private final JTextField recherche = Theme.champTexte(16);
    private final JTextField prixMax = Theme.champTexte(7);
    private final DefaultTableModel modele = Theme.modeleTableau(
            "N°", "Véhicule", "Année", "Kilométrage", "Carburant", "Prix", "Vendeur");
    private final JTable table = new JTable(modele);
    private final FicheAnnonce fiche = new FicheAnnonce();
    private final BoutonArrondi rechercher = new BoutonArrondi("Rechercher", BoutonArrondi.Style.PLEIN);
    private final BoutonArrondi toutAfficher = new BoutonArrondi("Tout afficher", BoutonArrondi.Style.CONTOUR);
    private final BoutonArrondi contacter = new BoutonArrondi("Contacter le vendeur", BoutonArrondi.Style.PLEIN);
    private final BoutonArrondi supprimer = new BoutonArrondi("Supprimer l'annonce", BoutonArrondi.Style.CONTOUR);

    /** @param avecSuppression true pour afficher le bouton « Supprimer l'annonce » (administrateur) */
    public VueAnnonces(boolean avecSuppression) {
        super(new BorderLayout(20, 0));
        setBorder(Theme.marges(28));

        JPanel haut = new JPanel(new BorderLayout());
        haut.setOpaque(false);
        haut.add(Theme.entete("Véhicules à vendre", sousTitre), BorderLayout.NORTH);
        haut.add(barreDeRecherche(), BorderLayout.CENTER);
        add(haut, BorderLayout.NORTH);

        Theme.styliserTableau(table);
        int[] largeurs = {45, 160, 60, 110, 95, 95, 85};
        for (int i = 0; i < largeurs.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(largeurs[i]);
        }
        table.getColumnModel().getColumn(0).setMaxWidth(55);
        add(Theme.defilement(table), BorderLayout.CENTER);
        add(panneauDetail(avecSuppression), BorderLayout.EAST);
    }

    private JPanel barreDeRecherche() {
        JPanel barre = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        barre.setOpaque(false);
        barre.setBorder(new EmptyBorder(0, 0, 16, 0));
        barre.add(Theme.etiquette("Marque ou modèle  "));
        barre.add(recherche);
        barre.add(Theme.etiquette("     Prix max (€)  "));
        barre.add(prixMax);
        barre.add(espace(16));
        barre.add(rechercher);
        barre.add(espace(8));
        barre.add(toutAfficher);
        return barre;
    }

    private JPanel panneauDetail(boolean avecSuppression) {
        CarteArrondie carte = new CarteArrondie(new BorderLayout(0, 16));
        carte.setPreferredSize(new Dimension(300, 0));
        carte.add(fiche, BorderLayout.CENTER);

        JPanel boutons = new JPanel(new GridLayout(avecSuppression ? 2 : 1, 1, 0, 10));
        boutons.setOpaque(false);
        boutons.add(contacter);
        if (avecSuppression) {
            boutons.add(supprimer);
        }
        carte.add(boutons, BorderLayout.SOUTH);
        return carte;
    }

    // ---------- Événements ----------

    public void surRecherche(Runnable action) {
        rechercher.addActionListener(e -> action.run());
        recherche.addActionListener(e -> action.run());
        prixMax.addActionListener(e -> action.run());
    }

    public void surToutAfficher(Runnable action) {
        toutAfficher.addActionListener(e -> action.run());
    }

    public void surSelection(Runnable action) {
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                action.run();
            }
        });
    }

    public void surContact(Runnable action) {
        contacter.addActionListener(e -> action.run());
    }

    public void surSuppression(Runnable action) {
        supprimer.addActionListener(e -> action.run());
    }

    // ---------- Filtres ----------

    public String getRecherche() {
        return recherche.getText();
    }

    public String getPrixMax() {
        return prixMax.getText();
    }

    public void viderPrixMax() {
        prixMax.setText("");
    }

    public void viderFiltres() {
        recherche.setText("");
        prixMax.setText("");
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
                    a.getVehicule().getCarburant().getLibelle(),
                    a.getPrixFormate(),
                    a.getVendeur().getPseudo()});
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

    /** Affiche la fiche de l'annonce (null = aucune) et active les boutons. */
    public void afficherDetail(Annonce annonce, boolean estMienne) {
        fiche.afficher(annonce);
        contacter.setEnabled(annonce != null && !estMienne);
        contacter.setText(annonce != null && estMienne ? "C'est ton annonce" : "Contacter le vendeur");
        supprimer.setEnabled(annonce != null);
    }

    private static JPanel espace(int largeur) {
        JPanel espace = new JPanel();
        espace.setOpaque(false);
        espace.setPreferredSize(new Dimension(largeur, 1));
        return espace;
    }
}
