# Station de Lavage — Gestionnaire Console (Java POO)

Application console développée en Java dans le cadre du module **Conception et Programmation Objet** (EFREI Paris — Année 2026/2027)[cite: 1, 2]. Elle permet de piloter l'activité quotidienne d'une station de nettoyage manuel de véhicules[cite: 2].

## Fonctionnalités principales

* **Gestion de la clientèle :** ajout (avec numérotation automatique continue), recherche et tri lexicographique des clients[cite: 3, 4].
* **Catalogue de prestations & tarification :** calcul dynamique des tarifs selon la catégorie du véhicule (`A` : citadine, `B` : berline, `C` : monospace/4x4), le niveau de prestation (*Express*, *Sale*, *Très Sale*) et le type de salissure[cite: 2, 3, 4].
* **Planification des rendez-vous :** gestion d'un planning glissant sur 7 jours (hors lundi, de 10h00 à 18h00 par créneaux de 30 minutes) et recherche de disponibilités par jour ou par horaire[cite: 2, 3, 4].
* **Persistance des données :** sauvegarde et chargement automatique des clients et des rendez-vous via des fichiers texte formatés (`FileWriter`, `BufferedReader`)[cite: 5, 6].

## Architecture du projet

* `Client` : modélisation des fiches clients et comparaison lexicographique (`placerApres`)[cite: 3, 4].
* `Prestation` (et sous-classes `PrestationExpress`, `PrestationSale`, `PrestationTresSale`) : hiérarchie métier et calcul des coûts par phase (prélavage, lavage, séchage, intérieur)[cite: 2, 3, 4].
* `RendezVous` : association entre un client, une prestation et son tarif[cite: 3].
* `Etablissement` : gestion centralisée des tableaux de clients/rendez-vous, planification et entrées/sorties fichiers[cite: 3, 4, 5, 6].

## Prérequis & Exécution

* **Environnement :** Java JDK 17+ / Apache NetBeans IDE[cite: 2]
* **Lancement :**
  1. Cloner le dépôt : `git clone https://github.com/<votre-user>/carwash-manager-java.git`
  2. Ouvrir le projet dans NetBeans.
  3. Exécuter la classe principale contenant le menu console[cite: 6].

## Équipe & Jalons

* **Membres :** [Prénom Nom 1], [Prénom Nom 2], [Prénom Nom 3], [Prénom Nom 4] *(Rappel : vérifier les consignes sur les cartouches d'identification en en-tête de chaque fichier `.java`)*[cite: 1].
* **Partie 1 (Modélisation & méthodes de base) :** 17 décembre 2026[cite: 1]
* **Version finale & Rapport :** 18 janvier 2027[cite: 1]
* **Soutenance orale :** 19 janvier 2027[cite: 1]

test
