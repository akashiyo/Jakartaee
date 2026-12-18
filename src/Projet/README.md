# Nuit Blanche

Un jeu de conduite de nuit, en noir et blanc, écrit en Java avec Swing.

Une voiture roule sur une route à trois voies. Des voitures arrivent en face, phares allumés : il faut **changer de voie** pour les éviter. Des barrières de chantier barrent toute la route : il faut **sauter** par-dessus. Des jetons bonus rapportent des points en plus. La vitesse augmente petit à petit, jusqu'à l'accident.

Les joueurs ont un compte, leurs scores sont enregistrés dans un classement, et un administrateur peut gérer les joueurs. Ce projet reprend tout ce qui a été vu dans le package `Exercices`, organisé selon une architecture **MVC**.

## Prérequis

- **Java 21 ou plus récent** : le code utilise des `record` et le `switch` sur les types (`case VoitureAdverse voiture ->`). Le projet est configuré avec le JDK 27.
- Aucune bibliothèque à installer : Swing est inclus dans Java.

## Lancer le jeu

### Depuis IntelliJ

1. Dans le panneau **Project**, ouvrir `src` → `Projet`.
2. Ouvrir **`Main.java`**.
3. Cliquer sur la **flèche verte ▶** à gauche de `public static void main`, puis **Run 'Main.main()'**.
4. La fenêtre **Nuit Blanche** s'ouvre sur l'écran de connexion.

Pour relancer ensuite : flèche verte en haut à droite d'IntelliJ (ou `Maj + F10`), avec **Main** sélectionné.

### En ligne de commande

Depuis la **racine du projet** (le dossier qui contient `src`) :

```bash
javac -encoding UTF-8 -d out $(find src/Projet -name "*.java")
java -cp out Projet.Main
```

Sous PowerShell, remplacer la première commande par :

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src/Projet -Filter *.java).FullName
```

### Premier lancement

Au tout premier lancement, un compte administrateur est créé :

| Pseudo  | Mot de passe |
|---------|--------------|
| `admin` | `admin`      |

On peut aussi créer son propre compte avec **Créer un compte** (pseudo de 3 à 15 caractères, mot de passe d'au moins 4 caractères).

### Où sont enregistrées les données ?

Dans un dossier **`donnees/`**, créé automatiquement dans le dossier depuis lequel le jeu est lancé (avec IntelliJ : la racine du projet) :

| Fichier | Contenu | Format d'une ligne |
|---------|---------|--------------------|
| `donnees/joueurs.csv` | Les comptes | `pseudo;sel;hash;ROLE` |
| `donnees/scores.csv` | Toutes les parties jouées | `pseudo;points;DIFFICULTE;date` |

Les mots de passe ne sont jamais enregistrés en clair (hash SHA-256 avec un sel aléatoire). Pour tout remettre à zéro, il suffit de supprimer le dossier `donnees/` : le compte `admin` / `admin` sera recréé au lancement suivant. Ce dossier est ignoré par git (voir `.gitignore`).

## Comment jouer

| Touche | Action |
|--------|--------|
| `←` `→` ou `Q` `D` | Changer de voie |
| `Espace` ou `↑` | Sauter (pour passer au-dessus des barrières) |
| `P` | Pause / reprendre |
| `Échap` | Pause ; une seconde fois : retour au menu |
| `Entrée` | Après un accident : rejouer tout de suite |

**Les règles :**

- Une **voiture en face** provoque un accident, même en sautant : il faut changer de voie.
- Une **barrière** (bandes noires et blanches) barre les trois voies : il faut sauter au bon moment.
- Un **bonus** (anneau blanc) rapporte **50 points**.
- Le **score** augmente avec la distance parcourue, et la vitesse augmente avec le temps.

**Les difficultés :**

| Difficulté | Vitesse de départ | Accélération | Obstacles |
|------------|-------------------|--------------|-----------|
| Facile     | 65 km/h  | lente   | espacés |
| Normal     | 80 km/h  | moyenne | moyens  |
| Difficile  | 100 km/h | rapide  | serrés  |

Chaque difficulté a son propre classement.

## Les écrans

| Écran | Contenu |
|-------|---------|
| **Connexion** | Connexion ou création de compte, à côté d'une affiche avec le titre du jeu |
| **Menu** | Choix de la difficulté, record personnel, boutons Jouer, Classement, Administration (admin seulement), Se déconnecter |
| **Jeu** | La route, le score, la vitesse, les bonus ; décompte 3-2-1 au départ ; écran de pause ; carte de fin avec « Nouveau record » |
| **Classement** | Les 10 meilleurs scores de chaque difficulté ; les scores du joueur connecté sont en gras |
| **Administration** | Liste des joueurs (parties jouées, meilleur score), suppression d'un joueur, remise à zéro du classement |

## Architecture MVC

Le code est découpé en couches qui ont chacune un rôle précis :

```
src/Projet/
├── Main.java              Point d'entrée : crée les services et lance le contrôleur
├── model/                 MODÈLE : les données, sans affichage ni fichiers
├── service/               SERVICES : les règles du jeu et l'enregistrement dans les fichiers
├── controller/            CONTRÔLEURS : relient les écrans aux services
└── ui/                    VUE : les écrans Swing
    └── composants/        Composants graphiques réutilisables (thème, boutons arrondis…)
