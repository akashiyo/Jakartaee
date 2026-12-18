package Exercices.VenteVehiculesGUI.view;

import Exercices.VenteVehicules.Message;
import Exercices.VenteVehiculesGUI.ui.BoutonArrondi;
import Exercices.VenteVehiculesGUI.ui.CarteArrondie;
import Exercices.VenteVehiculesGUI.ui.Formulaire;
import Exercices.VenteVehiculesGUI.ui.Theme;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.ListCellRenderer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

/** Boîte de réception : liste des messages, lecture et zone de réponse. */
public class VueMessagerie extends Vue {

    private final JLabel sousTitre = Theme.sousTitre("");
    private final DefaultListModel<Message> modele = new DefaultListModel<>();
    private final JList<Message> liste = new JList<>(modele);

    private final JLabel expediteur = new JLabel(" ");
    private final JLabel details = Theme.sousTitre(" ");
    private final JTextArea contenu = Theme.zoneTexte(6);
    private final JTextArea reponse = Theme.zoneTexte(2);
    private final JLabel noteReponse = Theme.sousTitre(" ");
    private final BoutonArrondi repondre = new BoutonArrondi("Envoyer la réponse", BoutonArrondi.Style.PLEIN);

    public VueMessagerie() {
        super(new BorderLayout(20, 0));
        setBorder(Theme.marges(28));

        add(Theme.entete("Messagerie", sousTitre), BorderLayout.NORTH);

        Theme.styliserListe(liste);
        liste.setCellRenderer(new RenduMessage());
        JComponent defilementListe = Theme.defilement(liste);
        defilementListe.setPreferredSize(new Dimension(360, 0));
        add(defilementListe, BorderLayout.WEST);
        add(panneauLecture(), BorderLayout.CENTER);
    }

    private JPanel panneauLecture() {
        expediteur.setFont(Theme.police(Font.BOLD, 17));
        contenu.setEditable(false);
        contenu.setBackground(Theme.GRIS_TRES_CLAIR);
        contenu.setBorder(Theme.marges(14));

        JComponent zoneReponse = Theme.defilement(reponse);
        zoneReponse.setPreferredSize(new Dimension(0, 110));

        JPanel entete = new JPanel(new GridLayout(2, 1, 0, 2));
        entete.setOpaque(false);
        entete.add(expediteur);
        entete.add(details);

        JPanel bas = new JPanel(new BorderLayout(16, 0));
        bas.setOpaque(false);
        bas.add(noteReponse, BorderLayout.CENTER);
        bas.add(repondre, BorderLayout.EAST);

        Formulaire formulaire = new Formulaire()
                .ligne(entete)
                .ligne(contenu)
                .champ("Ta réponse", zoneReponse)
                .composant(bas)
                .finir();

        CarteArrondie carte = new CarteArrondie(new BorderLayout());
        carte.add(formulaire, BorderLayout.CENTER);
        return carte;
    }

    // ---------- Événements ----------

    public void surSelection(Runnable action) {
        liste.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                action.run();
            }
        });
    }

    public void surReponse(Runnable action) {
        repondre.addActionListener(e -> action.run());
    }

    // ---------- Affichage ----------

    /** Remplace la liste ; aSelectionner (peut être null) est resélectionné s'il est présent. */
    public void afficherMessages(List<Message> messages, Message aSelectionner) {
        modele.clear();
        messages.forEach(modele::addElement);
        if (aSelectionner != null && modele.contains(aSelectionner)) {
            liste.setSelectedValue(aSelectionner, true);
        } else {
            liste.clearSelection();
        }
    }

    public Message getMessageSelectionne() {
        return liste.getSelectedValue();
    }

    public void setSousTitre(String texte) {
        sousTitre.setText(texte);
    }

    /** Redessine la liste (par exemple après qu'un message est passé en « lu »). */
    public void actualiserListe() {
        liste.repaint();
    }

    public void afficherAucunMessage(boolean boiteVide) {
        reponse.setText("");
        expediteur.setText(boiteVide ? "Boîte de réception vide" : "Sélectionne un message");
        details.setText(" ");
        contenu.setText("");
        noteReponse.setText(" ");
        reponse.setEnabled(false);
        repondre.setEnabled(false);
    }

    public void afficherMessage(Message message, boolean peutRepondre) {
        reponse.setText("");
        expediteur.setText("De " + message.getExpediteur());
        details.setText("Le " + message.getDateFormatee() + "  ·  à propos de " + message.getTitreAnnonce());
        contenu.setText(message.getContenu());
        contenu.setCaretPosition(0);
        reponse.setEnabled(peutRepondre);
        repondre.setEnabled(peutRepondre);
        noteReponse.setText(peutRepondre ? " " : "Ce compte n'existe plus : impossible de répondre.");
    }

    public String getReponse() {
        return reponse.getText();
    }

    public void viderReponse() {
        reponse.setText("");
    }

    /** Affiche un message sur deux lignes ; en gras s'il n'a pas encore été lu. */
    private static class RenduMessage extends JPanel implements ListCellRenderer<Message> {

        private final JLabel ligne1 = new JLabel();
        private final JLabel ligne2 = new JLabel();

        RenduMessage() {
            super(new GridLayout(2, 1, 0, 2));
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.GRIS_TRES_CLAIR),
                    BorderFactory.createEmptyBorder(10, 14, 10, 14)));
            add(ligne1);
            add(ligne2);
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends Message> liste, Message message,
                                                      int index, boolean selectionne, boolean focus) {
            Color texte = selectionne ? Theme.BLANC : Theme.NOIR;
            setBackground(selectionne ? Theme.NOIR : Theme.BLANC);
            ligne1.setText((message.estLu() ? "" : "●  ") + message.getExpediteur() + "   ·   " + message.getDateFormatee());
            ligne1.setFont(Theme.police(message.estLu() ? Font.PLAIN : Font.BOLD, 14));
            ligne1.setForeground(texte);
            ligne2.setText(message.getTitreAnnonce());
            ligne2.setFont(Theme.police(Font.PLAIN, 12));
            ligne2.setForeground(selectionne ? Theme.GRIS_CLAIR : Theme.GRIS);
            return this;
        }
    }
}
