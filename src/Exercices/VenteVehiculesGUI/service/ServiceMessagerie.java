package Exercices.VenteVehiculesGUI.service;

import Exercices.VenteVehicules.GestionUtilisateurs;
import Exercices.VenteVehicules.Message;
import Exercices.VenteVehicules.Messagerie;
import Exercices.VenteVehiculesGUI.model.Session;

import java.util.List;

/** Messages de l'utilisateur connecté : lecture, envoi et réponse. */
public class ServiceMessagerie {

    private final Messagerie messagerie;
    private final GestionUtilisateurs utilisateurs;
    private final Session session;

    public ServiceMessagerie(Messagerie messagerie, GestionUtilisateurs utilisateurs, Session session) {
        this.messagerie = messagerie;
        this.utilisateurs = utilisateurs;
        this.session = session;
    }

    /** Messages reçus, du plus récent au plus ancien. */
    public List<Message> boiteDeReception() {
        return messagerie.boiteDeReception(session.getPseudo());
    }

    public long nombreNonLus() {
        return messagerie.nombreNonLus(session.getPseudo());
    }

    public void marquerLu(Message message) {
        message.marquerLu();
    }

    /** On ne peut répondre que si le compte de l'expéditeur existe encore. */
    public boolean peutRepondre(Message message) {
        return compteExiste(message.getExpediteur());
    }

    public void repondre(Message message, String texte) {
        if (texte == null || texte.isBlank()) {
            throw new IllegalArgumentException("Écris d'abord ta réponse.");
        }
        if (!peutRepondre(message)) {
            throw new IllegalArgumentException("Ce compte n'existe plus : impossible de répondre.");
        }
        envoyer(message.getExpediteur(), message.getTitreAnnonce(), texte.trim());
    }

    /** Envoie un message de la part de l'utilisateur connecté. */
    public void envoyer(String destinataire, String titreAnnonce, String contenu) {
        messagerie.envoyer(new Message(session.getPseudo(), destinataire, titreAnnonce, contenu));
    }

    private boolean compteExiste(String pseudo) {
        return utilisateurs.getUtilisateurs().stream().anyMatch(u -> u.getPseudo().equalsIgnoreCase(pseudo));
    }
}