```

```
   Clavier / souris
         │
         ▼
   ┌───────────┐  action (ex. « Jouer »)   ┌──────────────┐   appelle   ┌───────────┐
   │    Vue    │ ────────────────────────▶ │  Contrôleur  │ ──────────▶ │  Services │
   │   (ui)    │ ◀──────────────────────── │ (controller) │ ◀────────── │ (service) │
   └───────────┘   données à afficher      └──────────────┘   résultats └─────┬─────┘
                                                                              │ lit / modifie
                                                                              ▼
                                                                        ┌───────────┐
                                                                        │  Modèle   │
                                                                        │  (model)  │
                                                                        └───────────┘
```

- **La vue ne connaît pas les services.** Un écran se contente d'afficher ce qu'on lui donne et de signaler les actions de l'utilisateur (par exemple `setActionJouer(...)`).
- **Le contrôleur décide.** Il reçoit l'action, appelle le bon service, puis renvoie les données à afficher à l'écran.
- **Le modèle ne sait pas se dessiner.** C'est `RenduPartie` (dans la vue) qui sait à quoi ressemble une voiture ou une barrière.

### Le modèle (`model`)

| Classe | Rôle |
|--------|------|
| `Entite` | Classe abstraite : position, taille, déplacement, collision |
| `Joueur` | La voiture du joueur : voie, glissement latéral, saut |
| `Obstacle` | Classe abstraite : méthode `bloque(joueur)` |
| `VoitureAdverse` | Obstacle qui bloque toujours, et roule plus vite que la route |
| `Barriere` | Obstacle qui ne bloque pas une voiture en train de sauter |
| `Bonus` | Jeton qui rapporte 50 points |
| `Partie` | État d'une partie : entités, vitesse, distance, score, état |
| `EtatPartie` | Enum : `DECOMPTE`, `EN_COURS`, `PAUSE`, `TERMINEE` |
| `Difficulte` | Enum avec la vitesse, l'accélération et la fréquence des obstacles |
| `Route` | Dimensions de la route et position des voies |
| `Utilisateur` / `Administrateur` | Comptes ; l'administrateur est un super utilisateur |
| `Score`, `StatistiquesJoueur` | Records : un résultat de partie, un résumé de joueur |

### Les services (`service`)

| Classe | Rôle |
|--------|------|
| `MoteurJeu` | Les règles : faire avancer la partie, gérer les commandes, détecter les collisions |
| `GenerateurObstacles` | Fait apparaître voitures, barrières et bonus, de plus en plus souvent ; évite les situations impossibles |
| `ServiceUtilisateurs` | Inscription, connexion, suppression ; lecture et écriture de `joueurs.csv` |
| `ServiceScores` | Enregistrement des scores, classement, records ; lecture et écriture de `scores.csv` |
| `Securite` | Génération du sel et hachage SHA-256 des mots de passe |

### Les contrôleurs (`controller`)

| Classe | Rôle |
|--------|------|
| `ControleurApplication` | Navigation entre les écrans, connexion, classement, administration |
| `ControleurJeu` | Boucle de jeu (environ 60 images par seconde avec un `javax.swing.Timer`), touches du clavier, enregistrement du score |

### La vue (`ui`)

| Classe | Rôle |
|--------|------|
| `FenetrePrincipale` | La fenêtre ; passe d'un écran à l'autre avec un `CardLayout` |
| `EcranConnexion`, `EcranMenu`, `EcranJeu`, `EcranClassement`, `EcranAdmin` | Les écrans |
| `EcranTableau` | Base commune du classement et de l'administration |
| `RenduPartie` | Dessine la route, les entités, le tableau de bord et les messages |
| `Affiche` | Panneau décoratif : le titre et une route en perspective |
| `SelecteurDifficulte` | Les trois boutons Facile / Normal / Difficile |
| `composants/` | `Theme` (couleurs, polices), `BoutonArrondi`, `BordureArrondie`, `CarteArrondie`, `BarreDefilementUI`, `Dialogues` |

## Ce que le projet reprend des exercices

| Exercice | Ce qui est réutilisé dans Nuit Blanche |
|----------|----------------------------------------|
| **SayHello** | Lecture et validation des saisies de l'utilisateur (pseudo, mot de passe) |
| **Entreprise** | Classes, encapsulation, getters ; listes d'objets |
| **RechercheMot** | Écriture dans un fichier, étendue ici à la lecture : comptes et scores sont conservés entre deux lancements |
| **Musique** | Enums avec libellé (`Difficulte`), records (`Score`), hachage des mots de passe, administrateur qui hérite de l'utilisateur |
| **VenteVehicules** | Séparation des services (`ServiceUtilisateurs`, `ServiceScores`), exceptions avec messages clairs, suppression d'un utilisateur et de ses données |
| **VenteVehiculesGUI** | Interface Swing noir et blanc, boutons arrondis, `CardLayout`, tableaux stylés, boîtes de dialogue |

**Ce qui est nouveau :**

- **Architecture MVC** en packages séparés.
- **Boucle de jeu** avec `javax.swing.Timer` et pas de temps (`dt`) mesuré avec `System.nanoTime()`, pour que la vitesse ne dépende pas de l'ordinateur.
- **Dessin 2D** avec `Graphics2D` : mise à l'échelle, dégradés (faisceaux des phares), transformations (agrandissement pendant le saut), transparence.
- **Détection de collisions** avec des rectangles (`Rectangle2D.intersects`).
- **Polymorphisme** : chaque obstacle décide lui-même s'il bloque le joueur (`bloque()`), le moteur n'a pas besoin de connaître son type exact.
- **Classes abstraites** (`Entite`, `Obstacle`) et **switch sur les types** (`case VoitureAdverse voiture ->`).
- **Key bindings** Swing (`InputMap` / `ActionMap`) pour le clavier.
- **Persistance dans des fichiers CSV**, avec lecture tolérante : une ligne abîmée est ignorée au lieu de faire planter le jeu.

## Tests effectués

Le jeu a été vérifié avec trois programmes de test (non inclus dans le projet) :

- **Règles et fichiers (23 vérifications)** :
  - une barrière arrête la voiture au sol mais pas en saut ;
  - on ne peut pas sauter par-dessus une voiture ;
  - les bonus sont comptés ;
  - la pause fige la partie ;
  - les comptes et les scores sont relus après redémarrage ;
  - les mots de passe ne sont pas en clair ;
  - les lignes abîmées sont ignorées.
- **Jouabilité** : un robot qui esquive et saute a joué 60 parties. Il tient en moyenne 88 s en Facile, 57 s en Normal et 36 s en Difficile. Il ne perd qu'à très grande vitesse, ce qui montre que le générateur ne crée pas de situation impossible.
- **Bout en bout (23 vérifications)** sur la vraie application :
  - inscription, partie, touches, enregistrement du score et record ;
  - classement par difficulté ;
  - déconnexion, connexion de l'administrateur et suppression d'un joueur, avec ses données retirées des fichiers.

## Limites et idées d'amélioration

- Pas de son.
- Un seul joueur à la fois sur l'ordinateur ; le classement est local (pas en ligne).
- Le mot de passe `admin` par défaut devrait être changé ; on pourrait ajouter un écran pour modifier son mot de passe.
- Idées : nouveaux obstacles (flaques qui font glisser, voitures qui changent de voie), bonus spéciaux (bouclier, ralenti), classement en ligne avec une API Jakarta EE.
