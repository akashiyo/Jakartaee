package Projet.ui;

import Projet.ui.composants.BoutonArrondi;
import Projet.ui.composants.Theme;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

/**
 * Base commune des écrans qui affichent un tableau (classement, administration) :
 * un titre, un sous-titre, un bouton Retour en haut à droite, le tableau au centre
 * et une rangée de boutons en bas. Les classes filles remplissent le tableau.
 */
public abstract class EcranTableau extends JPanel {

    protected final JLabel sousTitre = Theme.sousTitre(" ");
    protected final DefaultTableModel modele;
    protected final JTable table;
    protected final JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
    private final JPanel centre = new JPanel(new BorderLayout(0, 16));
    private final BoutonArrondi retour = new BoutonArrondi("← Retour au menu", BoutonArrondi.Style.CONTOUR);

    protected EcranTableau(String titre, String... colonnes) {
        super(new BorderLayout(0, 20));
        setBackground(Theme.BLANC);
        setBorder(Theme.marges(40));

        modele = Theme.modeleTableau(colonnes);
        table = new JTable(modele);
        Theme.styliserTableau(table);

        JPanel textes = new JPanel(new GridLayout(2, 1, 0, 4));
        textes.setOpaque(false);
        textes.add(Theme.titre(titre));
        textes.add(sousTitre);

        JPanel haut = new JPanel(new BorderLayout());
        haut.setOpaque(false);
        haut.add(textes, BorderLayout.CENTER);
        JPanel droite = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        droite.setOpaque(false);
        droite.add(retour);
        haut.add(droite, BorderLayout.EAST);
        add(haut, BorderLayout.NORTH);

        // Zone centrale : un emplacement optionnel au-dessus du tableau, puis le tableau
        centre.setOpaque(false);
        centre.add(Theme.defilement(table), BorderLayout.CENTER);
        add(centre, BorderLayout.CENTER);

        actions.setOpaque(false);
        add(actions, BorderLayout.SOUTH);
    }

    /** Ajoute un composant (souvent un bouton) dans la rangée du bas. */
    protected void ajouterAction(JComponent composant) {
        actions.add(composant);
    }

    /** Ajoute un composant au-dessus du tableau, sous le titre (aligné à gauche). */
    protected void ajouterSousLeTitre(JComponent composant) {
        JPanel ligne = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        ligne.setOpaque(false);
        ligne.add(composant);
        centre.add(ligne, BorderLayout.NORTH);
    }

    public void setActionRetour(Runnable action) {
        retour.addActionListener(e -> action.run());
    }
}
