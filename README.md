# Pac-Man (JavaFX)

Version du jeu Pac-Man développée en **Java 21** avec **JavaFX** et **Gradle**.
Pac-Man se déplace dans un labyrinthe généré aléatoirement, mange des pac-gommes et évite quatre fantômes.

## Sommaire

- [Le jeu](#le-jeu)
- [Installation et lancement](#installation-et-lancement)
- [Structure du projet](#structure-du-projet)
- [Architecture](#architecture)
- [Détails techniques](#détails-techniques)
- [Améliorations possibles](#améliorations-possibles)
- [Crédits](#crédits)

---

## Le jeu

### Règles

- Le labyrinthe (**19 × 15 cases**) est **différent à chaque partie** : des murs sont placés au hasard.
- Une **pac-gomme** est posée sur chaque case libre. Chaque gomme mangée rapporte **1 point**.
- Pac-Man commence avec **3 vies** (♥♥♥).
- **4 fantômes** (rouge, rose, bleu, orange) se déplacent au hasard, d'une case toutes les 0,5 seconde.
- Si un fantôme et Pac-Man se retrouvent sur la même case, Pac-Man **perd une vie** et réapparaît sur une case libre choisie au hasard.
- À 0 vie, les fantômes s'arrêtent, Pac-Man devient « mort », un message `GAME OVER` avec le score final s'affiche, ainsi qu'un petit message en japonais lettre par lettre dans la barre du haut.
- Le bouton **« Nouvelle partie »** génère une nouvelle carte et relance le jeu.

### Contrôles

| Touche | Action |
|---|---|
| ↑ | Monter d'une case |
| ↓ | Descendre d'une case |
| ← | Aller à gauche d'une case |
| → | Aller à droite d'une case |

Pac-Man avance d'**une case par appui** sur une touche (pas de déplacement continu). Il ne peut pas traverser les murs.

---

## Installation et lancement

### Ce qu'il faut installer

| Outil | Pourquoi | Obligatoire |
|---|---|---|
| **JDK 21** | Compiler et lancer le jeu | Oui |
| **Git** | Récupérer le projet | Non (on peut télécharger le zip depuis GitHub) |

Gradle et JavaFX n'ont **pas** besoin d'être installés : le script `gradlew` les télécharge automatiquement au premier lancement (connexion internet nécessaire).

#### Installer le JDK 21

| Système | Commande |
|---|---|
| **Windows** | `winget install EclipseAdoptium.Temurin.21.JDK` |
| **macOS** | `brew install --cask temurin@21` |
| **Linux (Debian/Ubuntu)** | `sudo apt install openjdk-21-jdk` |

Ou télécharger l'installeur sur <https://adoptium.net> (choisir la version 21).

Vérifier ensuite dans un **nouveau** terminal :

```
java -version
```

La version affichée doit commencer par `21`.

### Récupérer le projet

```
git clone https://github.com/TON-PSEUDO/TON-DEPOT.git
cd TON-DEPOT
```

### Lancer le jeu

Depuis le dossier qui contient `build.gradle` :

| Système | Commande |
|---|---|
| **Windows** (PowerShell ou cmd) | `.\gradlew.bat run` |
| **macOS / Linux** | `./gradlew run` |

Sur macOS / Linux, en cas de « Permission denied » : `chmod +x gradlew`, puis relancer (ou utiliser `sh gradlew run`).

Au premier lancement, le téléchargement de Gradle et de JavaFX peut prendre une minute. La fenêtre du jeu s'ouvre ensuite.

### Lancer depuis IntelliJ IDEA

1. *File → Open* et choisir le dossier qui contient `build.gradle`.
2. Attendre la fin de l'import Gradle (si besoin, choisir le JDK 21 dans *File → Project Structure → SDKs*).
3. Ouvrir `PacmanApplication.java` et cliquer sur le triangle vert à côté de `main`.
   Autre possibilité : onglet **Gradle** → *Tasks → application → run*.

### Problèmes fréquents

| Message | Cause et solution |
|---|---|
| `This build uses a Java 8 JVM` / `requires at least JVM runtime version 11` | Le terminal utilise un vieux Java. Installer le JDK 21, rouvrir le terminal, vérifier avec `java -version`. |
| `JAVA_HOME is set to an invalid directory` | `JAVA_HOME` pointe vers un dossier qui n'existe plus : le faire pointer vers le JDK 21 ou le supprimer. |
| `Could not resolve ...` / erreur de téléchargement | Vérifier la connexion internet (ou le proxy) et relancer. |
| Erreurs bizarres avec des chemins | Éviter les accents et les espaces dans le chemin du projet (par exemple `C:\projets\Pacman`). |

---

## Structure du projet

```
Pacman/
├── build.gradle                  Configuration Gradle (Java 21, JavaFX 21.0.1)
├── settings.gradle
├── gradlew / gradlew.bat         Scripts Gradle (aucune installation de Gradle requise)
├── gradle/wrapper/               Wrapper Gradle 8.12
└── src/main/
    ├── java/fr/univartois/butinfo/ihm/
    │   ├── PacmanApplication.java      Point d'entrée : charge la vue, relie modèle et contrôleur
    │   ├── controller/
    │   │   └── PacmanController.java   Contrôleur JavaFX : affichage, clavier, bouton
    │   ├── view/
    │   │   └── IPacmanController.java  Interface que le modèle utilise pour notifier la vue
    │   └── model/
    │       ├── PacmanGame.java         Logique du jeu (déplacements, score, vies, collisions)
    │       ├── GameMap.java            La carte : grille de tuiles
    │       ├── GameMapFactory.java     Génération des cartes (murs fixes + murs aléatoires)
    │       ├── Tile.java               Une case (contenu + gomme éventuelle)
    │       ├── TileContent.java        Contenu d'une case : PATH ou WALL
    │       ├── Gum.java                Types de gommes : PACGUM, MEGAGUM
    │       ├── AbstractCharacter.java  Position et santé d'un personnage
    │       ├── Player.java             Pac-Man (3 vies, score)
    │       └── Ghost.java              Fantôme (mouvement aléatoire animé)
    └── resources/fr/univartois/butinfo/ihm/
        ├── pacman-view.fxml            Interface (barre du haut, carte, message de fin)
        └── images/                     Sprites (Pac-Man, fantômes, murs, gommes...)
```

---

## Architecture

Le projet sépare **modèle**, **vue** et **contrôleur** :

- **Modèle** (`model/`) : toute la logique du jeu, sans dépendance à l'affichage. `PacmanGame` gère les déplacements, le score, les vies et les collisions. Il prévient la vue uniquement à travers l'interface `IPacmanController`.
- **Vue** (`pacman-view.fxml`) : l'interface JavaFX décrite en FXML (barre avec le titre, le score, les vies et le bouton, la carte au centre, le message de fin en bas).
- **Contrôleur** (`PacmanController`) : implémente `IPacmanController`. Il construit la grille d'images, capte les touches du clavier et met à jour les libellés.

Les éléments du jeu sont reliés à l'affichage par des **propriétés JavaFX et des bindings** :

- le contenu d'une case (`Tile.contentProperty`) est lié à l'image affichée ;
- la gomme d'une case (`Tile.gumProperty`) est liée à la visibilité et à l'image de la gomme : quand Pac-Man la mange, elle disparaît toute seule ;
- la ligne et la colonne d'un personnage (`rowProperty`, `columnProperty`) sont liées à la position de son image.

### Les classes principales

| Classe | Rôle |
|---|---|
| `PacmanGame` | Crée la partie, place les personnages, gère les déplacements, les gommes, les collisions et la fin de partie |
| `GameMap` / `Tile` | Grille de 15 × 19 tuiles ; chaque tuile a un contenu (chemin ou mur) et peut porter une gomme |
| `GameMapFactory` | Fabrique de cartes : carte vide, carte avec murs réguliers, carte avec murs aléatoires |
| `AbstractCharacter` | Classe mère des personnages (position observable, points de vie) |
| `Player` | Pac-Man : 3 vies et un score |
| `Ghost` | Fantôme : se déplace au hasard grâce à une `Timeline` JavaFX (toutes les 0,5 s) |

---

## Détails techniques

- **Génération de la carte** (`GameMapFactory.createMapWithRandomWalls`) :
  1. une carte entourée de murs ;
  2. des rangées de murs régulières, une ligne sur deux ;
  3. un mur supplémentaire placé à une colonne aléatoire sur chaque ligne intermédiaire, ce qui rend chaque partie différente.
- **Taille de l'affichage** : chaque case fait 32 × 32 pixels, la fenêtre n'est pas redimensionnable.
- **Images** : chargées une seule fois puis gardées en cache dans le contrôleur.
- **Fantômes** : un `Timeline` par fantôme, arrêtés à la fin de la partie et à chaque nouvelle partie.
- **Dépendances** : `javafx.controls` et `javafx.fxml` (version 21.0.1) via le plugin Gradle `org.openjfx.javafxplugin` 0.1.0.

---

## Améliorations possibles

- Condition de victoire quand toutes les gommes sont mangées (pour l'instant la partie ne s'arrête que quand Pac-Man n'a plus de vie).
- Utiliser les **méga-gommes** : l'énumération `Gum.MEGAGUM` et son image existent déjà, mais elles ne sont pas encore placées sur la carte.
- Fantômes « effrayés » après une méga-gomme (images `afraid.png` et `hurt.png` déjà présentes), et bonus fruits (images de cerises, pomme, fraise... déjà présentes).
- Fantômes qui poursuivent Pac-Man au lieu de se déplacer au hasard.
- Déplacement continu de Pac-Man, niveaux successifs, meilleur score.

---

## Crédits

- Squelette du projet fourni par **Romain Wallon** (Université d'Artois), distribué à des fins éducatives.
- Pac-Man est une marque de Bandai Namco ; ce projet est un exercice pédagogique sans but commercial.
