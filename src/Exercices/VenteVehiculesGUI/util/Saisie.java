package Exercices.VenteVehiculesGUI.util;

/**
 * Conversion des textes saisis dans les formulaires et mise en forme des nombres.
 * Les bornes (prix maximum, année minimum…) sont des règles métier : elles sont vérifiées par les services.
 */
public final class Saisie {

    private Saisie() {
    }

    /** Convertit le texte en entier, sinon lève une exception avec un message clair. */
    public static int entier(String texte, String nomChamp) {
        String nettoye = nettoyer(texte);
        if (nettoye.isEmpty()) {
            throw new IllegalArgumentException("Le champ « " + nomChamp + " » est obligatoire.");
        }
        try {
            return Integer.parseInt(nettoye);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("« " + nomChamp + " » doit être un nombre entier.");
        }
    }

    /** Comme {@link #entier}, mais renvoie null si le champ est vide. */
    public static Integer entierOptionnel(String texte, String nomChamp) {
        return nettoyer(texte).isEmpty() ? null : entier(texte, nomChamp);
    }

    /** 12500 → "12 500". */
    public static String formater(int nombre) {
        return String.format("%,d", nombre).replace(',', ' ').replace('\u202F', ' ').replace('\u00A0', ' ');
    }

    private static String nettoyer(String texte) {
        return texte == null ? "" : texte.replace(" ", "").replace("\u00A0", "").replace("\u202F", "").trim();
    }
}
