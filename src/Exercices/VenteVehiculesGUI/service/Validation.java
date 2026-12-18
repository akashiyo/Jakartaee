package Exercices.VenteVehiculesGUI.service;

import Exercices.VenteVehiculesGUI.util.Saisie;

/** Contrôles communs aux services : lèvent une IllegalArgumentException avec un message pour l'utilisateur. */
final class Validation {

    private Validation() {
    }

    static String obligatoire(String texte, String nomChamp) {
        if (texte == null || texte.isBlank()) {
            throw new IllegalArgumentException("Le champ « " + nomChamp + " » est obligatoire.");
        }
        return texte.trim();
    }

    static int entre(int valeur, String nomChamp, int min, int max) {
        if (valeur < min || valeur > max) {
            throw new IllegalArgumentException("« " + nomChamp + " » doit être un nombre entre "
                    + Saisie.formater(min) + " et " + Saisie.formater(max) + ".");
        }
        return valeur;
    }
}
