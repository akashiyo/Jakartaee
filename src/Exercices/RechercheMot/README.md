# RechercheMot

Programme Java en console qui lit des phrases saisies par l'utilisateur, puis lui demande des mots à chercher dedans. Quand l'utilisateur tape `stop`, le programme s'arrête et enregistre toute la session dans un fichier texte.

## Fonctionnement

1. **Saisie des phrases** : le programme demande 3 phrases et les stocke dans un tableau `String[]`. Une phrase vide est refusée et redemandée.
2. **Recherche de mots** : le programme demande ensuite un mot, en boucle. Pour chaque mot, il indique :
   - s'il est présent ou non dans les phrases ;
   - son nombre d'occurrences ;
   - les numéros des phrases qui le contiennent.
3. **Arrêt** : quand l'utilisateur tape `stop` (majuscules ou minuscules), le programme écrit la session dans `recherche_mot.txt` puis se termine.

### Règles de recherche

- La recherche porte sur le **mot entier** : `chat` ne trouve pas `chaton`.
- Elle **ignore les majuscules** : `Chat`, `CHAT` et `chat` sont équivalents.
- Les **accents** sont bien gérés : `CAFÉ` trouve `café`.
- La ponctuation est ignorée : `chat` est trouvé dans `Le chat dort.`
- Si l'utilisateur saisit plusieurs mots ou rien du tout, le programme lui demande un seul mot.

## Lancer le programme

### Depuis IntelliJ

Ouvrir `RechercheMot.java` et cliquer sur la flèche verte à côté de la méthode `main`.

### En ligne de commande

Depuis la racine du projet :

```bash
javac -encoding UTF-8 -d out src/Exercices/RechercheMot/RechercheMot.java
java -cp out Exercices.RechercheMot.RechercheMot
```

## Exemple d'utilisation

```
Écris-moi 3 phrases :
Phrase 1 : Le chat dort.
Phrase 2 : J'aime le café, le chat aussi !
Phrase 3 : Il fait beau.

Donne-moi un mot à chercher (ou "stop" pour quitter) : chat
Le mot "chat" existe : 2 occurrence(s), dans la/les phrase(s) [1, 2].

Donne-moi un mot à chercher (ou "stop" pour quitter) : chien
Le mot "chien" n'existe pas dans tes phrases.

Donne-moi un mot à chercher (ou "stop" pour quitter) : stop

Fin du programme. Tout a été écrit dans .../recherche_mot.txt
```

## Fichier généré

Le fichier `recherche_mot.txt` est créé dans le dossier depuis lequel le programme est lancé (avec IntelliJ, c'est en général la racine du projet). Il est écrasé à chaque nouvelle exécution.

Contenu correspondant à l'exemple ci-dessus :

```
=== Session du 18/12/2026 13:40:47 ===

Phrases saisies :
  1. Le chat dort.
  2. J'aime le café, le chat aussi !
  3. Il fait beau.

Recherches :
  - Le mot "chat" existe : 2 occurrence(s), dans la/les phrase(s) [1, 2].
  - Le mot "chien" n'existe pas dans tes phrases.
```

## Personnalisation

Trois constantes en haut de la classe permettent de modifier le comportement :

| Constante        | Valeur par défaut   | Rôle                                   |
|------------------|---------------------|----------------------------------------|
| `NB_PHRASES`     | `3`                 | Nombre de phrases demandées            |
| `MOT_STOP`       | `"stop"`            | Mot qui arrête le programme            |
| `FICHIER_SORTIE` | `recherche_mot.txt` | Nom du fichier où la session est écrite |

## Structure du code

| Méthode          | Rôle                                                                  |
|------------------|-----------------------------------------------------------------------|
| `main`           | Lit les phrases, gère la boucle de questions puis lance l'écriture     |
| `chercherMot`    | Découpe chaque phrase en mots et compte les occurrences du mot cherché |
| `ecrireFichier`  | Écrit les phrases et l'historique des recherches dans le fichier (UTF-8) |
