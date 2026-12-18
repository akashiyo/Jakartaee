package Exercices.VenteVehiculesGUI.ui;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;

/** Barre de défilement fine et arrondie, sans flèches. */
public class BarreDefilementUI extends BasicScrollBarUI {

    @Override
    protected void configureScrollBarColors() {
        thumbColor = Theme.GRIS_CLAIR;
        trackColor = Theme.BLANC;
    }

    @Override
    protected JButton createDecreaseButton(int orientation) {
        return boutonInvisible();
    }

    @Override
    protected JButton createIncreaseButton(int orientation) {
        return boutonInvisible();
    }

    @Override
    protected void paintTrack(Graphics g, JComponent c, Rectangle zone) {
        g.setColor(trackColor);
        g.fillRect(zone.x, zone.y, zone.width, zone.height);
    }

    @Override
    protected void paintThumb(Graphics g, JComponent c, Rectangle zone) {
        if (zone.isEmpty()) {
            return;
        }
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(isThumbRollover() ? Theme.GRIS : thumbColor);
        g2.fillRoundRect(zone.x + 3, zone.y + 3, zone.width - 6, zone.height - 6, 8, 8);
        g2.dispose();
    }

    private static JButton boutonInvisible() {
        JButton bouton = new JButton();
        Dimension zero = new Dimension(0, 0);
        bouton.setPreferredSize(zero);
        bouton.setMinimumSize(zero);
        bouton.setMaximumSize(zero);
        return bouton;
    }
}
