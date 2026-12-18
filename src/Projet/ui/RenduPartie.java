package Projet.ui;

import Projet.model.Barriere;
import Projet.model.Bonus;
import Projet.model.Entite;
import Projet.model.Joueur;
import Projet.model.Partie;
import Projet.model.Route;
import Projet.model.VoitureAdverse;
import Projet.ui.composants.Theme;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;

/**
 * Dessine une partie : la route, les entités, le score et les messages (décompte, pause, accident).
 * Tout est dessiné dans l'espace logique de la route (480 x 720), puis agrandi pour remplir la fenêtre.
 * C'est la seule classe qui sait à quoi ressemblent les objets du modèle.
 */
public class RenduPartie {

    private static final Color ROUTE = new Color(0x1C1C1C);
    private static final Color BAS_COTE = new Color(0x0A0A0A);
    private static final int LONGUEUR_TIRET = 40;

    public void dessiner(Graphics2D gEcran, Partie partie, int largeurEcran, int hauteurEcran) {
        Graphics2D g = (Graphics2D) gEcran.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Mise à l'échelle : la route garde ses proportions et reste centrée
        double echelle = Math.min(largeurEcran / (double) Route.LARGEUR, hauteurEcran / (double) Route.HAUTEUR);
        g.translate((largeurEcran - Route.LARGEUR * echelle) / 2, (hauteurEcran - Route.HAUTEUR * echelle) / 2);
        g.scale(echelle, echelle);
        g.clipRect(0, 0, Route.LARGEUR, Route.HAUTEUR);

        dessinerRoute(g, partie.getDistance());
        for (Entite entite : partie.getEntites()) {
            dessinerEntite(g, entite);
        }
        dessinerJoueur(g, partie.getJoueur());
        dessinerTableauDeBord(g, partie);
        dessinerMessage(g, partie);
        g.dispose();
    }

    // ---------- Décor ----------

    private void dessinerRoute(Graphics2D g, double distance) {
        g.setColor(BAS_COTE);
        g.fillRect(0, 0, Route.LARGEUR, Route.HAUTEUR);
        g.setColor(ROUTE);
        g.fillRect(Route.BORD_GAUCHE, 0, Route.LARGEUR_CHAUSSEE, Route.HAUTEUR);

        // Lignes continues sur les bords
        g.setColor(Color.WHITE);
        g.fillRect(Route.BORD_GAUCHE, 0, 4, Route.HAUTEUR);
        g.fillRect(Route.BORD_GAUCHE + Route.LARGEUR_CHAUSSEE - 4, 0, 4, Route.HAUTEUR);

        // Tirets entre les voies : leur décalage suit la distance, ce qui donne l'impression d'avancer
        int decalage = (int) (distance % (2 * LONGUEUR_TIRET));
        for (int voie = 1; voie < Route.NB_VOIES; voie++) {
            int x = Route.BORD_GAUCHE + voie * Route.LARGEUR_VOIE - 2;
            for (int y = -2 * LONGUEUR_TIRET + decalage; y < Route.HAUTEUR; y += 2 * LONGUEUR_TIRET) {
                g.fillRect(x, y, 4, LONGUEUR_TIRET);
            }
        }

        // Plots au bord de la route, plus espacés : ils renforcent la sensation de vitesse
        g.setColor(Theme.GRIS);
        int decalagePlots = (int) (distance % 160);
        for (int y = -160 + decalagePlots; y < Route.HAUTEUR; y += 160) {
            g.fillRoundRect(26, y, 8, 22, 4, 4);
            g.fillRoundRect(Route.LARGEUR - 34, y, 8, 22, 4, 4);
        }
    }

    // ---------- Entités ----------

    private void dessinerEntite(Graphics2D g, Entite entite) {
        // Le "switch" sur le type choisit le dessin adapté à chaque classe du modèle
        switch (entite) {
            case VoitureAdverse voiture -> dessinerVoitureAdverse(g, voiture);
            case Barriere barriere -> dessinerBarriere(g, barriere);
            case Bonus bonus -> dessinerBonus(g, bonus);
            default -> {
                // type inconnu : rien à dessiner
            }
        }
    }

