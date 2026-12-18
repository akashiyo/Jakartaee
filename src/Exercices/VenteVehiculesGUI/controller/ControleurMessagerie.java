package Exercices.VenteVehiculesGUI.controller;

import Exercices.VenteVehicules.Message;
import Exercices.VenteVehiculesGUI.service.ServiceMessagerie;
import Exercices.VenteVehiculesGUI.view.VueMessagerie;

import java.util.List;

/** Lecture des messages reçus et réponse. */
public class ControleurMessagerie implements ControleurPage {

    public static final String NOM = "Messagerie";

    private final ServiceMessagerie service;
    private final Runnable surLecture;
    private final VueMessagerie vue = new VueMessagerie();
    private List<Message> messages = List.of();

    /** @param surLecture appelé quand un message est lu, pour mettre à jour le compteur du menu */
    public ControleurMessagerie(ServiceMessagerie service, Runnable surLecture) {
        this.service = service;
        this.surLecture = surLecture;
        vue.surSelection(this::selectionChangee);
        vue.surReponse(this::repondre);
    }

    @Override
    public String getNom() {
        return NOM;
    }

    @Override
    public VueMessagerie getVue() {
        return vue;
    }

    @Override
    public void afficher() {
        Message selection = vue.getMessageSelectionne();
        messages = service.boiteDeReception();
        vue.afficherMessages(messages, selection);
        majSousTitre();
        selectionChangee();
    }

    private void majSousTitre() {
        vue.setSousTitre(messages.isEmpty()
                ? "Aucun message pour l'instant. Les acheteurs intéressés par tes annonces t'écriront ici."
                : messages.size() + " message(s) reçu(s), dont " + service.nombreNonLus() + " non lu(s).");
    }

    private void selectionChangee() {
        Message message = vue.getMessageSelectionne();
        if (message == null) {
            vue.afficherAucunMessage(messages.isEmpty());
            return;
        }
        service.marquerLu(message);
        vue.actualiserListe();
        majSousTitre();
        surLecture.run();
        vue.afficherMessage(message, service.peutRepondre(message));
    }

    private void repondre() {
        Message message = vue.getMessageSelectionne();
        if (message == null) {
            return;
        }
        try {
            service.repondre(message, vue.getReponse());
            vue.viderReponse();
            vue.information("Réponse envoyée", "Ta réponse a été envoyée à " + message.getExpediteur() + ".");
        } catch (IllegalArgumentException e) {
            vue.erreur(e.getMessage());
        }
    }
}
