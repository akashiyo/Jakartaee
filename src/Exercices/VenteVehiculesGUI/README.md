# VenteVehiculesGUI

Interface graphique (Swing) du gestionnaire d'annonces de voitures entre particuliers.

Cette version reprend le projet console `Exercices.VenteVehicules` : elle utilise ses classes métier (comptes, annonces, véhicules, messagerie) et remplace seulement l'affichage dans la console par des fenêtres. La version console reste utilisable telle quelle.

Le style est en **noir et blanc**, avec des **boutons aux bords arrondis**.

## Où s'affiche l'interface ?

C'est une **application de bureau**, pas un site web : il n'y a **pas d'adresse à ouvrir dans un navigateur** et pas de serveur à démarrer. Au lancement du programme, une **fenêtre « AutoParticuliers »** s'ouvre directement sur l'ordinateur, comme n'importe quel logiciel. Elle apparaît au centre de l'écran, avec une icône dans la barre des tâches de Windows.

Fermer cette fenêtre (croix en haut à droite) arrête le programme.

## Prérequis

- **Java 17 ou plus récent** : le code utilise des `record` et des `switch` fléchés. Le projet est configuré avec le JDK 27.
- Aucune bibliothèque à installer : Swing est inclus dans Java.

Pour vérifier la version de Java installée :

```bash
java -version
```

## Lancer le programme

### Depuis IntelliJ (le plus simple)

1. Dans le panneau **Project** à gauche, ouvrir `src` → `Exercices` → `VenteVehiculesGUI`.
2. Double-cliquer sur **`VenteVehiculesGUI.java`** (le fichier qui contient la méthode `main`).
3. Cliquer sur la **flèche verte ▶** à gauche de la ligne `public static void main`, puis sur **Run 'VenteVehiculesGUI.main()'**.
4. La fenêtre **AutoParticuliers** s'ouvre avec l'écran de connexion.

Pour les lancements suivants, la configuration est mémorisée : il suffit de cliquer sur la flèche verte en haut à droite d'IntelliJ (ou `Maj + F10`), en vérifiant que **VenteVehiculesGUI** est bien sélectionné dans la liste à côté.

IntelliJ compile automatiquement les deux packages nécessaires (`VenteVehicules` et `VenteVehiculesGUI`).

### En ligne de commande
Depuis la **racine du projet** (le dossier qui contient `src`), compiler les deux packages ensemble, puis lancer :

```bash
javac -encoding UTF-8 -d out src/Exercices/VenteVehicules/*.java $(find src/Exercices/VenteVehiculesGUI -name "*.java")
java -cp out Exercices.VenteVehiculesGUI.VenteVehiculesGUI
```

La première commande crée les fichiers compilés dans le dossier `out`. La seconde ouvre la fenêtre. Le terminal reste occupé tant que la fenêtre est ouverte.

### Premiers pas

1. Se connecter avec **`jean`** / **`jean1234`** (ou créer un compte avec **Créer un compte**).
2. La page **Annonces** s'affiche : cliquer sur une ligne du tableau pour voir la fiche du véhicule à droite.
3. Essayer le menu de gauche : **Vendre mon véhicule**, **Mes annonces**, **Messagerie**.
4. Pour voir les fonctions d'administration : **Se déconnecter** (en haut à droite), puis se connecter avec **`admin`** / **`admin`**.

Pour tester la messagerie : se connecter avec `marie`, contacter le vendeur de la Peugeot 208, se déconnecter, puis se connecter avec `jean` : le menu affiche **Messagerie (1)**.

### Comptes de démonstration

Les mêmes que pour la version console (définis dans `Exercices/VenteVehicules/DonneesDemo.java`) :

| Pseudo  | Mot de passe | Rôle           |
|---------|--------------|----------------|
| `admin` | `admin`      | Administrateur |
| `jean`  | `jean1234`   | Utilisateur    |
| `marie` | `marie1234`  | Utilisateur    |

### En cas de problème

| Problème | Solution |
|----------|----------|
| Rien ne s'affiche après le lancement | La fenêtre peut être cachée derrière IntelliJ : regarder dans la barre des tâches de Windows. |
| `Could not find or load main class` | Vérifier qu'on lance bien depuis la racine du projet, et le nom complet `Exercices.VenteVehiculesGUI.VenteVehiculesGUI`. |
| `cannot find symbol` sur `Annonce`, `Utilisateur`… | Les deux packages doivent être compilés ensemble (voir la commande `javac` ci-dessus). |
| Accents mal affichés (`Ã©`) | Ajouter `-encoding UTF-8` à la commande `javac`. |
| `invalid source release` ou erreur sur `record` | La version de Java est trop ancienne : installer Java 17 ou plus. |

## Les écrans

### Connexion et inscription

