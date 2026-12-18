package Exercices.VenteVehiculesGUI.view;

import Exercices.VenteVehicules.Annonce;
import Exercices.VenteVehicules.Vehicule;
import Exercices.VenteVehiculesGUI.ui.Theme;
import Exercices.VenteVehiculesGUI.util.Saisie;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Font;

/**
 * Affiche le détail d'une annonce (ou un message si aucune n'est sélectionnée).
 * Les informations courtes sont en HTML ; la description est dans une zone de texte,
 * qui gère mieux le retour à la ligne des textes longs.
 */
public class FicheAnnonce extends JPanel {

    private final JLabel informations = new JLabel();
    private final JTextArea description = new JTextArea();

    public FicheAnnonce() {
        super(new BorderLayout(0, 4));
        setOpaque(false);

        informations.setFont(Theme.police(Font.PLAIN, 13));
        informations.setForeground(Theme.NOIR);
        add(informations, BorderLayout.NORTH);

        description.setFont(Theme.police(Font.PLAIN, 13));
        description.setForeground(Theme.NOIR);
        description.setEditable(false);
        description.setFocusable(false);
        description.setOpaque(false);
        description.setLineWrap(true);
        description.setWrapStyleWord(true);
        description.setBorder(new EmptyBorder(0, 0, 0, 0));
        add(description, BorderLayout.CENTER);

        afficher(null);
    }

    public void afficher(Annonce annonce) {
        if (annonce == null) {
            informations.setText("<html><span style='color:#8A8A8A'>Sélectionne une annonce dans la liste "
                    + "<br>pour voir son détail.</span></html>");
            description.setText("");
            return;
        }
        Vehicule v = annonce.getVehicule();
        informations.setText("<html>"
                + "<div style='color:#8A8A8A;font-size:10px'>ANNONCE N°" + annonce.getId() + "</div>"
                + "<div style='font-size:17px'><b>" + Theme.html(v.getMarque() + " " + v.getModele()) + "</b></div>"
                + "<div style='font-size:20px;margin-top:6px'><b>" + annonce.getPrixFormate() + "</b></div>"
                + "<table cellpadding='0' cellspacing='4' style='margin-top:10px'>"
                + ligne("Année", String.valueOf(v.getAnnee()))
                + ligne("Kilométrage", Saisie.formater(v.getKilometrage()) + " km")
                + ligne("Carburant", v.getCarburant().getLibelle())
                + ligne("Vendeur", Theme.html(annonce.getVendeur().getPseudo()))
                + "</table>"
                + "<div style='margin-top:10px;color:#8A8A8A;font-size:10px'>DESCRIPTION</div>"
                + "</html>");
        description.setText(annonce.getDescription());
    }

    private static String ligne(String etiquette, String valeur) {
        return "<tr><td style='color:#3A3A3A;width:90px'>" + etiquette + "</td><td><b>" + valeur + "</b></td></tr>";
    }
}
