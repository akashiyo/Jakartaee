package Exercices.VenteVehiculesGUI.service;

import Exercices.VenteVehiculesGUI.model.Donnees;
import Exercices.VenteVehiculesGUI.model.Session;

/** Regroupe les services de l'application, qui partagent les mêmes données et la même session. */
public record Services(ServiceAuthentification authentification,
                       ServiceAnnonces annonces,
                       ServiceMessagerie messagerie,
                       ServiceUtilisateurs utilisateurs) {

    /** Crée tous les services à partir des données. */
    public static Services creer(Donnees donnees) {
        Session session = new Session();
        ServiceMessagerie messagerie = new ServiceMessagerie(
                donnees.getMessagerie(), donnees.getUtilisateurs(), session);
        return new Services(
                new ServiceAuthentification(donnees.getUtilisateurs(), session),
                new ServiceAnnonces(donnees.getAnnonces(), messagerie, session),
                messagerie,
                new ServiceUtilisateurs(donnees.getUtilisateurs(), donnees.getAnnonces(), session));
    }
}
