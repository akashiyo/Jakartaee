# VenteVehicules

Système de vente de véhicules entre particuliers, en console. Les utilisateurs peuvent :

- s'inscrire et se connecter ;
- voir la liste des véhicules proposés à la vente ;
- proposer leur véhicule à la vente ;
- contacter un vendeur ;
- modifier leur annonce.

Un administrateur est un super utilisateur : il peut faire tout ce que fait un utilisateur, et il peut en plus supprimer des annonces et des utilisateurs.

Comme demandé, toutes les entrées et sorties se font dans la console, et rien n'est sauvegardé en base de données : les données restent en mémoire pendant l'exécution.

## Lancer le programme

### Depuis IntelliJ

Ouvrir `VenteVehiculesApp.java` et cliquer sur la flèche verte à côté de la méthode `main`.

### En ligne de commande

Depuis la racine du projet :

```bash
javac -encoding UTF-8 -d out src/Exercices/VenteVehicules/*.java
java -cp out Exercices.VenteVehicules.VenteVehiculesApp
```

### Comptes de démonstration

Trois comptes et quatre annonces sont créés au démarrage :

| Pseudo  | Mot de passe | Rôle           | Annonces                         |
|---------|--------------|----------------|----------------------------------|
| `admin` | `admin`      | Administrateur | aucune                           |
| `jean`  | `jean1234`   | Utilisateur    | Peugeot 208, Renault Clio        |
| `marie` | `marie1234`  | Utilisateur    | Tesla Model 3, Toyota Yaris      |

Ces données sont définies dans `DonneesDemo.java`, partagé avec la version graphique (package `VenteVehiculesGUI`).

## Fonctionnalités

### Inscription et connexion

- Le pseudo doit être unique et ne pas contenir d'espaces. Les majuscules ne comptent pas : `Jean` et `jean` sont le même compte.
- Le mot de passe doit faire au moins 4 caractères. Il n'est jamais stocké en clair : seul son hash SHA-256 salé est conservé.
- Le numéro de téléphone doit contenir 10 à 12 chiffres. Les espaces, points et tirets sont acceptés (`06 12 34 56 78`).
- Après l'inscription, l'utilisateur est directement connecté.

### Menu utilisateur

| Choix | Action |
|-------|--------|
| 1 | Voir les véhicules à vendre, et ouvrir une annonce pour voir son détail |
| 2 | Rechercher un véhicule par marque ou modèle, avec un prix maximum |
| 3 | Mettre son véhicule en vente |
| 4 | Contacter un vendeur |
| 5 | Gérer ses annonces : modifier le prix, le kilométrage, la description, ou retirer l'annonce |
| 6 | Ouvrir sa messagerie (le nombre de messages non lus est affiché dans le menu) |
| 0 | Se déconnecter |

### Mettre un véhicule en vente

Le vendeur saisit la marque, le modèle, l'année, le carburant, le kilométrage, le prix et une description. Les valeurs sont contrôlées :

| Champ | Valeurs acceptées |
|-------|-------------------|
| Année | de 1900 à l'année en cours |
| Carburant | Essence, Diesel, Hybride, Électrique, GPL |
| Kilométrage | de 0 à 2 000 000 km |
| Prix | de 1 à 10 000 000 € |

Les nombres peuvent être saisis avec des espaces : `8 000` est accepté.

### Contacter un vendeur

L'utilisateur choisit une annonce (les siennes ne sont pas proposées), voit son détail puis écrit un message. Le message arrive dans la messagerie du vendeur, et le numéro de téléphone du vendeur est affiché.

Dans sa messagerie, l'utilisateur voit ses messages reçus, du plus récent au plus ancien. Un `•` marque les messages non lus. Il peut répondre à chaque message, sauf si le compte de l'expéditeur a été supprimé.

### Modifier son annonce

Le vendeur peut changer le prix, le kilométrage et la description. La marque, le modèle, l'année et le carburant ne sont pas modifiables : s'ils sont faux, il faut retirer l'annonce et en publier une nouvelle. Le retrait d'une annonce demande une confirmation.

