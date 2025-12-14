# Powder Sandbox (Java) — Starter

Projet de départ pour coder un falling-sand "à la Powder Toy" en Java,
avec une architecture propre et des données orientées performance.

## Démarrer dans IntelliJ IDEA

1. Ouvre le dossier du projet (File > Open).
2. IntelliJ détecte Maven (pom.xml) : accepte l'import.
3. Lance la classe :
   `fr.valentin.powder.desktop.DesktopLauncher`

Alternative en ligne de commande :
```bash
mvn -q exec:java
```

## Contrôles

- Clic gauche : peindre le matériau sélectionné
- Clic droit : gomme (VIDE)
- Molette : taille du pinceau
- 1..4 : SABLE / EAU / MUR / FUMÉE
- Espace : pause
- C : clear

## Architecture

- `fr.valentin.powder.engine`
  - `world` : données de grille (tableaux primitifs)
  - `sim` : boucle de simulation + règles par matériau
  - `render` : rendu grille -> pixels ARGB
  - `util` : RNG simple

- `fr.valentin.powder.desktop`
  - `ui` : fenêtre Swing + double buffering + input

## Comment ajouter un matériau

1. Ajoute une entrée dans `CellType` (id, densité, couleur).
2. Crée une règle dans `engine.sim.rules` (implémente `MaterialRule`).
3. Enregistre la règle dans `Simulation` (table `rulesById`).

