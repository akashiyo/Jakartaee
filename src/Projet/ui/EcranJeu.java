package Projet.ui;

import Projet.model.Partie;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;

/**
 * Écran de jeu. Il se contente d'afficher la partie (via RenduPartie)
 * et de transmettre les touches au contrôleur.
 */
public class EcranJeu extends JPanel {

    private final RenduPartie rendu = new RenduPartie();
    private Partie partie;

    public EcranJeu() {
        setBackground(Color.BLACK);
        setFocusable(true);
    }

    /** Partie à afficher (une nouvelle à chaque lancement). */
    public void setPartie(Partie partie) {
        this.partie = partie;
        repaint();
    }

    /**
     * Associe une touche à une action. On utilise les "key bindings" de Swing plutôt qu'un KeyListener :
     * ils marchent même si un autre composant de la fenêtre a le focus.
     *
     * @param touche nom de la touche au format Swing, par exemple "LEFT", "SPACE" ou "P"
     */
    public void lierTouche(String touche, Runnable action) {
        String nomAction = "action-" + touche;
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(touche), nomAction);
        getActionMap().put(nomAction, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                action.run();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (partie != null) {
            rendu.dessiner((Graphics2D) g, partie, getWidth(), getHeight());
        }
    }
}
