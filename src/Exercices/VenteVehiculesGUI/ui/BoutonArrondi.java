package Exercices.VenteVehiculesGUI.ui;

import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;

/**
 * Bouton aux bords arrondis, dessiné à la main pour garder la palette noir et blanc.
 *
 * Styles :
 *  - PLEIN   : fond noir, texte blanc (action principale)
 *  - CONTOUR : fond blanc, bord et texte noirs (action secondaire)
 *  - INVERSE : fond blanc, texte noir, sans bord (sur un fond noir)
 *  - NAV     : bouton de menu, noir quand il est sélectionné, transparent sinon
 */
public class BoutonArrondi extends JButton {

    public enum Style { PLEIN, CONTOUR, INVERSE, NAV }

    private final Style style;
    private boolean selectionne;

    public BoutonArrondi(String texte, Style style) {
        super(texte);
        this.style = style;
        setFont(Theme.police(Font.BOLD, 13));
        setBorder(new EmptyBorder(10, 20, 10, 20));
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);
        setRolloverEnabled(true);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        if (style == Style.NAV) {
            setHorizontalAlignment(SwingConstants.LEFT);
            setBorder(new EmptyBorder(11, 16, 11, 16));
        }
    }

    public void setSelectionne(boolean selectionne) {
        this.selectionne = selectionne;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        boolean survol = getModel().isRollover();
        boolean appui = getModel().isPressed();
        Color fond;
        Color texte;
        Color bord = null;

        if (!isEnabled()) {
            fond = style == Style.PLEIN ? Theme.GRIS_CLAIR : Theme.BLANC;
            texte = Theme.GRIS;
            bord = style == Style.CONTOUR ? Theme.GRIS_CLAIR : null;
        } else {
            switch (style) {
                case PLEIN -> {
                    fond = appui ? Color.BLACK : survol ? Theme.GRIS_FONCE : Theme.NOIR;
                    texte = Theme.BLANC;
                }
                case CONTOUR -> {
                    fond = appui ? Theme.GRIS_CLAIR : survol ? Theme.GRIS_TRES_CLAIR : Theme.BLANC;
                    texte = Theme.NOIR;
                    bord = Theme.NOIR;
                }
                case INVERSE -> {
                    fond = appui ? Theme.GRIS_CLAIR : survol ? Theme.GRIS_TRES_CLAIR : Theme.BLANC;
                    texte = Theme.NOIR;
                }
                default -> { // NAV
                    if (selectionne) {
                        fond = Theme.NOIR;
                        texte = Theme.BLANC;
                    } else {
                        fond = survol ? Theme.GRIS_CLAIR : null;
                        texte = Theme.NOIR;
                    }
                }
            }
        }

        int largeur = getWidth();
        int hauteur = getHeight();
        if (fond != null) {
            g2.setColor(fond);
            g2.fill(new RoundRectangle2D.Float(0, 0, largeur, hauteur, Theme.ARRONDI, Theme.ARRONDI));
        }
        if (bord != null) {
            g2.setColor(bord);
            g2.setStroke(new BasicStroke(1.5f));
            g2.draw(new RoundRectangle2D.Float(0.75f, 0.75f, largeur - 1.5f, hauteur - 1.5f,
                    Theme.ARRONDI, Theme.ARRONDI));
        }

        // Texte centré (ou aligné à gauche pour les boutons de menu)
        g2.setFont(getFont());
        g2.setColor(texte);
        FontMetrics fm = g2.getFontMetrics();
        Insets marges = getInsets();
        int x = getHorizontalAlignment() == SwingConstants.LEFT
                ? marges.left
                : (largeur - fm.stringWidth(getText())) / 2;
        int y = (hauteur - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(getText(), x, y);
        g2.dispose();
    }
}