    /** Voiture vue de dessus, qui arrive face au joueur : phares en bas et faisceaux lumineux. */
    private void dessinerVoitureAdverse(Graphics2D g, VoitureAdverse v) {
        double x = v.getX();
        double y = v.getY();
        double l = v.getLargeur();
        double h = v.getHauteur();

        // Faisceaux des phares, en dégradé du blanc vers le transparent
        g.setPaint(new GradientPaint((float) x, (float) (y + h), new Color(255, 255, 255, 90),
                (float) x, (float) (y + h + 110), new Color(255, 255, 255, 0)));
        int[] faisceauX = {(int) (x + 4), (int) (x + l - 4), (int) (x + l + 18), (int) (x - 18)};
        int[] faisceauY = {(int) (y + h - 4), (int) (y + h - 4), (int) (y + h + 110), (int) (y + h + 110)};
        g.fillPolygon(faisceauX, faisceauY, 4);

        // Carrosserie et vitres
        g.setColor(new Color(0xE8E8E8));
        g.fill(new RoundRectangle2D.Double(x, y, l, h, 18, 18));
        g.setColor(new Color(0x2A2A2A));
        g.fill(new RoundRectangle2D.Double(x + 8, y + h * 0.52, l - 16, h * 0.2, 8, 8)); // pare-brise
        g.fill(new RoundRectangle2D.Double(x + 10, y + h * 0.14, l - 20, h * 0.13, 8, 8)); // lunette arrière

        // Phares
        g.setColor(Color.WHITE);
        g.fill(new Ellipse2D.Double(x + 5, y + h - 12, 13, 9));
        g.fill(new Ellipse2D.Double(x + l - 18, y + h - 12, 13, 9));
    }

