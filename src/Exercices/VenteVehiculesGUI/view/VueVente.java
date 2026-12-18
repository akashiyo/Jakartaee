package Exercices.VenteVehiculesGUI.view;

import Exercices.VenteVehicules.Carburant;
import Exercices.VenteVehiculesGUI.ui.BoutonArrondi;
import Exercices.VenteVehiculesGUI.ui.CarteArrondie;
import Exercices.VenteVehiculesGUI.ui.Formulaire;
import Exercices.VenteVehiculesGUI.ui.Theme;

import javax.swing.Box;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;

/** Formulaire de mise en vente d'un véhicule. */
public class VueVente extends Vue {

    private final JTextField marque = Theme.champTexte(14);
    private final JTextField modele = Theme.champTexte(14);
    private final JTextField annee = Theme.champTexte(6);
    private final JComboBox<Carburant> carburant = Theme.liste(Carburant.values());
    private final JTextField kilometrage = Theme.champTexte(10);
    private final JTextField prix = Theme.champTexte(10);
    private final JTextArea description = Theme.zoneTexte(2);
    private final BoutonArrondi publier = new BoutonArrondi("Publier l'annonce", BoutonArrondi.Style.PLEIN);

    public VueVente() {
        super(new BorderLayout());
        setBorder(Theme.marges(28));

        add(Theme.entete("Vendre mon véhicule",
                Theme.sousTitre("Décris ton véhicule : l'annonce sera visible par tous les utilisateurs.")),
                BorderLayout.NORTH);

        carburant.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> liste, Object valeur, int index,
                                                          boolean selectionne, boolean focus) {
                super.getListCellRendererComponent(liste, valeur, index, selectionne, focus);
                setText(((Carburant) valeur).getLibelle());
                return this;
            }
        });

        BoutonArrondi effacer = new BoutonArrondi("Effacer", BoutonArrondi.Style.CONTOUR);
        effacer.addActionListener(e -> effacer());
        JPanel boutons = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        boutons.setOpaque(false);
        boutons.add(publier);
        boutons.add(Box.createHorizontalStrut(10));
        boutons.add(effacer);

        JComponent zoneDescription = Theme.defilement(description);
        zoneDescription.setPreferredSize(new Dimension(0, 120));

        Formulaire formulaire = new Formulaire()
                .ligne(Formulaire.paire("Marque", marque, "Modèle", modele))
                .ligne(Formulaire.paire("Année", annee, "Carburant", carburant))
                .ligne(Formulaire.paire("Kilométrage", kilometrage, "Prix (€)", prix))
                .champ("Description", zoneDescription)
                .composant(boutons);

        CarteArrondie carte = new CarteArrondie(new BorderLayout());
        carte.add(formulaire, BorderLayout.CENTER);

        // La carte garde une largeur raisonnable et reste en haut à gauche
        JPanel enveloppe = new JPanel(new BorderLayout());
        enveloppe.setOpaque(false);
        carte.setPreferredSize(new Dimension(620, carte.getPreferredSize().height));
        JPanel gauche = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        gauche.setOpaque(false);
        gauche.add(carte);
        enveloppe.add(gauche, BorderLayout.NORTH);
        add(enveloppe, BorderLayout.CENTER);
    }

    public void surPublication(Runnable action) {
        publier.addActionListener(e -> action.run());
    }

    public String getMarque() {
        return marque.getText();
    }

    public String getModele() {
        return modele.getText();
    }

    public String getAnnee() {
        return annee.getText();
    }

    public Carburant getCarburant() {
        return (Carburant) carburant.getSelectedItem();
    }

    public String getKilometrage() {
        return kilometrage.getText();
    }

    public String getPrix() {
        return prix.getText();
    }

    public String getDescription() {
        return description.getText();
    }

    public void effacer() {
        for (JTextField champ : new JTextField[]{marque, modele, annee, kilometrage, prix}) {
            champ.setText("");
        }
        description.setText("");
        carburant.setSelectedIndex(0);
    }
}
