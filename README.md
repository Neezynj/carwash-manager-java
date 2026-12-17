# Station de Lavage — Gestionnaire Console (Java POO)

Application console développée en Java dans le cadre du module **Conception et Programmation Objet** (EFREI Paris - Année 2026/2027). Elle permet de piloter l'activité quotidienne d'une station de nettoyage manuel de véhicules.

## Fonctionnalités principales

* **Gestion de la clientèle :** ajout (avec numérotation automatique continue), recherche et tri lexicographique des clients.
* **Catalogue de prestations & tarification :** calcul dynamique des tarifs selon la catégorie du véhicule (`A` : citadine, `B` : berline, `C` : monospace/4x4), le niveau de prestation (*Express*, *Sale*, *Très Sale*) et le type de salissure.
* **Planification des rendez-vous :** gestion d'un planning glissant sur 7 jours (hors lundi, de 10h00 à 18h00 par créneaux de 30 minutes) et recherche de disponibilités par jour ou par horaire.
* **Persistance des données** *(partie 2)* **:** sauvegarde et chargement automatique des clients et des rendez-vous via des fichiers texte formatés (`FileWriter`, `BufferedReader`).

## Architecture du projet

* `Client` : modélisation des fiches clients et comparaison lexicographique (`placerApres`).
* `Prestation` (et sous-classes `PrestationExpress`, `PrestationSale`, `PrestationTresSale`) : hiérarchie métier et calcul des coûts par phase (prélavage, lavage, séchage, intérieur).
* `RendezVous` : association entre un client, une prestation et son tarif.
* `Etablissement` : gestion centralisée du tableau 1D de clients (trié) et du planning 2D de rendez-vous (16 créneaux × 7 jours), recherche de créneaux ; entrées/sorties fichiers en partie 2.
* `Saisie` : regroupe les lectures clavier (`Scanner`) pour ne pas les mélanger avec les traitements et les affichages.
* `Main` : jeu d'essais de la partie 1 (vérifications automatiques `[OK]` / `[ECHEC]`, puis recherche interactive de créneaux).

Tout le code est dans le paquetage `carwash` (`src/carwash/`).

## Tarifs appliqués

| Phase | Catégorie A | Catégorie B | Catégorie C |
|---|---|---|---|
| Prélavage (sale, très sale) | 5,00 € | 7,50 € | 8,75 € |
| Lavage | 20,00 € | 30,00 € | 35,00 € |
| Séchage | 10,00 € | 10,50 € | 11,00 € |
| Nettoyage intérieur (option en express, inclus sinon) | 30,00 € | 30,00 € | 40,00 € |

Surcoût *très sale*, ajouté au prélavage **et** au lavage : 1 nourriture 4 €, 2 boue 3 €, 3 transpiration 5 €, 4 graisse 6 €
(choisi pour retrouver l'exemple du sujet : catégorie A, transpiration = 75 €).

## Prérequis & Exécution

* **Environnement :** Java JDK 17+ / Apache NetBeans IDE
* **Lancement :**
  1. Cloner le dépôt : `git clone https://github.com/Neezynj/carwash-manager-java.git`
  2. Dans NetBeans : *File > Open Project* puis sélectionner le dossier du dépôt (projet `CarwashManager`).
  3. Exécuter le projet (classe principale `carwash.Main`). En partie 1, `Main` lance le jeu d'essais ; le menu console arrivera en partie 2.

## Organisation Git

* `main` : versions validées et rendues.
* `dev` : branche d'intégration (les branches `feat/*` y sont fusionnées).
* `feat/client`, `feat/prestation`, `feat/planning`, `feat/fichiers` : une branche par fonctionnalité.

## Équipe & Jalons

* **Membres :** Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY *(Rappel : vérifier les consignes sur les cartouches d'identification en en-tête de chaque fichier `.java`)*.
* **Partie 1 (Modélisation & méthodes de base) :** 17 décembre 2026 — terminée
* **Version finale & Rapport :** 18 janvier 2027
* **Soutenance orale :** 19 janvier 2027
