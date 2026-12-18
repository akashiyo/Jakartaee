package Exercices.VenteVehiculesGUI.view;

import Exercices.VenteVehiculesGUI.ui.BoutonArrondi;
import Exercices.VenteVehiculesGUI.ui.Theme;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

/** L'application une fois connecté : barre du haut, menu à gauche, page au centre. */
public class VueApplication extends Vue {

    private final CardLayout cartes = new CardLayout();
    private final JPanel pages = new JPanel(cartes);
    private final JPanel menu = new JPanel();
    private final Map<String, BoutonArrondi> boutonsMenu = new LinkedHashMap<>();
    private final BoutonArrondi deconnexion = new BoutonArrondi("Se déconnecter", BoutonArrondi.Style.INVERSE);

    private Consumer<String> surNavigation = nom -> { };

    public VueApplication(String pseudo, boolean admin) {
        super(new BorderLayout());
        add(barreDuHaut(pseudo, admin), BorderLayout.NORTH);

        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(Theme.GRIS_TRES_CLAIR);
        menu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, Theme.GRIS_CLAIR),
                Theme.marges(16)));
        menu.setPreferredSize(new Dimension(230, 0));

        add(menu, BorderLayout.WEST);
        add(pages, BorderLayout.CENTER);
    }

    private JComponent barreDuHaut(String pseudo, boolean admin) {
        JPanel barre = new JPanel(new BorderLayout());
        barre.setBackground(Theme.NOIR);
        barre.setBorder(BorderFactory.createEmptyBorder(12, 24, 12, 16));

        JLabel logo = new JLabel("AutoParticuliers");
        logo.setFont(Theme.police(Font.BOLD, 20));
        logo.setForeground(Theme.BLANC);
        barre.add(logo, BorderLayout.WEST);

        JPanel droite = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 0));
        droite.setOpaque(false);
        JLabel compte = new JLabel(pseudo + (admin ? "  ·  administrateur" : ""));
        compte.setFont(Theme.police(Font.PLAIN, 13));
        compte.setForeground(Theme.GRIS_CLAIR);
        droite.add(compte);
        deconnexion.setBorder(BorderFactory.createEmptyBorder(7, 16, 7, 16));
        droite.add(deconnexion);
        barre.add(droite, BorderLayout.EAST);
        return barre;
    }

    /** Ajoute une page et son bouton dans le menu. */
    public void ajouterPage(String nom, JComponent page) {
        BoutonArrondi bouton = new BoutonArrondi(nom, BoutonArrondi.Style.NAV);
        bouton.setAlignmentX(Component.LEFT_ALIGNMENT);
        bouton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        bouton.addActionListener(e -> surNavigation.accept(nom));
        menu.add(bouton);
        menu.add(Box.createVerticalStrut(4));
        boutonsMenu.put(nom, bouton);
        pages.add(page, nom);
    }

    /** Titre de section dans le menu, avant les pages réservées à l'administrateur. */
    public void ajouterSection(String titre) {
        menu.add(Box.createVerticalStrut(18));
        JLabel section = Theme.etiquette(titre);
        section.setBorder(BorderFactory.createEmptyBorder(0, 16, 8, 0));
        section.setAlignmentX(Component.LEFT_ALIGNMENT);
        menu.add(section);
    }

    /** Affiche la page et marque son bouton dans le menu. */
    public void montrerPage(String nom) {
        cartes.show(pages, nom);
        boutonsMenu.forEach((n, b) -> b.setSelectionne(n.equals(nom)));
    }

    public void setLibelleMenu(String nom, String libelle) {
        boutonsMenu.get(nom).setText(libelle);
    }

    public void surNavigation(Consumer<String> action) {
        surNavigation = action;
    }

    public void surDeconnexion(Runnable action) {
        deconnexion.addActionListener(e -> action.run());
    }
}
