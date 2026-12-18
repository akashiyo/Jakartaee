package Exercices.VenteVehicules;

import java.time.Year;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Function;

public class VenteVehiculesApp {

    private static final int PRIX_MAX = 10_000_000;
    private static final int KM_MAX = 2_000_000;

    private final Scanner scanner = new Scanner(System.in);
    private final GestionUtilisateurs utilisateurs = new GestionUtilisateurs();
    private final GestionAnnonces annonces = new GestionAnnonces();
    private final Messagerie messagerie = new Messagerie();

    public static void main(String[] args) {
        new VenteVehiculesApp().demarrer();
    }

    private void demarrer() {
        DonneesDemo.charger(utilisateurs, annonces);

        System.out.println("=== Bienvenue sur AutoParticuliers : vente de véhicules entre particuliers ===");
        while (true) {
            System.out.println("\n1. S'inscrire");
            System.out.println("2. Se connecter");
            System.out.println("0. Quitter");
            switch (lireEntier("> ", 0, 2)) {
                case 1 -> inscription();
                case 2 -> connexion();
                case 0 -> {
                    System.out.println("À bientôt !");
                    return;
                }
            }
        }
    }

    // ---------- Inscription / connexion ----------

    private void inscription() {
        String pseudo = lireTexte("Pseudo : ");
        String motDePasse = lireTexte("Mot de passe (4 caractères minimum) : ");
        String telephone = lireTexte("Téléphone : ");
        try {
            Utilisateur utilisateur = utilisateurs.inscrire(pseudo, motDePasse, telephone);
            System.out.println("Compte créé, bienvenue " + utilisateur.getPseudo() + " !");
            menuPrincipal(utilisateur);
        } catch (IllegalArgumentException e) {
            System.out.println("Inscription impossible : " + e.getMessage());
        }
    }

    private void connexion() {
        String pseudo = lireTexte("Pseudo : ");
        String motDePasse = lireTexte("Mot de passe : ");
        Optional<Utilisateur> utilisateur = utilisateurs.connecter(pseudo, motDePasse);
        if (utilisateur.isEmpty()) {
            System.out.println("Pseudo ou mot de passe incorrect.");
            return;
        }
        System.out.println("Connecté en tant que " + utilisateur.get().getPseudo()
                + (utilisateur.get().estAdmin() ? " (administrateur)" : "") + ".");
        menuPrincipal(utilisateur.get());
    }

    // ---------- Menu principal ----------

    private void menuPrincipal(Utilisateur utilisateur) {
        while (true) {
            long nonLus = messagerie.nombreNonLus(utilisateur.getPseudo());

            System.out.println("\n--- Menu de " + utilisateur.getPseudo() + " ---");
            System.out.println("1. Voir les véhicules à vendre");
            System.out.println("2. Rechercher un véhicule");
            System.out.println("3. Mettre mon véhicule en vente");
            System.out.println("4. Contacter un vendeur");
            System.out.println("5. Gérer mes annonces (modifier / retirer)");
            System.out.println("6. Ma messagerie" + (nonLus > 0 ? " (" + nonLus + " non lu(s))" : ""));
            // L'administrateur est un super utilisateur : mêmes options, plus celles-ci
            if (utilisateur instanceof Administrateur) {
                System.out.println("7. [Admin] Supprimer une annonce");
                System.out.println("8. [Admin] Voir les utilisateurs");
                System.out.println("9. [Admin] Supprimer un utilisateur");
            }
            System.out.println("0. Se déconnecter");

            int max = utilisateur instanceof Administrateur ? 9 : 6;
            switch (lireEntier("> ", 0, max)) {
                case 1 -> parcourirAnnonces(annonces.getAnnonces());
                case 2 -> rechercher();
                case 3 -> mettreEnVente(utilisateur);
                case 4 -> contacterVendeur(utilisateur);
                case 5 -> gererMesAnnonces(utilisateur);
                case 6 -> ouvrirMessagerie(utilisateur);
                case 7 -> supprimerAnnonce(utilisateur);
                case 8 -> afficherUtilisateurs();
                case 9 -> supprimerUtilisateur(utilisateur);
                case 0 -> {
                    System.out.println("Déconnecté.");
                    return;
                }
            }
        }
    }

    // ---------- Fonctions utilisateur ----------