### Menu administrateur

L'administrateur voit le même menu, avec trois options en plus :

| Choix | Action |
|-------|--------|
| 7 | Supprimer une annonce : le vendeur est prévenu par un message |
| 8 | Voir les utilisateurs, avec leur téléphone et leur nombre d'annonces |
| 9 | Supprimer un utilisateur, ainsi que toutes ses annonces |

Chaque suppression demande une confirmation. L'administrateur ne peut pas supprimer son propre compte.

## Exemple d'utilisation

```
Quelle annonce t'intéresse ?
  1. #1 Peugeot 208 - 2019, 54 000 km, Essence - 12 500 € (vendeur : jean)
  2. #2 Renault Clio - 2015, 132 000 km, Diesel - 6 900 € (vendeur : jean)
  3. #3 Tesla Model 3 - 2021, 38 000 km, Électrique - 29 900 € (vendeur : marie)
  4. #4 Toyota Yaris - 2020, 41 500 km, Hybride - 15 200 € (vendeur : marie)
  0. Retour
> 1

Annonce #1 Peugeot 208
  Véhicule    : Peugeot 208 (2019, Essence, 54 000 km)
  Prix        : 12 500 €
  Vendeur     : jean
  Publiée le  : 18/12/2026
  Description : Très bon état, carnet d'entretien à jour, deux jeux de clés.
Ton message pour jean : Encore dispo ?
Message envoyé. Tu peux aussi appeler le vendeur au 0611223344.
```

Quand `jean` se connecte ensuite, son menu affiche `6. Ma messagerie (1 non lu(s))`.

## Structure du code

Tout le programme se trouve dans le package `Exercices.VenteVehicules` :

| Fichier | Rôle |
|---------|------|
| `VenteVehiculesApp.java` | Programme principal : méthode `main`, menus et saisies |
| `DonneesDemo.java` | Comptes et annonces chargés au démarrage |
| `Utilisateur.java` | Un compte : pseudo, téléphone, mot de passe haché |
| `Administrateur.java` | Hérite de `Utilisateur` : c'est le super utilisateur |
| `GestionUtilisateurs.java` | Inscription, connexion, liste et suppression des comptes |
| `Annonce.java` | Une annonce : vendeur, véhicule, prix, description, date de publication |
| `Vehicule.java` | Le véhicule : marque, modèle, année, carburant, kilométrage |
| `Carburant.java` | Les types de carburant (enum) |
| `GestionAnnonces.java` | Publication, recherche et suppression des annonces |
| `Message.java` | Un message entre deux utilisateurs à propos d'une annonce |
| `Messagerie.java` | Envoi des messages et boîte de réception |

### Notions Java utilisées

- **Héritage** : `Administrateur extends Utilisateur`, avec redéfinition de `estAdmin()`. Le menu vérifie `instanceof Administrateur` pour afficher les options d'administration.
- **Encapsulation** : les champs sont privés. Seuls ceux qu'on a le droit de modifier (prix, description, kilométrage) ont un setter.
- **Enum** : `Carburant`, avec un libellé lisible.
- **Collections** : `ArrayList` pour les annonces et les messages, `LinkedHashMap` pour les comptes.
- **Streams et lambdas** : recherche, filtres des annonces par vendeur, boîte de réception.
- **Generics** : la méthode `choisir(...)` de `VenteVehiculesApp` affiche n'importe quelle liste numérotée et renvoie l'élément choisi.
- **Exceptions** : `GestionUtilisateurs.inscrire(...)` lève une `IllegalArgumentException` avec un message clair quand une information est invalide.

## Limites

- **Pas de sauvegarde** : comme le demande l'énoncé, tout est perdu à la fermeture du programme.
- **Une seule session à la fois** : les utilisateurs se connectent l'un après l'autre dans la même console.
- **Mot de passe admin par défaut** : le compte `admin` / `admin` est pratique pour un exercice, mais ne serait pas acceptable dans une vraie application.
