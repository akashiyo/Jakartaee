package Exercices.VenteVehiculesGUI.ui;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Window;

/**
 * Boîtes de dialogue noir et blanc avec boutons arrondis (remplacent JOptionPane).
 * Les messages sont du texte simple : les caractères spéciaux sont échappés ici, et "\n" passe à la ligne.
 */
public final class Dialogues {

    private Dialogues() {
    }

    public static void information(Component parent, String titre, String message) {
        afficher(parent, titre, message, null, "OK", null);
    }

    public static void erreur(Component parent, String message) {
        afficher(parent, "Attention", message, null, "OK", null);
    }

    public static boolean confirmer(Component parent, String titre, String message, String boutonOui) {
        return afficher(parent, titre, message, null, boutonOui, "Annuler");
    }

    /** Demande un texte sur plusieurs lignes. Renvoie null si l'utilisateur annule ou ne saisit rien. */
    public static String saisirTexte(Component parent, String titre, String message, String boutonOui) {
        JTextArea zone = Theme.zoneTexte(2);
        JComponent defilement = Theme.defilement(zone);
        defilement.setPreferredSize(new Dimension(380, 120));
        boolean valide = afficher(parent, titre, message, defilement, boutonOui, "Annuler");
        String texte = zone.getText().trim();
        return valide && !texte.isEmpty() ? texte : null;
    }

    /** Construit et affiche la boîte. Renvoie true si l'utilisateur a cliqué sur le bouton principal. */
    private static boolean afficher(Component parent, String titre, String message, JComponent contenu,
                                    String boutonOui, String boutonNon) {
        Window fenetre = parent == null ? null : SwingUtilities.getWindowAncestor(parent);
        JDialog dialogue = new JDialog(fenetre, titre, JDialog.ModalityType.APPLICATION_MODAL);
        boolean[] resultat = {false};

        JPanel panneau = new JPanel(new BorderLayout(0, 16));
        panneau.setBackground(Theme.BLANC);
        panneau.setBorder(Theme.marges(24));

        JPanel textes = new JPanel(new BorderLayout(0, 8));
        textes.setOpaque(false);
        JLabel labelTitre = new JLabel(titre);
        labelTitre.setFont(Theme.police(Font.BOLD, 17));
        textes.add(labelTitre, BorderLayout.NORTH);
        JLabel labelMessage = new JLabel("<html><div style='width:320px'>"
                + Theme.html(message) + "</div></html>");
        labelMessage.setFont(Theme.police(Font.PLAIN, 14));
        labelMessage.setForeground(Theme.GRIS_FONCE);
        textes.add(labelMessage, BorderLayout.CENTER);
        panneau.add(textes, BorderLayout.NORTH);

        if (contenu != null) {
            panneau.add(contenu, BorderLayout.CENTER);
        }

        JPanel boutons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        boutons.setOpaque(false);
        if (boutonNon != null) {
            BoutonArrondi non = new BoutonArrondi(boutonNon, BoutonArrondi.Style.CONTOUR);
            non.addActionListener(e -> dialogue.dispose());
            boutons.add(non);
        }
        BoutonArrondi oui = new BoutonArrondi(boutonOui, BoutonArrondi.Style.PLEIN);
        oui.addActionListener(e -> {
            resultat[0] = true;
            dialogue.dispose();
        });
        boutons.add(oui);
        panneau.add(boutons, BorderLayout.SOUTH);

        dialogue.setContentPane(panneau);
        dialogue.getRootPane().setDefaultButton(contenu == null ? oui : null);
        dialogue.getRootPane().setBorder(BorderFactory.createLineBorder(Theme.NOIR));
        dialogue.pack();
        dialogue.setResizable(false);
        dialogue.setLocationRelativeTo(fenetre);
        dialogue.setVisible(true);
        return resultat[0];
    }
}
