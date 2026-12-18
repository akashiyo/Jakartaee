package Exercices.VenteVehiculesGUI.ui;

import javax.swing.border.AbstractBorder;
import java.awt.BasicStroke;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;

/** Bordure arrondie grise, qui devient noire quand le champ a le focus. */
public class BordureArrondie extends AbstractBorder {

    private final int margeVerticale;
    private final int margeHorizontale;

    public BordureArrondie(int margeVerticale, int margeHorizontale) {
        this.margeVerticale = margeVerticale;
        this.margeHorizontale = margeHorizontale;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int largeur, int hauteur) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(c.isFocusOwner() ? Theme.NOIR : Theme.GRIS_CLAIR);
        g2.setStroke(new BasicStroke(1.5f));
        g2.draw(new RoundRectangle2D.Float(x + 0.75f, y + 0.75f, largeur - 1.5f, hauteur - 1.5f,
                Theme.ARRONDI, Theme.ARRONDI));
        g2.dispose();
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(margeVerticale, margeHorizontale, margeVerticale, margeHorizontale);
    }

    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
        insets.set(margeVerticale, margeHorizontale, margeVerticale, margeHorizontale);
        return insets;
    }
}