Au lancement, une carte centrée propose de se connecter. Le bouton **Créer un compte** affiche le formulaire d'inscription (pseudo, mot de passe, téléphone). La touche Entrée valide le formulaire. En cas d'erreur (mot de passe incorrect, pseudo déjà pris…), une boîte de dialogue explique le problème.

### L'application

Une fois connecté, la fenêtre se divise en trois zones :

- **en haut**, une barre noire avec le nom de l'utilisateur et le bouton **Se déconnecter** ;
- **à gauche**, le menu : la page affichée est marquée par un bouton noir ;
- **au centre**, la page choisie.

| Page | Contenu |
|------|---------|
| **Annonces** | Tableau des véhicules à vendre, recherche par marque ou modèle et prix maximum. Un clic sur une ligne affiche la fiche détaillée à droite, avec le bouton **Contacter le vendeur**. |
| **Vendre mon véhicule** | Formulaire de mise en vente : marque, modèle, année, carburant, kilométrage, prix et description. Après publication, l'application ouvre la page « Mes annonces ». |
| **Mes annonces** | Les annonces de l'utilisateur. Un clic sur une ligne permet de modifier le prix, le kilométrage et la description, ou de retirer l'annonce. |
| **Messagerie** | Les messages reçus, avec un point `●` et du gras pour les non lus. Le nombre de non lus est affiché dans le menu. Un clic sur un message l'affiche et permet d'y répondre. |

Pour contacter un vendeur, une boîte de dialogue demande le message. Après l'envoi, le numéro de téléphone du vendeur est affiché. Le bouton est grisé quand l'annonce sélectionnée est la sienne.

### Ce que l'administrateur voit en plus

L'administrateur est un super utilisateur : il a toutes les pages d'un utilisateur, plus :

