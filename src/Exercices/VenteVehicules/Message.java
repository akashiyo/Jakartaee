package Exercices.VenteVehicules;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Un message entre deux utilisateurs à propos d'une annonce.
 * On garde les pseudos et le titre de l'annonce sous forme de texte, pour que le message
 * reste lisible même si l'annonce ou le compte de l'expéditeur est supprimé ensuite.
 */
public class Message {

    private final String expediteur;
    private final String destinataire;
    private final String titreAnnonce;
    private final String contenu;
    private final LocalDateTime date = LocalDateTime.now();
    private boolean lu;

    public Message(String expediteur, String destinataire, String titreAnnonce, String contenu) {
        this.expediteur = expediteur;
        this.destinataire = destinataire;
        this.titreAnnonce = titreAnnonce;
        this.contenu = contenu;
    }

    public String getExpediteur() {
        return expediteur;
    }

    public String getDestinataire() {
        return destinataire;
    }

    public String getTitreAnnonce() {
        return titreAnnonce;
    }

    public String getContenu() {
        return contenu;
    }

    public boolean estLu() {
        return lu;
    }

    public void marquerLu() {
        lu = true;
    }

    public String getDateFormatee() {
        return date.format(DateTimeFormatter.ofPattern("dd/MM HH:mm"));
    }

    public String getEntete() {
        return (lu ? "  " : "• ") + date.format(DateTimeFormatter.ofPattern("dd/MM HH:mm"))
                + " - de " + expediteur + " - à propos de " + titreAnnonce;
    }
}