    /** Affiche une liste d'annonces et permet d'en ouvrir une pour voir le détail. */
    private void parcourirAnnonces(List<Annonce> liste) {
        if (liste.isEmpty()) {
            System.out.println("Aucune annonce trouvée.");
            return;
        }
        while (true) {
            Annonce annonce = choisir("\n" + liste.size() + " annonce(s). Choisis-en une pour voir le détail :",
                    liste, Annonce::toString);
            if (annonce == null) {
                return;
            }
            System.out.println("\n" + annonce.getDetail());
        }
    }

    private void rechercher() {
        System.out.print("Marque ou modèle (Entrée pour tout) : ");
        String texte = scanner.nextLine().trim();
        System.out.print("Prix maximum en € (Entrée pour aucun) : ");
        String saisiePrix = scanner.nextLine().trim();
        int prixMax = PRIX_MAX;
        if (!saisiePrix.isEmpty()) {
            try {
                prixMax = Integer.parseInt(saisiePrix.replace(" ", ""));
            } catch (NumberFormatException e) {
                System.out.println("Prix invalide, il est ignoré.");
            }
        }
        parcourirAnnonces(annonces.rechercher(texte, prixMax));
    }

    private void mettreEnVente(Utilisateur vendeur) {
        System.out.println("\nDécris ton véhicule :");
        String marque = lireTexte("Marque : ");
        String modele = lireTexte("Modèle : ");
        int annee = lireEntier("Année : ", 1900, Year.now().getValue());
        Carburant carburant = choisir("Carburant :", List.of(Carburant.values()), Carburant::getLibelle);
        if (carburant == null) {
            System.out.println("Mise en vente annulée.");
            return;
        }
        int kilometrage = lireEntier("Kilométrage : ", 0, KM_MAX);
        int prix = lireEntier("Prix en € : ", 1, PRIX_MAX);
        String description = lireTexte("Description : ");

        Vehicule vehicule = new Vehicule(marque, modele, annee, carburant, kilometrage);
        Annonce annonce = annonces.publier(vendeur, vehicule, prix, description);
        System.out.println("Annonce publiée :\n" + annonce.getDetail());
    }

    private void contacterVendeur(Utilisateur acheteur) {
        Annonce annonce = choisir("Quelle annonce t'intéresse ?", annonces.getAnnoncesDesAutres(acheteur),
                Annonce::toString);
        if (annonce == null) {
            return;
        }
        System.out.println("\n" + annonce.getDetail());
        String contenu = lireTexte("Ton message pour " + annonce.getVendeur().getPseudo() + " : ");
        envoyer(acheteur.getPseudo(), annonce.getVendeur().getPseudo(), annonce.getTitre(), contenu);
        System.out.println("Message envoyé. Tu peux aussi appeler le vendeur au "
                + annonce.getVendeur().getTelephone() + ".");
    }

    private void gererMesAnnonces(Utilisateur vendeur) {
        Annonce annonce = choisir("Tes annonces :", annonces.getAnnoncesDe(vendeur), Annonce::toString);
        if (annonce == null) {
            return;
        }
        while (true) {
            System.out.println("\n" + annonce.getDetail());
            System.out.println("\n1. Modifier le prix");
            System.out.println("2. Modifier le kilométrage");
            System.out.println("3. Modifier la description");
            System.out.println("4. Retirer l'annonce (véhicule vendu)");
            System.out.println("0. Retour");
            switch (lireEntier("> ", 0, 4)) {
                case 1 -> {
                    annonce.setPrix(lireEntier("Nouveau prix en € : ", 1, PRIX_MAX));
                    System.out.println("Prix modifié.");
                }
                case 2 -> {
                    annonce.getVehicule().setKilometrage(lireEntier("Nouveau kilométrage : ", 0, KM_MAX));
                    System.out.println("Kilométrage modifié.");
                }
                case 3 -> {
                    annonce.setDescription(lireTexte("Nouvelle description : "));
                    System.out.println("Description modifiée.");
                }
                case 4 -> {
                    if (confirmer("Retirer définitivement l'annonce " + annonce.getTitre() + " ?")) {
                        annonces.supprimer(annonce);
                        System.out.println("Annonce retirée.");
                        return;
                    }
                }
                case 0 -> {
                    return;
                }
            }
        }
    }

