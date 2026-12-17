# Station de Lavage — Gestionnaire Console (Java POO)

Application console développée en Java dans le cadre du module **Conception et Programmation Objet** (EFREI Paris - Année 2026/2027). Elle permet de piloter l'activité quotidienne d'une station de nettoyage manuel de véhicules.

## Fonctionnalités principales

* **Gestion de la clientèle :** ajout (avec numérotation automatique continue), recherche et tri lexicographique des clients.
* **Catalogue de prestations & tarification :** calcul dynamique des tarifs selon la catégorie du véhicule (`A` : citadine, `B` : berline, `C` : monospace/4x4), le niveau de prestation (*Express*, *Sale*, *Très Sale*) et le type de salissure.
* **Planification des rendez-vous :** gestion d'un planning glissant sur 7 jours (hors lundi, de 10h00 à 18h00 par créneaux de 30 minutes) et recherche de disponibilités par jour ou par horaire.
* **Persistance des données :** sauvegarde et chargement automatique des clients et des rendez-vous via des fichiers texte formatés (`FileWriter`, `BufferedReader`).

## Architecture du projet

* `Client` : modélisation des fiches clients et comparaison lexicographique (`placerApres`).
* `Prestation` (et sous-classes `PrestationExpress`, `PrestationSale`, `PrestationTresSale`) : hiérarchie métier et calcul des coûts par phase (prélavage, lavage, séchage, intérieur).
* `RendezVous` : association entre un client, une prestation et son tarif.
* `Etablissement` : gestion centralisée des tableaux de clients/rendez-vous, planification et entrées/sorties fichiers.

## Prérequis & Exécution

* **Environnement :** Java JDK 17+ / Apache NetBeans IDE
* **Lancement :**
  1. Cloner le dépôt : `git clone https://github.com/<votre-user>/carwash-manager-java.git`
  2. Ouvrir le projet dans NetBeans.
  3. Exécuter la classe principale contenant le menu console.

## Équipe & Jalons

* **Membres :** Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY *(Rappel : vérifier les consignes sur les cartouches d'identification en en-tête de chaque fichier `.java`)*.
* **Partie 1 (Modélisation & méthodes de base) :** 17 décembre 2026
* **Version finale & Rapport :** 18 janvier 2027
* **Soutenance orale :** 19 janvier 2027
