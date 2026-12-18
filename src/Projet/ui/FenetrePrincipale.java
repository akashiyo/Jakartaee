package Projet.ui;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.Dimension;

/**
 * La fenêtre unique du jeu. Elle empile les écrans (connexion, menu, jeu, classement, administration)
 * avec un CardLayout et n'en montre qu'un à la fois.
 */
public class FenetrePrincipale extends JFrame {

    private final CardLayout cartes = new CardLayout();
    private final JPanel racine = new JPanel(cartes);

    public FenetrePrincipale() {
        super("Nuit Blanche");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 680));
        setSize(1100, 780);
        setLocationRelativeTo(null);
        setContentPane(racine);
    }

    /** Ajoute un écran, identifié par son nom. */
    public void ajouterEcran(String nom, JComponent ecran) {
        racine.add(ecran, nom);
    }

    /** Affiche l'écran demandé. */
    public void afficher(String nom) {
        cartes.show(racine, nom);
    }
}
