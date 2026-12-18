# MusiqueApp

Application Java de musique en console. Les utilisateurs peuvent :

- s'inscrire et se connecter ;
- voir les morceaux et les genres musicaux disponibles ;
- s'abonner à des artistes ;
- mettre en favoris des morceaux et des artistes ;
- recevoir une playlist proposée par une « IA » selon leur humeur du moment.

Un administrateur est un super utilisateur : il peut faire tout ce que fait un utilisateur, et il gère en plus le catalogue et les comptes.

## Lancer le programme

### Depuis IntelliJ

Ouvrir `MusiqueApp.java` et cliquer sur la flèche verte à côté de la méthode `main`.

### En ligne de commande

Depuis la racine du projet :

```bash
javac -encoding UTF-8 -d out src/Exercices/Musique/*.java
java -cp out Exercices.Musique.MusiqueApp
```

### Compte administrateur

Un compte administrateur est créé au démarrage :

| Pseudo  | Mot de passe |
|---------|--------------|
| `admin` | `admin`      |

## Fonctionnalités

### Inscription et connexion

- Le pseudo doit être unique et ne pas contenir d'espaces. Les majuscules ne comptent pas : `Alice` et `alice` sont le même compte.
- Le mot de passe doit faire au moins 4 caractères.
- Le mot de passe n'est jamais stocké en clair : seul son hash SHA-256 salé est conservé.
- Après l'inscription, l'utilisateur est directement connecté.

### Menu utilisateur

| Choix | Action |
|-------|--------|
| 1 | Voir tous les morceaux |
| 2 | Voir les morceaux d'un genre |
| 3 | S'abonner à un artiste, ou se désabonner |
| 4 | Ajouter un morceau aux favoris, ou l'en retirer |
| 5 | Ajouter un artiste aux favoris, ou l'en retirer |
| 6 | Voir son profil (abonnements et favoris) |
| 7 | Recevoir une playlist selon son humeur |
| 0 | Se déconnecter |

Pour les abonnements et les favoris, le même choix sert à ajouter puis à retirer. Dans les listes, `(abonné)` et `★` indiquent ce qui est déjà suivi ou en favori.

### Menu administrateur

L'administrateur voit le même menu, avec quatre options en plus :

| Choix | Action |
|-------|--------|
| 8  | Ajouter un morceau (titre, artiste, genre, durée, humeurs) |
| 9  | Supprimer un morceau (il est aussi retiré des favoris de tous les utilisateurs) |
| 10 | Voir la liste des utilisateurs |
| 11 | Supprimer un utilisateur (l'administrateur ne peut pas supprimer son propre compte) |

Si l'artiste d'un nouveau morceau n'existe pas encore, il est créé automatiquement.

### Playlist selon l'humeur

L'utilisateur choisit son humeur parmi : Joyeux, Triste, Énergique, Détendu, Concentré, Romantique. Le programme propose jusqu'à 5 morceaux.

> **Remarque :** il n'y a pas de vrai modèle d'IA derrière. La recommandation est un calcul de points, qui fonctionne sans connexion ni clé d'API.

Chaque morceau du catalogue est associé à une ou plusieurs humeurs. Seuls les morceaux qui correspondent à l'humeur choisie sont retenus, puis ils sont classés selon les goûts de l'utilisateur :

| Critère | Points |
|---------|--------|
| L'utilisateur est abonné à l'artiste | +3 |
| L'artiste est dans ses favoris | +2 |
| Le genre du morceau est présent dans ses morceaux favoris | +2 |
| Le morceau est déjà dans ses favoris | +1 |

À score égal, les morceaux sont mélangés : la playlist varie d'une demande à l'autre.

## Exemple d'utilisation

```
Quelle est ton humeur du moment ?
  1. Joyeux
  2. Triste
  3. Énergique
  ...
> 3

Plein d'énergie ? On monte le volume :
  1. Tonnerre - Voltage [Rock, 4:05]
  2. Route 9 - Voltage [Rock, 4:23]
  3. Bitume - MC Nova [Rap, 3:07]
  4. Pulse - Neon Drift [Électro, 3:56]
```

Ici, l'utilisateur est abonné à Voltage et a mis *Tonnerre* en favori : les morceaux de Voltage arrivent donc en tête.

## Catalogue de démonstration

Au démarrage, le catalogue contient 14 morceaux fictifs, 2 par genre :

| Genre | Artiste |
|-------|---------|
| Pop | Les Pastels |
| Rock | Voltage |
| Rap | MC Nova |
| Jazz | Quartet Lumen |
| Électro | Neon Drift |
| Classique | Orchestre Aurore |
| R&B | Aya Moon |

Ces données sont définies dans la méthode `chargerDonneesDemo()` de `Catalogue.java`.

## Structure du code

Tout le programme se trouve dans le package `Exercices.Musique` :

| Fichier | Rôle |
|---------|------|
| `MusiqueApp.java` | Programme principal : méthode `main`, menus et saisies |
| `Utilisateur.java` | Un compte : mot de passe haché, abonnements et favoris |
| `Administrateur.java` | Hérite de `Utilisateur` : c'est le super utilisateur |
| `GestionUtilisateurs.java` | Inscription, connexion, liste et suppression des comptes |
| `Catalogue.java` | Liste des morceaux et des artistes, données de démonstration |
| `RecommandeurIA.java` | Calcul de la playlist selon l'humeur |
| `Morceau.java` | Un morceau : titre, artiste, genre, durée, humeurs (record) |
| `Artiste.java` | Un artiste (record) |
| `Genre.java` | Les genres musicaux (enum) |
| `Humeur.java` | Les humeurs possibles (enum) |

### Notions Java utilisées

- **Héritage** : `Administrateur extends Utilisateur`, avec redéfinition de `estAdmin()`. Le menu vérifie `instanceof Administrateur` pour afficher les options d'administration.
- **Records** : `Morceau` et `Artiste` sont des classes de données immuables.
- **Enums** : `Genre` et `Humeur`, chacun avec un libellé lisible.
- **Collections** : `LinkedHashSet` pour les favoris (pas de doublons, ordre d'ajout conservé), `LinkedHashMap` pour les comptes et les artistes.
- **Streams et lambdas** : filtres du catalogue, calcul des genres préférés.
- **Generics** : la méthode `choisir(...)` de `MusiqueApp` affiche n'importe quelle liste numérotée et renvoie l'élément choisi.

## Limites

- **Pas de sauvegarde** : les comptes, les favoris et les morceaux ajoutés restent en mémoire et sont perdus à la fermeture du programme.
- **IA simulée** : la recommandation est un calcul de points, pas un vrai modèle d'IA.
- **Mot de passe admin par défaut** : le compte `admin` / `admin` est pratique pour un exercice, mais ne serait pas acceptable dans une vraie application.
