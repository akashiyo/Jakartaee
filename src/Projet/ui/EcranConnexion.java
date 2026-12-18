package Projet.ui;

import Projet.ui.composants.BoutonArrondi;
import Projet.ui.composants.Theme;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.util.function.BiConsumer;

/**
 * Écran de connexion et d'inscription.
 * La vue ne vérifie rien elle-même : elle transmet le pseudo et le mot de passe
 * au contrôleur, qui décide quoi faire (principe MVC).
 */
public class EcranConnexion extends JPanel {

    private final JTextField pseudo = Theme.champTexte(18);
    private final JPasswordField motDePasse = Theme.champMotDePasse(18);
    private final JLabel titreFormulaire = Theme.titre("Connexion");
    private final BoutonArrondi boutonPrincipal = new BoutonArrondi("Se connecter", BoutonArrondi.Style.PLEIN);
    private final BoutonArrondi boutonBascule = new BoutonArrondi("Créer un compte", BoutonArrondi.Style.CONTOUR);

    private boolean modeInscription;
    private BiConsumer<String, String> actionConnexion = (p, m) -> { };
    private BiConsumer<String, String> actionInscription = (p, m) -> { };

    public EcranConnexion() {
        super(new GridLayout(1, 2));
        add(new Affiche("Évite les phares. Saute les barrières."));
        add(panneauFormulaire());

        boutonPrincipal.addActionListener(e -> valider());
        motDePasse.addActionListener(e -> valider());
        pseudo.addActionListener(e -> motDePasse.requestFocusInWindow());
        boutonBascule.addActionListener(e -> basculerMode());
    }

    private JPanel panneauFormulaire() {
        // Colonne de largeur fixe ; sa hauteur s'adapte au contenu
        JPanel colonne = new JPanel() {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(340, super.getPreferredSize().height);
            }
        };
        colonne.setLayout(new BoxLayout(colonne, BoxLayout.Y_AXIS));
        colonne.setOpaque(false);

        ajouter(colonne, titreFormulaire, 6);
        ajouter(colonne, Theme.sousTitre("Connecte-toi pour enregistrer tes scores."), 28);
        ajouter(colonne, Theme.etiquette("Pseudo"), 6);
        ajouter(colonne, pseudo, 16);
        ajouter(colonne, Theme.etiquette("Mot de passe"), 6);
        ajouter(colonne, motDePasse, 28);

        JPanel boutons = new JPanel(new GridLayout(2, 1, 0, 10));
        boutons.setOpaque(false);
        boutons.add(boutonPrincipal);
        boutons.add(boutonBascule);
        ajouter(colonne, boutons, 24);
        ajouter(colonne, Theme.sousTitre("Compte administrateur par défaut : admin / admin"), 0);

        // GridBagLayout sans contraintes : la colonne reste centrée dans la moitié droite
        JPanel droite = new JPanel(new GridBagLayout());
        droite.setBackground(Theme.BLANC);
        droite.add(colonne);
        return droite;
    }

    /** Ajoute un composant aligné à gauche, suivi d'un espace vertical. */
    private static void ajouter(JPanel colonne, JComponent composant, int espaceApres) {
        composant.setAlignmentX(Component.LEFT_ALIGNMENT);
        composant.setMaximumSize(new Dimension(Integer.MAX_VALUE, composant.getPreferredSize().height));
        colonne.add(composant);
        colonne.add(Box.createVerticalStrut(espaceApres));
    }

    /** Passe du formulaire de connexion à celui d'inscription, et inversement. */
    private void basculerMode() {
        modeInscription = !modeInscription;
        titreFormulaire.setText(modeInscription ? "Inscription" : "Connexion");
        boutonPrincipal.setText(modeInscription ? "Créer mon compte" : "Se connecter");
        boutonBascule.setText(modeInscription ? "J'ai déjà un compte" : "Créer un compte");
        pseudo.requestFocusInWindow();
    }

    private void valider() {
        String p = pseudo.getText().trim();
        String m = new String(motDePasse.getPassword());
        if (modeInscription) {
            actionInscription.accept(p, m);
        } else {
            actionConnexion.accept(p, m);
        }
    }

    /** Vide les champs et revient en mode connexion (après une déconnexion par exemple). */
    public void reinitialiser() {
        pseudo.setText("");
        motDePasse.setText("");
        if (modeInscription) {
            basculerMode();
        }
    }

    public void setActionConnexion(BiConsumer<String, String> action) {
        this.actionConnexion = action;
    }

    public void setActionInscription(BiConsumer<String, String> action) {
        this.actionInscription = action;
    }
}
