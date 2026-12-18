package Exercices.VenteVehicules;

import java.util.ArrayList;
import java.util.List;

public class Messagerie {

    private final List<Message> messages = new ArrayList<>();

    public void envoyer(Message message) {
        messages.add(message);
    }

    /** Messages reçus par l'utilisateur, du plus récent au plus ancien. */
    public List<Message> boiteDeReception(String pseudo) {
        return messages.stream()
                .filter(m -> m.getDestinataire().equalsIgnoreCase(pseudo))
                .toList()
                .reversed();
    }

    public long nombreNonLus(String pseudo) {
        return boiteDeReception(pseudo).stream().filter(m -> !m.estLu()).count();
    }
}
