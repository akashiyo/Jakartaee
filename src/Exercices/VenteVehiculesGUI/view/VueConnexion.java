package Exercices.VenteVehiculesGUI.view;

import Exercices.VenteVehiculesGUI.ui.BoutonArrondi;
import Exercices.VenteVehiculesGUI.ui.CarteArrondie;
import Exercices.VenteVehiculesGUI.ui.Formulaire;
import Exercices.VenteVehiculesGUI.ui.Theme;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

/** Écran d'accueil : formulaires de connexion et d'inscription. */
public class VueConnexion extends Vue {

    private final CardLayout cartes = new CardLayout();
    private final JPanel conteneur = new JPanel(cartes);

    private final JTextField pseudoConnexion = Theme.champTexte(20);
    private final JPasswordField motDePasseConnexion = Theme.champMotDePasse(20);
    private final JTextField pseudoInscription = Theme.champTexte(20);
    private final JPasswordField motDePasseInscription = Theme.champMotDePasse(20);
    private final JTextField telephoneInscription = Theme.champTexte(20);

    private Runnable surConnexion = () -> { };
    private Runnable surInscription = () -> { };

    public VueConnexion() {
        super(new GridBagLayout());
        setBackground(Theme.GRIS_TRES_CLAIR);

        CarteArrondie carte = new CarteArrondie(new BorderLayout(0, 20));
        carte.setBorder(Theme.marges(36));
        carte.setPreferredSize(new Dimension(420, 520));

        JPanel entete = new JPanel(new GridLayout(2, 1, 0, 4));
        entete.setOpaque(false);
        JLabel logo = Theme.titre("AutoParticuliers");
        logo.setFont(Theme.police(Font.BOLD, 28));
        entete.add(logo);
        entete.add(Theme.sousTitre("Vente de véhicules entre particuliers"));
        carte.add(entete, BorderLayout.NORTH);

        conteneur.setOpaque(false);
        conteneur.add(formulaireConnexion(), "connexion");
        conteneur.add(formulaireInscription(), "inscription");
        carte.add(conteneur, BorderLayout.CENTER);

        JLabel demo = Theme.sousTitre("Comptes de démo : admin / admin  ·  jean / jean1234");
        demo.setFont(Theme.police(Font.PLAIN, 12));
        carte.add(demo, BorderLayout.SOUTH);

        add(carte);
    }

    private JPanel formulaireConnexion() {
        BoutonArrondi seConnecter = new BoutonArrondi("Se connecter", BoutonArrondi.Style.PLEIN);
        BoutonArrondi creerCompte = new BoutonArrondi("Créer un compte", BoutonArrondi.Style.CONTOUR);
        seConnecter.addActionListener(e -> surConnexion.run());
        motDePasseConnexion.addActionListener(e -> surConnexion.run());
        pseudoConnexion.addActionListener(e -> motDePasseConnexion.requestFocusInWindow());
        creerCompte.addActionListener(e -> {
            cartes.show(conteneur, "inscription");
            pseudoInscription.requestFocusInWindow();
        });

        return new Formulaire()
                .champ("Pseudo", pseudoConnexion)
                .champ("Mot de passe", motDePasseConnexion)
                .composant(colonneBoutons(seConnecter, creerCompte))
                .finir();
    }

    private JPanel formulaireInscription() {
        BoutonArrondi inscrire = new BoutonArrondi("Créer mon compte", BoutonArrondi.Style.PLEIN);
        BoutonArrondi retour = new BoutonArrondi("J'ai déjà un compte", BoutonArrondi.Style.CONTOUR);
        inscrire.addActionListener(e -> surInscription.run());
        telephoneInscription.addActionListener(e -> surInscription.run());
        retour.addActionListener(e -> cartes.show(conteneur, "connexion"));

        return new Formulaire()
                .champ("Pseudo", pseudoInscription)
                .champ("Mot de passe (4 caractères minimum)", motDePasseInscription)
                .champ("Téléphone", telephoneInscription)
                .composant(colonneBoutons(inscrire, retour))
                .finir();
    }

    private static JPanel colonneBoutons(BoutonArrondi principal, BoutonArrondi secondaire) {
        JPanel boutons = new JPanel(new GridLayout(2, 1, 0, 10));
        boutons.setOpaque(false);
        boutons.add(principal);
        boutons.add(secondaire);
        return boutons;
    }

    // ---------- Événements ----------

    public void surConnexion(Runnable action) {
        surConnexion = action;
    }

    public void surInscription(Runnable action) {
        surInscription = action;
    }

    // ---------- Valeurs saisies ----------

    public String getPseudoConnexion() {
        return pseudoConnexion.getText();
    }

    public String getMotDePasseConnexion() {
        return new String(motDePasseConnexion.getPassword());
    }

    public String getPseudoInscription() {
        return pseudoInscription.getText();
    }

    public String getMotDePasseInscription() {
        return new String(motDePasseInscription.getPassword());
    }

    public String getTelephoneInscription() {
        return telephoneInscription.getText();
    }

    /** Vide les champs et revient au formulaire de connexion. */
    public void reinitialiser() {
        for (JTextField champ : new JTextField[]{pseudoConnexion, motDePasseConnexion, pseudoInscription,
                motDePasseInscription, telephoneInscription}) {
            champ.setText("");
        }
        cartes.show(conteneur, "connexion");
    }
}
