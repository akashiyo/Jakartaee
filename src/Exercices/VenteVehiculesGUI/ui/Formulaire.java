package Exercices.VenteVehiculesGUI.ui;

import javax.swing.Box;
import javax.swing.JComponent;
import javax.swing.JPanel;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

/** Formulaire vertical : chaque champ est précédé de son étiquette et prend toute la largeur. */
public class Formulaire extends JPanel {

    private int ligne;

    public Formulaire() {
        super(new GridBagLayout());
        setOpaque(false);
    }

    public Formulaire champ(String etiquette, JComponent composant) {
        GridBagConstraints c = contraintes(new Insets(ligne == 0 ? 0 : 12, 0, 6, 0));
        add(Theme.etiquette(etiquette), c);
        add(composant, contraintes(new Insets(0, 0, 0, 0)));
        return this;
    }

    /** Ajoute un composant sans étiquette, espacé comme un champ (par exemple deux champs côte à côte). */
    public Formulaire ligne(JComponent composant) {
        add(composant, contraintes(new Insets(ligne == 0 ? 0 : 12, 0, 0, 0)));
        return this;
    }

    /** Deux champs côte à côte, chacun avec son étiquette. */
    public static JPanel paire(String etiquette1, JComponent champ1, String etiquette2, JComponent champ2) {
        JPanel paire = new JPanel(new java.awt.GridLayout(1, 2, 16, 0));
        paire.setOpaque(false);
        paire.add(new Formulaire().champ(etiquette1, champ1));
        paire.add(new Formulaire().champ(etiquette2, champ2));
        return paire;
    }

    /** Ajoute un composant (souvent une rangée de boutons) après un espace. */
    public Formulaire composant(JComponent composant) {
        add(composant, contraintes(new Insets(20, 0, 0, 0)));
        return this;
    }

    /** Pousse tout le contenu vers le haut quand le formulaire est plus haut que nécessaire. */
    public Formulaire finir() {
        GridBagConstraints c = contraintes(new Insets(0, 0, 0, 0));
        c.weighty = 1;
        add(Box.createGlue(), c);
        return this;
    }

    private GridBagConstraints contraintes(Insets marges) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = ligne++;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.NORTHWEST;
        c.insets = marges;
        return c;
    }
}