    private void ouvrirMessagerie(Utilisateur utilisateur) {
        while (true) {
            List<Message> recus = messagerie.boiteDeReception(utilisateur.getPseudo());
            Message message = choisir("\nBoîte de réception (• = non lu) :", recus, Message::getEntete);
            if (message == null) {
                return;
            }
            message.marquerLu();
            System.out.println("\nDe " + message.getExpediteur() + " à propos de " + message.getTitreAnnonce() + " :");
            System.out.println("  \"" + message.getContenu() + "\"");

            if (utilisateurs.getUtilisateurs().stream()
                    .noneMatch(u -> u.getPseudo().equalsIgnoreCase(message.getExpediteur()))) {
                System.out.println("(Ce compte n'existe plus, impossible de répondre.)");
            } else if (confirmer("Répondre ?")) {
                String reponse = lireTexte("Ta réponse : ");
                envoyer(utilisateur.getPseudo(), message.getExpediteur(), message.getTitreAnnonce(), reponse);
                System.out.println("Réponse envoyée.");
            }
        }
    }

    // ---------- Fonctions administrateur ----------

    private void supprimerAnnonce(Utilisateur admin) {
        Annonce annonce = choisir("Annonce à supprimer :", annonces.getAnnonces(), Annonce::toString);
        if (annonce == null || !confirmer("Supprimer l'annonce " + annonce.getTitre() + " ?")) {
            return;
        }
        annonces.supprimer(annonce);
        // On prévient le vendeur, sauf si c'est l'admin qui supprime sa propre annonce
        if (!annonce.appartientA(admin)) {
            envoyer(admin.getPseudo(), annonce.getVendeur().getPseudo(), annonce.getTitre(),
                    "Votre annonce a été supprimée par un administrateur.");
        }
        System.out.println("Annonce supprimée.");
    }

    private void afficherUtilisateurs() {
        System.out.println("\nUtilisateurs inscrits :");
        for (Utilisateur u : utilisateurs.getUtilisateurs()) {
            System.out.println("  - " + u.getPseudo() + (u.estAdmin() ? " (admin)" : "")
                    + " - tél. " + u.getTelephone()
                    + " - " + annonces.getAnnoncesDe(u).size() + " annonce(s)");
        }
    }

    private void supprimerUtilisateur(Utilisateur admin) {
        List<Utilisateur> autres = utilisateurs.getUtilisateurs().stream()
                .filter(u -> u != admin)
                .toList();
        Utilisateur cible = choisir("Utilisateur à supprimer :", autres,
                u -> u.getPseudo() + (u.estAdmin() ? " (admin)" : "")
                        + " - " + annonces.getAnnoncesDe(u).size() + " annonce(s)");
        if (cible == null || !confirmer("Supprimer " + cible.getPseudo() + " et toutes ses annonces ?")) {
            return;
        }
        int nbAnnonces = annonces.supprimerAnnoncesDe(cible);
        utilisateurs.supprimer(cible);
        System.out.println("Compte " + cible.getPseudo() + " supprimé, ainsi que " + nbAnnonces + " annonce(s).");
    }

    // ---------- Utilitaires ----------

    private void envoyer(String expediteur, String destinataire, String titreAnnonce, String contenu) {
        messagerie.envoyer(new Message(expediteur, destinataire, titreAnnonce, contenu));
    }

    /** Affiche une liste numérotée et renvoie l'élément choisi, ou null si l'utilisateur tape 0. */
    private <T> T choisir(String question, List<T> options, Function<T, String> libelle) {
        if (options.isEmpty()) {
            System.out.println("Rien à afficher pour l'instant.");
            return null;
        }
        System.out.println(question);
        for (int i = 0; i < options.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + libelle.apply(options.get(i)));
        }
        System.out.println("  0. Retour");
        int choix = lireEntier("> ", 0, options.size());
        return choix == 0 ? null : options.get(choix - 1);
    }

    private int lireEntier(String question, int min, int max) {
        while (true) {
            System.out.print(question);
            String saisie = scanner.nextLine().trim().replace(" ", "");
            try {
                int valeur = Integer.parseInt(saisie);
                if (valeur >= min && valeur <= max) {
                    return valeur;
                }
            } catch (NumberFormatException ignored) {
                // on redemande
            }
            System.out.println("Valeur invalide, entre un nombre entre " + min + " et " + max + ".");
        }
    }

    private String lireTexte(String question) {
        while (true) {
            System.out.print(question);
            String saisie = scanner.nextLine().trim();
            if (!saisie.isEmpty()) {
                return saisie;
            }
            System.out.println("Ce champ ne peut pas être vide.");
        }
    }

    private boolean confirmer(String question) {
        System.out.print(question + " (o/n) : ");
        return scanner.nextLine().trim().equalsIgnoreCase("o");
    }
}
