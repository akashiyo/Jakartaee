package Projet.ui;

import Projet.model.Difficulte;
import Projet.ui.composants.BoutonArrondi;
import Projet.ui.composants.Theme;

import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.GridLayout;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Trois boutons arrondis côte à côte pour choisir la difficulté ;
 * le bouton choisi est noir. Utilisé par le menu et par le classement.
 */
public class SelecteurDifficulte extends JPanel {

    private final Map<Difficulte, BoutonArrondi> boutons = new EnumMap<>(Difficulte.class);
    private Difficulte selection = Difficulte.NORMAL;
    private Consumer<Difficulte> surChangement = d -> { };

    public SelecteurDifficulte() {
        super(new GridLayout(1, Difficulte.values().length, 4, 0));
        setOpaque(false);
        setBorder(new EmptyBorder(4, 4, 4, 4));
        for (Difficulte difficulte : Difficulte.values()) {
            BoutonArrondi bouton = new BoutonArrondi(difficulte.getLibelle(), BoutonArrondi.Style.NAV);
            bouton.setHorizontalAlignment(SwingConstants.CENTER);
            bouton.addActionListener(e -> selectionner(difficulte, true));
            boutons.put(difficulte, bouton);
            add(bouton);
        }
        selectionner(selection, false);
    }

    /** Sélectionne une difficulté ; prévient l'écouteur seulement si c'est un clic de l'utilisateur. */
    public void selectionner(Difficulte difficulte, boolean notifier) {
        selection = difficulte;
        boutons.forEach((d, b) -> b.setSelectionne(d == difficulte));
        if (notifier) {
            surChangement.accept(difficulte);
        }
    }

    /** Fond gris clair arrondi derrière les trois boutons, comme un interrupteur à plusieurs positions. */
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Theme.GRIS_TRES_CLAIR);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), Theme.ARRONDI + 4, Theme.ARRONDI + 4);
        g2.dispose();
        super.paintComponent(g);
    }

    public Difficulte getSelection() {
        return selection;
    }

    public void setSurChangement(Consumer<Difficulte> surChangement) {
        this.surChangement = surChangement;
    }
}
