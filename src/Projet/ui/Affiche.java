package Projet.ui;

import Projet.ui.composants.Theme;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;

/**
 * Panneau décoratif noir affiché à gauche de la connexion et du menu :
 * le titre du jeu et une route de nuit dessinée en perspective, éclairée par deux phares.
 */
public class Affiche extends JPanel {

    private final String sousTitre;

    public Affiche(String sousTitre) {
        this.sousTitre = sousTitre;
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int l = getWidth();
        int h = getHeight();
        dessinerRoute(g2, l, h);

        // Titre et sous-titre
        g2.setColor(Color.WHITE);
        g2.setFont(Theme.police(Font.BOLD, 46));
        g2.drawString("NUIT", 48, 110);
        g2.drawString("BLANCHE", 48, 162);
        g2.setFont(Theme.police(Font.PLAIN, 15));
        g2.setColor(Theme.GRIS_CLAIR);
        g2.drawString(sousTitre, 50, 196);
        g2.dispose();
    }

    /** Route en perspective : un trapèze qui se resserre vers un point de fuite. */
    private void dessinerRoute(Graphics2D g2, int l, int h) {
        int fuiteX = l / 2;
        int fuiteY = (int) (h * 0.42);
        int basGauche = (int) (l * 0.08);
        int basDroite = (int) (l * 0.92);

        Polygon route = new Polygon(new int[]{fuiteX - 4, fuiteX + 4, basDroite, basGauche},
                new int[]{fuiteY, fuiteY, h, h}, 4);
        g2.setColor(new Color(0x1C1C1C));
        g2.fill(route);

        // Bords de la route
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(3));
        g2.drawLine(fuiteX - 4, fuiteY, basGauche, h);
        g2.drawLine(fuiteX + 4, fuiteY, basDroite, h);

        // Lignes pointillées entre les voies : les traits grandissent en se rapprochant
        for (double voie : new double[]{1 / 3.0, 2 / 3.0}) {
            int basX = (int) (basGauche + (basDroite - basGauche) * voie);
            for (int i = 0; i < 12; i++) {
                double t1 = Math.pow(i / 12.0, 2);
                double t2 = Math.pow((i + 0.5) / 12.0, 2);
                g2.setStroke(new BasicStroke((float) (1 + 4 * t2)));
                g2.drawLine((int) (fuiteX + (basX - fuiteX) * t1), (int) (fuiteY + (h - fuiteY) * t1),
                        (int) (fuiteX + (basX - fuiteX) * t2), (int) (fuiteY + (h - fuiteY) * t2));
            }
        }

        // Deux phares au loin, avec un halo dégradé
        for (int dx : new int[]{-14, 14}) {
            float rayon = 46;
            int cx = fuiteX + dx;
            int cy = fuiteY + 50;
            g2.setPaint(new RadialGradientPaint(cx, cy, rayon, new float[]{0f, 0.25f, 1f},
                    new Color[]{new Color(255, 255, 255, 230), new Color(255, 255, 255, 90), new Color(255, 255, 255, 0)}));
            g2.fillOval((int) (cx - rayon), (int) (cy - rayon), (int) (2 * rayon), (int) (2 * rayon));
        }
    }
}
