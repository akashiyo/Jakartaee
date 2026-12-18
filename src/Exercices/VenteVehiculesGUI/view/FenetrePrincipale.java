package Exercices.VenteVehiculesGUI.view;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.Dimension;

/** La fenêtre : affiche l'écran de connexion ou l'application. */
public class FenetrePrincipale extends JFrame {

    private static final String CONNEXION = "connexion";
    private static final String APPLICATION = "application";

    private final CardLayout cartes = new CardLayout();
    private final JPanel racine = new JPanel(cartes);
    private JComponent application;

    public FenetrePrincipale(JComponent ecranConnexion) {
        super("AutoParticuliers");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1100, 660));
        setSize(1300, 780);
        setLocationRelativeTo(null);

        racine.add(ecranConnexion, CONNEXION);
        setContentPane(racine);
    }

    /** Remplace l'application précédente (le menu dépend du rôle de l'utilisateur connecté). */
    public void afficherApplication(JComponent nouvelleApplication) {
        if (application != null) {
            racine.remove(application);
        }
        application = nouvelleApplication;
        racine.add(application, APPLICATION);
        cartes.show(racine, APPLICATION);
    }

    public void afficherConnexion() {
        cartes.show(racine, CONNEXION);
    }
}
