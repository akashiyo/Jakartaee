package Exercices.VenteVehiculesGUI.ui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

/** Palette noir et blanc, polices et fabriques de composants stylés. */
public final class Theme {

    public static final Color NOIR = new Color(0x111111);
    public static final Color GRIS_FONCE = new Color(0x3A3A3A);
    public static final Color GRIS = new Color(0x8A8A8A);
    public static final Color GRIS_CLAIR = new Color(0xD6D6D6);
    public static final Color GRIS_TRES_CLAIR = new Color(0xF3F3F3);
    public static final Color BLANC = Color.WHITE;

    public static final int ARRONDI = 18;

    private static final String POLICE = "Segoe UI";

    private Theme() {
    }

    public static Font police(int style, int taille) {
        return new Font(POLICE, style, taille);
    }

    /** Réglages globaux de Swing, à appeler une fois avant de créer la fenêtre. */
    public static void appliquer() {
        UIManager.put("Panel.background", BLANC);
        UIManager.put("Viewport.background", BLANC);
        UIManager.put("ScrollPane.background", BLANC);
        UIManager.put("Label.foreground", NOIR);
        UIManager.put("Table.focusCellHighlightBorder", new EmptyBorder(0, 0, 0, 0));
        UIManager.put("List.focusCellHighlightBorder", new EmptyBorder(0, 0, 0, 0));
        UIManager.put("ComboBox.selectionBackground", NOIR);
        UIManager.put("ComboBox.selectionForeground", BLANC);
        UIManager.put("ComboBox.background", BLANC);
        UIManager.put("TextField.selectionBackground", NOIR);
        UIManager.put("TextField.selectionForeground", BLANC);
        UIManager.put("TextArea.selectionBackground", NOIR);
        UIManager.put("TextArea.selectionForeground", BLANC);
        UIManager.put("PasswordField.selectionBackground", NOIR);
        UIManager.put("PasswordField.selectionForeground", BLANC);
    }

    // ---------- Textes ----------

    public static JLabel titre(String texte) {
        JLabel label = new JLabel(texte);
        label.setFont(police(Font.BOLD, 24));
        label.setForeground(NOIR);
        return label;
    }

    public static JLabel sousTitre(String texte) {
        JLabel label = new JLabel(texte);
        label.setFont(police(Font.PLAIN, 13));
        label.setForeground(GRIS);
        return label;
    }

    public static JLabel etiquette(String texte) {
        JLabel label = new JLabel(texte);
        label.setFont(police(Font.BOLD, 12));
        label.setForeground(GRIS_FONCE);
        return label;
    }

    // ---------- Champs de saisie ----------

    public static JTextField champTexte(int colonnes) {
        return styliserChamp(new JTextField(colonnes));
    }

    public static JPasswordField champMotDePasse(int colonnes) {
        return styliserChamp(new JPasswordField(colonnes));
    }

    private static <T extends JTextField> T styliserChamp(T champ) {
        champ.setFont(police(Font.PLAIN, 14));
        champ.setForeground(NOIR);
        champ.setBackground(BLANC);
        champ.setCaretColor(NOIR);
        champ.setBorder(new BordureArrondie(10, 12));
        return champ;
    }

    public static JTextArea zoneTexte(int lignes) {
        JTextArea zone = new JTextArea(lignes, 20);
        zone.setFont(police(Font.PLAIN, 14));
        zone.setForeground(NOIR);
        zone.setCaretColor(NOIR);
        zone.setLineWrap(true);
        zone.setWrapStyleWord(true);
        zone.setBorder(new EmptyBorder(8, 10, 8, 10));
        return zone;
    }

    public static <T> JComboBox<T> liste(T[] valeurs) {
        JComboBox<T> combo = new JComboBox<>(valeurs);
        combo.setFont(police(Font.PLAIN, 14));
        combo.setBackground(BLANC);
        combo.setForeground(NOIR);
        combo.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                BasicArrowButton fleche = new BasicArrowButton(SwingConstants.SOUTH, BLANC, BLANC, NOIR, BLANC);
                fleche.setBorder(BorderFactory.createEmptyBorder());
                return fleche;
            }
        });
        combo.setBorder(new BordureArrondie(6, 8));
        // Même hauteur qu'un champ texte, pour que les champs côte à côte restent alignés
        Dimension taille = combo.getPreferredSize();
        combo.setPreferredSize(new Dimension(taille.width, champTexte(1).getPreferredSize().height));
        return combo;
    }

    // ---------- Défilement, tableaux, listes ----------

    /** Met le composant dans une zone de défilement à bord arrondi et barres fines. */
    public static JScrollPane defilement(JComponent contenu) {
        JScrollPane scroll = new JScrollPane(contenu);
        scroll.setBorder(new BordureArrondie(4, 4));
        scroll.getViewport().setBackground(BLANC);
        scroll.setBackground(BLANC);
        scroll.getVerticalScrollBar().setUI(new BarreDefilementUI());
        scroll.getHorizontalScrollBar().setUI(new BarreDefilementUI());
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(12, 0));
        scroll.getHorizontalScrollBar().setPreferredSize(new Dimension(0, 12));
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        return scroll;
    }

    public static void styliserTableau(JTable table) {
        table.setFont(police(Font.PLAIN, 13));
        table.setForeground(NOIR);
        table.setBackground(BLANC);
        table.setRowHeight(34);
        table.setShowVerticalLines(false);
        table.setGridColor(GRIS_TRES_CLAIR);
        table.setSelectionBackground(NOIR);
        table.setSelectionForeground(BLANC);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);
        table.setIntercellSpacing(new Dimension(0, 1));

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valeur, boolean selectionne,
                                                           boolean focus, int ligne, int colonne) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(t, valeur, selectionne, false, ligne, colonne);
                label.setBorder(new EmptyBorder(0, 12, 0, 12));
                return label;
            }
        });

        JTableHeader entete = table.getTableHeader();
        entete.setReorderingAllowed(false);
        entete.setPreferredSize(new Dimension(0, 36));
        entete.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valeur, boolean selectionne,
                                                           boolean focus, int ligne, int colonne) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(t, valeur, false, false, ligne, colonne);
                label.setFont(police(Font.BOLD, 12));
                label.setForeground(BLANC);
                label.setBackground(NOIR);
                label.setBorder(new EmptyBorder(0, 12, 0, 12));
                return label;
            }
        });
    }

    public static void styliserListe(JList<?> liste) {
        liste.setBackground(BLANC);
        liste.setForeground(NOIR);
        liste.setSelectionBackground(NOIR);
        liste.setSelectionForeground(BLANC);
        liste.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    /** Modèle de tableau en lecture seule. */
    public static DefaultTableModel modeleTableau(String... colonnes) {
        return new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int ligne, int colonne) {
                return false;
            }
        };
    }

    /** En-tête d'une page : grand titre et sous-titre gris. */
    public static JPanel entete(String titre, JLabel sousTitre) {
        JPanel panneau = new JPanel(new GridLayout(2, 1, 0, 4));
        panneau.setOpaque(false);
        panneau.setBorder(new EmptyBorder(0, 0, 20, 0));
        panneau.add(titre(titre));
        panneau.add(sousTitre);
        return panneau;
    }

    /** Échappe les caractères spéciaux d'un texte saisi par l'utilisateur avant de l'afficher en HTML. */
    public static String html(String texte) {
        return texte.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\n", "<br>");
    }

    /** Marges intérieures identiques sur les quatre côtés. */
    public static EmptyBorder marges(int taille) {
        return new EmptyBorder(taille, taille, taille, taille);
    }
}
