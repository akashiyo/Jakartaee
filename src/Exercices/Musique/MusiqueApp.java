package Exercices.Musique;

import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.Set;
import java.util.function.Function;

public class MusiqueApp {

    private final Scanner scanner = new Scanner(System.in);
    private final Catalogue catalogue = new Catalogue();
    private final GestionUtilisateurs utilisateurs = new GestionUtilisateurs();
    private final RecommandeurIA ia = new RecommandeurIA();

    public static void main(String[] args) {
        new MusiqueApp().demarrer();
    }

    private void demarrer() {
        catalogue.chargerDonneesDemo();
        utilisateurs.ajouterAdministrateur("admin", "admin");

        System.out.println("=== Bienvenue sur MusiqueApp ===");
        while (true) {
            System.out.println("\n1. S'inscrire");
            System.out.println("2. Se connecter");
            System.out.println("0. Quitter");
            switch (lireChoix(0, 2)) {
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
        try {
            Utilisateur utilisateur = utilisateurs.inscrire(pseudo, motDePasse);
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
            System.out.println("\n--- Menu de " + utilisateur.getPseudo() + " ---");
            System.out.println("1. Voir tous les morceaux");
            System.out.println("2. Voir les morceaux par genre");
            System.out.println("3. S'abonner / se désabonner d'un artiste");
            System.out.println("4. Ajouter / retirer un morceau des favoris");
            System.out.println("5. Ajouter / retirer un artiste des favoris");
            System.out.println("6. Mon profil (abonnements et favoris)");
            System.out.println("7. Playlist proposée par l'IA selon mon humeur");
            // L'administrateur est un super utilisateur : il a les mêmes options, plus celles-ci
            if (utilisateur instanceof Administrateur) {
                System.out.println("8. [Admin] Ajouter un morceau");
                System.out.println("9. [Admin] Supprimer un morceau");
                System.out.println("10. [Admin] Voir les utilisateurs");
                System.out.println("11. [Admin] Supprimer un utilisateur");
            }
            System.out.println("0. Se déconnecter");

            int max = utilisateur instanceof Administrateur ? 11 : 7;
            switch (lireChoix(0, max)) {
                case 1 -> afficherListe("Morceaux disponibles", catalogue.getMorceaux());
                case 2 -> afficherParGenre();
                case 3 -> abonnement(utilisateur);
                case 4 -> favoriMorceau(utilisateur);
                case 5 -> favoriArtiste(utilisateur);
                case 6 -> afficherProfil(utilisateur);
                case 7 -> recommandation(utilisateur);
                case 8 -> ajouterMorceau();
                case 9 -> supprimerMorceau();
                case 10 -> afficherUtilisateurs();
                case 11 -> supprimerUtilisateur(utilisateur);
                case 0 -> {
                    System.out.println("Déconnecté.");
                    return;
                }
            }
        }
    }

    // ---------- Fonctions utilisateur ----------

    private void afficherParGenre() {
        Genre genre = choisir("Choisis un genre :", List.of(Genre.values()), Genre::getLibelle);
        if (genre != null) {
            afficherListe("Morceaux " + genre.getLibelle(), catalogue.getMorceauxParGenre(genre));
        }
    }

    private void abonnement(Utilisateur utilisateur) {
        Artiste artiste = choisir("Choisis un artiste :", catalogue.getArtistes(),
                a -> a.nom() + (utilisateur.getAbonnements().contains(a) ? " (abonné)" : ""));
        if (artiste != null) {
            boolean abonne = utilisateur.basculerAbonnement(artiste);
            System.out.println(abonne ? "Tu es maintenant abonné à " + artiste + "."
                    : "Tu es désabonné de " + artiste + ".");
        }
    }

    private void favoriMorceau(Utilisateur utilisateur) {
        Morceau morceau = choisir("Choisis un morceau :", catalogue.getMorceaux(),
                m -> m + (utilisateur.getMorceauxFavoris().contains(m) ? " ★" : ""));
        if (morceau != null) {
            boolean ajoute = utilisateur.basculerMorceauFavori(morceau);
            System.out.println("\"" + morceau.titre() + "\"" + (ajoute ? " ajouté aux" : " retiré des") + " favoris.");
        }
    }

    private void favoriArtiste(Utilisateur utilisateur) {
        Artiste artiste = choisir("Choisis un artiste :", catalogue.getArtistes(),
                a -> a.nom() + (utilisateur.getArtistesFavoris().contains(a) ? " ★" : ""));
        if (artiste != null) {
            boolean ajoute = utilisateur.basculerArtisteFavori(artiste);
            System.out.println(artiste + (ajoute ? " ajouté aux" : " retiré des") + " favoris.");
        }
    }

    private void afficherProfil(Utilisateur utilisateur) {
        System.out.println("\nProfil de " + utilisateur.getPseudo()
                + (utilisateur.estAdmin() ? " (administrateur)" : ""));
        afficherListe("Abonnements", List.copyOf(utilisateur.getAbonnements()));
        afficherListe("Artistes favoris", List.copyOf(utilisateur.getArtistesFavoris()));
        afficherListe("Morceaux favoris", List.copyOf(utilisateur.getMorceauxFavoris()));
    }

    private void recommandation(Utilisateur utilisateur) {
        Humeur humeur = choisir("Quelle est ton humeur du moment ?", List.of(Humeur.values()), Humeur::getLibelle);
        if (humeur == null) {
            return;
        }
        List<Morceau> playlist = ia.recommander(utilisateur, humeur, catalogue.getMorceaux());
        if (playlist.isEmpty()) {
            System.out.println("Aucun morceau ne correspond à cette humeur pour l'instant.");
            return;
        }
        System.out.println("\n" + ia.message(humeur));
        for (int i = 0; i < playlist.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + playlist.get(i));
        }
    }

    // ---------- Fonctions administrateur ----------

    private void ajouterMorceau() {
        String titre = lireTexte("Titre : ");
        String nomArtiste = lireTexte("Artiste : ");
        Genre genre = choisir("Genre :", List.of(Genre.values()), Genre::getLibelle);
        if (genre == null) {
            return;
        }
        System.out.print("Durée en secondes : ");
        int duree = lireChoix(1, 3600);

        Set<Humeur> humeurs = EnumSet.noneOf(Humeur.class);
        System.out.println("Humeurs associées (choisis-en une par une) :");
        while (true) {
            String dejaChoisies = humeurs.stream().map(Humeur::getLibelle).toList().toString();
            Humeur humeur = choisir("Ajouter une humeur " + dejaChoisies + " (0 pour terminer) :",
                    List.of(Humeur.values()), Humeur::getLibelle);
            if (humeur == null) {
                if (humeurs.isEmpty()) {
                    System.out.println("Il faut au moins une humeur.");
                    continue;
                }
                break;
            }
            humeurs.add(humeur);
        }

        Morceau morceau = catalogue.ajouterMorceau(titre, nomArtiste, genre, duree, humeurs);
        System.out.println("Morceau ajouté : " + morceau);
    }

    private void supprimerMorceau() {
        Morceau morceau = choisir("Morceau à supprimer :", catalogue.getMorceaux(), Morceau::toString);
        if (morceau != null) {
            catalogue.supprimerMorceau(morceau);
            // On retire aussi le morceau des favoris de tout le monde
            utilisateurs.getUtilisateurs().forEach(u -> u.retirerMorceau(morceau));
            System.out.println("Morceau supprimé.");
        }
    }

    private void afficherUtilisateurs() {
        System.out.println("\nUtilisateurs inscrits :");
        for (Utilisateur u : utilisateurs.getUtilisateurs()) {
            System.out.println("  - " + u.getPseudo() + (u.estAdmin() ? " (admin)" : "")
                    + " : " + u.getAbonnements().size() + " abonnement(s), "
                    + (u.getMorceauxFavoris().size() + u.getArtistesFavoris().size()) + " favori(s)");
        }
    }

    private void supprimerUtilisateur(Utilisateur admin) {
        List<Utilisateur> autres = utilisateurs.getUtilisateurs().stream()
                .filter(u -> u != admin)
                .toList();
        Utilisateur cible = choisir("Utilisateur à supprimer :", autres,
                u -> u.getPseudo() + (u.estAdmin() ? " (admin)" : ""));
        if (cible != null) {
            utilisateurs.supprimer(cible.getPseudo());
            System.out.println("Compte " + cible.getPseudo() + " supprimé.");
        }
    }

    // ---------- Utilitaires de saisie / affichage ----------

    private <T> void afficherListe(String titre, List<T> elements) {
        System.out.println("\n" + titre + " :");
        if (elements.isEmpty()) {
            System.out.println("  (aucun)");
        }
        for (T element : elements) {
            System.out.println("  - " + element);
        }
    }

    /** Affiche une liste numérotée et renvoie l'élément choisi, ou null si l'utilisateur tape 0. */
    private <T> T choisir(String question, List<T> options, Function<T, String> libelle) {
        if (options.isEmpty()) {
            System.out.println("Rien à choisir pour l'instant.");
            return null;
        }
        System.out.println(question);
        for (int i = 0; i < options.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + libelle.apply(options.get(i)));
        }
        System.out.println("  0. Retour");
        int choix = lireChoix(0, options.size());
        return choix == 0 ? null : options.get(choix - 1);
    }

    private int lireChoix(int min, int max) {
        while (true) {
            System.out.print("> ");
            String saisie = scanner.nextLine().trim();
            try {
                int choix = Integer.parseInt(saisie);
                if (choix >= min && choix <= max) {
                    return choix;
                }
            } catch (NumberFormatException ignored) {
                // on redemande
            }
            System.out.println("Choix invalide, entre un nombre entre " + min + " et " + max + ".");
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
}
