package Exercices.VenteVehiculesGUI.ui;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;

/** Panneau blanc aux coins arrondis, avec un fin contour gris. */
public class CarteArrondie extends JPanel {

    public CarteArrondie(LayoutManager layout) {
        super(layout);
        setOpaque(false);
        setBorder(Theme.marges(24));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        RoundRectangle2D forme = new RoundRectangle2D.Float(0.75f, 0.75f, getWidth() - 1.5f, getHeight() - 1.5f,
                Theme.ARRONDI + 6, Theme.ARRONDI + 6);
        g2.setColor(Theme.BLANC);
        g2.fill(forme);
        g2.setColor(Theme.GRIS_CLAIR);
        g2.setStroke(new BasicStroke(1.5f));
        g2.draw(forme);
        g2.dispose();
        super.paintComponent(g);
    }
}
