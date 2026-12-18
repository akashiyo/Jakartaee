package Exercices.VenteVehicules;

import java.util.ArrayList;
import java.util.List;

public class GestionAnnonces {

    private final List<Annonce> annonces = new ArrayList<>();
    private int prochainId = 1;

    public Annonce publier(Utilisateur vendeur, Vehicule vehicule, int prix, String description) {
        Annonce annonce = new Annonce(prochainId++, vendeur, vehicule, prix, description);
        annonces.add(annonce);
        return annonce;
    }

    public List<Annonce> getAnnonces() {
        return List.copyOf(annonces);
    }

    public List<Annonce> getAnnoncesDe(Utilisateur vendeur) {
        return annonces.stream().filter(a -> a.appartientA(vendeur)).toList();
    }

    /** Annonces que l'utilisateur peut contacter : toutes sauf les siennes. */
    public List<Annonce> getAnnoncesDesAutres(Utilisateur utilisateur) {
        return annonces.stream().filter(a -> !a.appartientA(utilisateur)).toList();
    }

    /** Recherche par marque ou modèle (ignore la casse) et prix maximum. */
    public List<Annonce> rechercher(String texte, int prixMax) {
        String recherche = texte.toLowerCase();
        return annonces.stream()
                .filter(a -> a.getPrix() <= prixMax)
                .filter(a -> recherche.isEmpty()
                        || a.getVehicule().getMarque().toLowerCase().contains(recherche)
                        || a.getVehicule().getModele().toLowerCase().contains(recherche))
                .toList();
    }

    public void supprimer(Annonce annonce) {
        annonces.remove(annonce);
    }

    /** Supprime toutes les annonces d'un vendeur et renvoie leur nombre. */
    public int supprimerAnnoncesDe(Utilisateur vendeur) {
        int avant = annonces.size();
        annonces.removeIf(a -> a.appartientA(vendeur));
        return avant - annonces.size();
    }
}