- sur la page **Annonces**, un bouton **Supprimer l'annonce** (le vendeur est prévenu par message) ;
- une section **Administration** dans le menu, avec la page **Utilisateurs** : la liste des comptes (rôle, téléphone, nombre d'annonces) et le bouton **Supprimer l'utilisateur**, qui supprime aussi toutes ses annonces.

L'administrateur ne peut pas supprimer son propre compte. Chaque suppression demande une confirmation.

## Le style noir et blanc

Toutes les couleurs sont définies dans `ui/Theme.java` :

| Constante | Couleur | Utilisation |
|-----------|---------|-------------|
| `NOIR` | `#111111` | Boutons principaux, barre du haut, en-têtes de tableau, sélection |
| `GRIS_FONCE` | `#3A3A3A` | Étiquettes, survol des boutons noirs |
| `GRIS` | `#8A8A8A` | Sous-titres, textes secondaires |
| `GRIS_CLAIR` | `#D6D6D6` | Bordures, boutons désactivés |
| `GRIS_TRES_CLAIR` | `#F3F3F3` | Fond du menu et de l'écran de connexion |
| `BLANC` | `#FFFFFF` | Fond des pages et des cartes |

Les boutons arrondis sont dessinés à la main dans `ui/BoutonArrondi.java`, avec quatre styles :

| Style | Apparence | Exemple |
|-------|-----------|---------|
| `PLEIN` | Fond noir, texte blanc | « Se connecter », « Publier l'annonce » |
| `CONTOUR` | Fond blanc, bord et texte noirs | « Créer un compte », « Annuler » |
| `INVERSE` | Fond blanc sans bord, sur fond noir | « Se déconnecter » |
| `NAV` | Transparent, noir quand la page est affichée | Boutons du menu |

Chaque bouton s'éclaircit ou s'assombrit au survol de la souris. Les champs de saisie ont aussi des bords arrondis : gris au repos, noirs quand on écrit dedans.

## Structure du code (MVC)

Le code est découpé en couches. Chaque couche ne connaît que celle du dessous :

```
view  ──événements──▶  controller  ──▶  service  ──▶  model
 ▲                         │
 └───── affichage ─────────┘
```

| Package | Rôle |
|---------|------|
| *(racine)* | `VenteVehiculesGUI.java` : méthode `main`, crée les données, les services et le contrôleur principal |
| `model` | Les données. `Donnees` regroupe comptes, annonces et messages (classes métier du package console `Exercices.VenteVehicules`) ; `Session` retient l'utilisateur connecté |
| `service` | Les règles métier et les droits : validation des champs (prix, kilométrage, année…), qui peut modifier ou supprimer quoi, envoi des messages. Aucune dépendance à Swing |
| `controller` | Un contrôleur par écran : il réagit aux actions de la vue, appelle les services et dit à la vue quoi afficher. Les erreurs des services (`IllegalArgumentException`) sont affichées dans une boîte de dialogue |
| `view` | Les écrans Swing, passifs : ils affichent ce qu'on leur donne et signalent les clics (`surXxx(Runnable)`), sans jamais appeler un service |
| `ui` | Composants graphiques réutilisables : thème, boutons et bordures arrondis, boîtes de dialogue, formulaires |
| `util` | `Saisie` : conversion des textes saisis en nombres, mise en forme des nombres |

| Fichier | Rôle |
|---------|------|
| `model/Donnees.java` | Comptes, annonces et messagerie en mémoire, avec les données de démo |
| `model/Session.java` | Utilisateur connecté |
| `service/Services.java` | Crée et regroupe tous les services (même données, même session) |
| `service/ServiceAuthentification.java` | Connexion, inscription, déconnexion |
| `service/ServiceAnnonces.java` | Recherche, publication, modification, retrait, suppression par l'admin, contact du vendeur |
| `service/ServiceMessagerie.java` | Boîte de réception, messages non lus, réponse |
| `service/ServiceUtilisateurs.java` | Liste et suppression des comptes (administrateur) |
| `service/Validation.java` | Champs obligatoires et bornes des nombres |
| `controller/ControleurPrincipal.java` | Bascule entre l'écran de connexion et l'application |
| `controller/ControleurConnexion.java` | Connexion et inscription |
| `controller/ControleurApplication.java` | Menu selon le rôle, navigation, compteur de messages non lus |
| `controller/ControleurPage.java` | Interface des pages du menu : `afficher()` est appelé à chaque affichage |
| `controller/ControleurAnnonces.java` … `ControleurUtilisateurs.java` | Un contrôleur par page |
| `view/FenetrePrincipale.java` | La fenêtre |
| `view/Vue.java` | Base des écrans (boîtes de dialogue) |
| `view/VueConnexion.java` … `VueUtilisateurs.java` | Un écran par page |
| `view/FicheAnnonce.java` | Détail d'une annonce |
| `ui/Theme.java` | Couleurs, polices et création des composants stylés |
| `ui/BoutonArrondi.java` | Bouton aux bords arrondis |
| `ui/BordureArrondie.java` | Bordure arrondie des champs de saisie |
| `ui/CarteArrondie.java` | Panneau blanc aux coins arrondis |
| `ui/BarreDefilementUI.java` | Barre de défilement fine, sans flèches |
| `ui/Dialogues.java` | Boîtes de dialogue (information, confirmation, saisie) |
| `ui/Formulaire.java` | Mise en page des formulaires (étiquette au-dessus du champ) |
| `util/Saisie.java` | Conversion des nombres saisis |

### Exemple : publier une annonce

1. `VueVente` : l'utilisateur clique sur « Publier l'annonce » → la vue appelle l'action enregistrée par `surPublication`.
2. `ControleurVente.publier()` lit les champs de la vue et convertit les nombres avec `Saisie.entier`.
3. `ServiceAnnonces.publier(...)` vérifie les règles (marque obligatoire, prix entre 1 et 10 000 000…) et enregistre l'annonce dans le modèle.
4. Le contrôleur vide le formulaire, affiche « Annonce publiée » et ouvre la page « Mes annonces ».

### Notions Java et Swing utilisées

- **Architecture MVC avec services** : les vues ne contiennent aucune règle, les contrôleurs font le lien, les services portent la logique métier.
- **Réutilisation du code métier** : les services s'appuient sur `GestionUtilisateurs`, `GestionAnnonces` et `Messagerie` du package console.
- **`CardLayout`** : pour passer de l'écran de connexion à l'application, puis d'une page à l'autre.
- **`BorderLayout`, `GridBagLayout`, `FlowLayout`, `BoxLayout`** : mise en page des écrans.
- **Dessin personnalisé** : `paintComponent` redéfini avec `Graphics2D` et `RoundRectangle2D` pour les boutons et les cartes arrondis, avec l'anticrénelage activé.
- **`JTable` et `JList`** avec des rendus personnalisés (`TableCellRenderer`, `ListCellRenderer`).
- **Écouteurs d'événements** : clics (`ActionListener`) et changement de sélection (`ListSelectionListener`), écrits avec des lambdas.
- **Interface** : chaque contrôleur de page implémente `ControleurPage`, ce qui permet au menu de les recharger sans connaître leur type.
- **Event Dispatch Thread** : la fenêtre est créée avec `SwingUtilities.invokeLater`, comme le veut Swing.

## Limites

- **Pas de sauvegarde** : comme pour la version console, tout est perdu à la fermeture.
- **Une seule session à la fois** : pour passer d'un compte à l'autre (par exemple pour tester la messagerie), il faut se déconnecter puis se reconnecter.
- **Mot de passe admin par défaut** : `admin` / `admin` est pratique pour un exercice, mais ne serait pas acceptable dans une vraie application.
