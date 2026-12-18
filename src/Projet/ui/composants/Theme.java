package Projet.ui.composants;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;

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
        UIManager.put("TextField.selectionBackground", NOIR);
        UIManager.put("TextField.selectionForeground", BLANC);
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

    /** Modèle de tableau en lecture seule. */
    public static DefaultTableModel modeleTableau(String... colonnes) {
        return new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int ligne, int colonne) {
                return false;
            }
        };
    }

    /** Marges intérieures identiques sur les quatre côtés. */
    public static EmptyBorder marges(int taille) {
        return new EmptyBorder(taille, taille, taille, taille);
    }
}
