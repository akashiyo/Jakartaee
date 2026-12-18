package Projet.ui;

import Projet.model.Difficulte;
import Projet.ui.composants.BoutonArrondi;
import Projet.ui.composants.Theme;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.util.Map;
import java.util.function.Consumer;

/** Menu principal : choix de la difficulté, record personnel, accès au jeu et au classement. */
public class EcranMenu extends JPanel {

    private final JLabel bienvenue = Theme.titre(" "); // texte provisoire : un libellé vide aurait une hauteur nulle
    private final JLabel record = Theme.sousTitre(" ");
    private final SelecteurDifficulte selecteur = new SelecteurDifficulte();
    private final BoutonArrondi jouer = new BoutonArrondi("JOUER", BoutonArrondi.Style.PLEIN);
    private final BoutonArrondi classement = new BoutonArrondi("Classement", BoutonArrondi.Style.CONTOUR);
    private final BoutonArrondi administration = new BoutonArrondi("Administration", BoutonArrondi.Style.CONTOUR);
    private final BoutonArrondi deconnexion = new BoutonArrondi("Se déconnecter", BoutonArrondi.Style.CONTOUR);

    /** Records du joueur pour chaque difficulté, fournis par le contrôleur. */
    private Map<Difficulte, Integer> records = Map.of();

    public EcranMenu() {
        super(new GridLayout(1, 2));
        add(new Affiche("Un jeu de conduite de nuit, en noir et blanc."));
        add(panneauMenu());

        jouer.setFont(Theme.police(Font.BOLD, 16));
        jouer.setPreferredSize(new Dimension(0, 54));
        selecteur.setSurChangement(d -> majRecord());
    }

    private JPanel panneauMenu() {
        // Colonne de largeur fixe ; sa hauteur s'adapte au contenu
        JPanel colonne = new JPanel() {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(360, super.getPreferredSize().height);
            }
        };
        colonne.setLayout(new BoxLayout(colonne, BoxLayout.Y_AXIS));
        colonne.setOpaque(false);

        ajouter(colonne, bienvenue, 6);
        ajouter(colonne, Theme.sousTitre("Choisis ta difficulté et prends la route."), 30);
        ajouter(colonne, Theme.etiquette("Difficulté"), 8);
        ajouter(colonne, selecteur, 10);
        ajouter(colonne, record, 24);
        ajouter(colonne, jouer, 12);
        ajouter(colonne, classement, 10);
        ajouter(colonne, administration, 10);
        ajouter(colonne, deconnexion, 28);
        ajouter(colonne, aide(), 0);

        JPanel droite = new JPanel(new GridBagLayout());
        droite.setBackground(Theme.BLANC);
        droite.add(colonne);
        return droite;
    }

    /** Rappel des commandes du jeu. */
    private JComponent aide() {
        JLabel aide = new JLabel("<html><b>Commandes</b><br>"
                + "← →  ou  Q D : changer de voie<br>"
                + "Espace  ou  ↑ : sauter les barrières<br>"
                + "P : pause  ·  Échap : quitter la partie</html>");
        aide.setFont(Theme.police(Font.PLAIN, 13));
        aide.setForeground(Theme.GRIS_FONCE);
        return aide;
    }

    private static void ajouter(JPanel colonne, JComponent composant, int espaceApres) {
        composant.setAlignmentX(Component.LEFT_ALIGNMENT);
        composant.setMaximumSize(new Dimension(Integer.MAX_VALUE, composant.getPreferredSize().height));
        colonne.add(composant);
        colonne.add(Box.createVerticalStrut(espaceApres));
    }

    /**
     * Met à jour le menu pour le joueur connecté.
     * Le bouton Administration n'apparaît que pour un administrateur.
     */
    public void afficher(String pseudo, boolean admin, Map<Difficulte, Integer> records) {
        this.records = records;
        bienvenue.setText("Salut " + pseudo + " !");
        administration.setVisible(admin);
        majRecord();
    }

    private void majRecord() {
        int valeur = records.getOrDefault(selecteur.getSelection(), 0);
        record.setText(valeur > 0
                ? "Ton record en " + selecteur.getSelection().getLibelle() + " : " + valeur + " points"
                : "Pas encore de score en " + selecteur.getSelection().getLibelle() + ".");
    }

    // ---------- Actions branchées par le contrôleur ----------

    public void setActionJouer(Consumer<Difficulte> action) {
        jouer.addActionListener(e -> action.accept(selecteur.getSelection()));
    }

    public void setActionClassement(Consumer<Difficulte> action) {
        classement.addActionListener(e -> action.accept(selecteur.getSelection()));
    }

    public void setActionAdministration(Runnable action) {
        administration.addActionListener(e -> action.run());
    }

    public void setActionDeconnexion(Runnable action) {
        deconnexion.addActionListener(e -> action.run());
    }
}
