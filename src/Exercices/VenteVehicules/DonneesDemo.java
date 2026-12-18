package Exercices.VenteVehicules;

/**
 * Comptes et annonces de démonstration, pour ne pas démarrer avec un site vide.
 * Utilisé par la version console et par la version graphique (package VenteVehiculesGUI).
 */
public final class DonneesDemo {

    private DonneesDemo() {
    }

    public static void charger(GestionUtilisateurs utilisateurs, GestionAnnonces annonces) {
        utilisateurs.ajouterAdministrateur("admin", "admin", "0100000000");
        Utilisateur jean = utilisateurs.inscrire("jean", "jean1234", "0611223344");
        Utilisateur marie = utilisateurs.inscrire("marie", "marie1234", "0755667788");

        annonces.publier(jean, new Vehicule("Peugeot", "208", 2019, Carburant.ESSENCE, 54_000),
                12_500, "Très bon état, carnet d'entretien à jour, deux jeux de clés.");
        annonces.publier(jean, new Vehicule("Renault", "Clio", 2015, Carburant.DIESEL, 132_000),
                6_900, "Idéale jeune conducteur, contrôle technique OK.");
        annonces.publier(marie, new Vehicule("Tesla", "Model 3", 2021, Carburant.ELECTRIQUE, 38_000),
                29_900, "Autopilot, toit vitré, batterie en parfait état.");
        annonces.publier(marie, new Vehicule("Toyota", "Yaris", 2020, Carburant.HYBRIDE, 41_500),
                15_200, "Faible consommation, première main.");
    }
}