    /** Barrière de chantier : bandes noires et blanches en biais. */
    private void dessinerBarriere(Graphics2D g, Barriere b) {
        Shape forme = new RoundRectangle2D.Double(b.getX(), b.getY(), b.getLargeur(), b.getHauteur(), 8, 8);
        Graphics2D gb = (Graphics2D) g.create();
        gb.clip(forme);
        gb.setColor(Color.WHITE);
        gb.fill(forme);
        gb.setColor(Color.BLACK);
        int largeurBande = 22;
        for (int i = -1; i < b.getLargeur() / largeurBande + 2; i += 2) {
            int bx = (int) b.getX() + i * largeurBande;
            int by = (int) b.getY();
            int bh = (int) b.getHauteur();
            gb.fillPolygon(new int[]{bx, bx + largeurBande, bx + largeurBande + bh, bx + bh},
                    new int[]{by + bh, by + bh, by, by}, 4);
        }
        gb.dispose();
        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(2));
        g.draw(forme);
    }

    /** Jeton bonus : un anneau blanc avec un point au centre, qui "respire" légèrement. */
    private void dessinerBonus(Graphics2D g, Bonus b) {
        double pulsation = 1 + 0.08 * Math.sin(System.currentTimeMillis() / 120.0);
        double taille = b.getLargeur() * pulsation;
        double cx = b.getX() + b.getLargeur() / 2;
        double cy = b.getY() + b.getHauteur() / 2;
        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(3.5f));
        g.draw(new Ellipse2D.Double(cx - taille / 2, cy - taille / 2, taille, taille));
        g.fill(new Ellipse2D.Double(cx - 5, cy - 5, 10, 10));
    }

    /**
     * Voiture du joueur, vue de dessus, avec deux bandes noires pour la distinguer.
     * Pendant un saut, elle grossit (elle se rapproche de la caméra) et son ombre s'éloigne.
     */
    private void dessinerJoueur(Graphics2D g, Joueur j) {
        double saut = j.getHauteurSaut();
        double x = j.getX();
        double y = j.getY();
        double l = j.getLargeur();
        double h = j.getHauteur();

        // Ombre au sol
        g.setColor(new Color(0, 0, 0, 160));
        double decalageOmbre = 6 + 18 * saut;
        g.fill(new RoundRectangle2D.Double(x + decalageOmbre, y + decalageOmbre, l, h, 18, 18));

        // Agrandissement autour du centre de la voiture
        Graphics2D gj = (Graphics2D) g.create();
        double echelle = 1 + 0.3 * saut;
        double cx = x + l / 2;
        double cy = y + h / 2;
        AffineTransform t = new AffineTransform();
        t.translate(cx, cy);
        t.scale(echelle, echelle);
        t.translate(-cx, -cy);
        gj.transform(t);

        gj.setColor(Color.WHITE);
        gj.fill(new RoundRectangle2D.Double(x, y, l, h, 18, 18));
        gj.setColor(Color.BLACK);
        gj.fillRect((int) (x + l / 2 - 9), (int) y + 2, 6, (int) h - 4); // bandes de course
        gj.fillRect((int) (x + l / 2 + 3), (int) y + 2, 6, (int) h - 4);
        gj.setColor(new Color(0x2A2A2A));
        gj.fill(new RoundRectangle2D.Double(x + 7, y + h * 0.24, l - 14, h * 0.2, 8, 8)); // pare-brise
        gj.fill(new RoundRectangle2D.Double(x + 9, y + h * 0.72, l - 18, h * 0.12, 8, 8)); // lunette
        gj.setColor(Theme.GRIS);
        gj.fillRect((int) x + 6, (int) (y + h - 5), 12, 4); // feux arrière
        gj.fillRect((int) (x + l - 18), (int) (y + h - 5), 12, 4);
        gj.dispose();
    }

    // ---------- Textes ----------

    /** Bandeau du haut : score, vitesse et bonus ramassés. */
    private void dessinerTableauDeBord(Graphics2D g, Partie partie) {
        g.setPaint(new GradientPaint(0, 0, new Color(0, 0, 0, 220), 0, 90, new Color(0, 0, 0, 0)));
        g.fillRect(0, 0, Route.LARGEUR, 90);

        g.setColor(Color.WHITE);
        g.setFont(Theme.police(Font.BOLD, 30));
        g.drawString(String.valueOf(partie.getScore()), 20, 44);
        g.setFont(Theme.police(Font.PLAIN, 12));
        g.setColor(Theme.GRIS_CLAIR);
        g.drawString("SCORE  ·  " + partie.getDifficulte().getLibelle().toUpperCase(), 21, 62);

        g.setFont(Theme.police(Font.BOLD, 18));
        g.setColor(Color.WHITE);
        texteADroite(g, partie.getVitesseKmh() + " km/h", Route.LARGEUR - 20, 36);
        g.setFont(Theme.police(Font.PLAIN, 12));
        g.setColor(Theme.GRIS_CLAIR);
        texteADroite(g, "BONUS  " + partie.getNbBonus(), Route.LARGEUR - 20, 58);
    }

    /** Message au centre de l'écran selon l'état de la partie. */
    private void dessinerMessage(Graphics2D g, Partie partie) {
        switch (partie.getEtat()) {
            case DECOMPTE -> {
                g.setColor(Color.WHITE);
                g.setFont(Theme.police(Font.BOLD, 96));
                texteCentre(g, String.valueOf((int) Math.ceil(partie.getDecompte())), Route.HAUTEUR / 2 - 20);
                g.setFont(Theme.police(Font.PLAIN, 15));
                texteCentre(g, "← →  changer de voie   ·   Espace  sauter", Route.HAUTEUR / 2 + 30);
            }
            case PAUSE -> {
                voile(g);
                g.setColor(Color.WHITE);
                g.setFont(Theme.police(Font.BOLD, 48));
                texteCentre(g, "PAUSE", Route.HAUTEUR / 2 - 10);
                g.setFont(Theme.police(Font.PLAIN, 15));
                texteCentre(g, "P pour reprendre   ·   Échap pour quitter", Route.HAUTEUR / 2 + 26);
            }
            case TERMINEE -> dessinerFinDePartie(g, partie);
            case EN_COURS -> {
                // rien à afficher
            }
        }
    }

    /** Carte blanche arrondie avec le score final. */
    private void dessinerFinDePartie(Graphics2D g, Partie partie) {
        voile(g);
        int l = 340;
        int h = partie.isNouveauRecord() ? 250 : 220;
        int x = (Route.LARGEUR - l) / 2;
        int y = (Route.HAUTEUR - h) / 2;
        g.setColor(Color.WHITE);
        g.fill(new RoundRectangle2D.Double(x, y, l, h, 28, 28));

        g.setColor(Theme.GRIS);
        g.setFont(Theme.police(Font.BOLD, 13));
        texteCentre(g, "ACCIDENT !", y + 40);
        g.setColor(Theme.NOIR);
        g.setFont(Theme.police(Font.BOLD, 54));
        texteCentre(g, String.valueOf(partie.getScore()), y + 100);
        g.setFont(Theme.police(Font.PLAIN, 14));
        g.setColor(Theme.GRIS_FONCE);
        texteCentre(g, "points  ·  " + partie.getNbBonus() + " bonus  ·  " + partie.getVitesseKmh() + " km/h",
                y + 128);

        int yTouches = y + 180;
        if (partie.isNouveauRecord()) {
            // Petite pastille noire "Nouveau record"
            g.setColor(Theme.NOIR);
            g.fill(new RoundRectangle2D.Double(Route.LARGEUR / 2.0 - 80, y + 146, 160, 28, 28, 28));
            g.setColor(Color.WHITE);
            g.setFont(Theme.police(Font.BOLD, 13));
            texteCentre(g, "NOUVEAU RECORD", y + 165);
            yTouches = y + 210;
        }
        g.setColor(Theme.NOIR);
        g.setFont(Theme.police(Font.BOLD, 14));
        texteCentre(g, "Entrée : rejouer   ·   Échap : menu", yTouches);
    }

    /** Assombrit tout l'écran derrière un message. */
    private void voile(Graphics2D g) {
        Graphics2D gv = (Graphics2D) g.create();
        gv.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.6f));
        gv.setColor(Color.BLACK);
        gv.fillRect(0, 0, Route.LARGEUR, Route.HAUTEUR);
        gv.dispose();
    }

    private void texteCentre(Graphics2D g, String texte, int y) {
        FontMetrics fm = g.getFontMetrics();
        g.drawString(texte, (Route.LARGEUR - fm.stringWidth(texte)) / 2, y);
    }

    private void texteADroite(Graphics2D g, String texte, int xDroite, int y) {
        g.drawString(texte, xDroite - g.getFontMetrics().stringWidth(texte), y);
    }
}
