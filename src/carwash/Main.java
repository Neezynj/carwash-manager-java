/*
 * Projet  : Station de lavage (carwash-manager-java) - Partie 1
 * Membres : Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY
 * Groupe  : ING1 APP BDML2 - EFREI Paris - 2026/2027
 * Fichier : Main.java
 * Rôle    : Programme principal : jeu d'essais de la partie 1. Chaque classe
 *           est instanciée et chaque méthode est testée ; les résultats
 *           attendus sont vérifiés automatiquement ([OK] / [ECHEC]).
 * Date    : 17/12/2026
 */
package carwash;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Main {

    private static int nbTests = 0;
    private static int nbEchecs = 0;

    public static void main(String[] args) {
        System.out.println("##### STATION DE LAVAGE - JEU D'ESSAIS DE LA PARTIE 1 #####");

        testerClient();
        testerPrestations();
        testerRendezVous();
        Etablissement station = testerGestionClients();
        testerPlanning(station);

        titre("Bilan des tests automatiques");
        System.out.println((nbTests - nbEchecs) + " / " + nbTests + " tests réussis.");

        testerRechercheCreneaux(station);

        titre("État final de l'établissement");
        station.afficher();
    }

    // =====================================================================
    //  1.(a) Classe Client
    // =====================================================================
    private static void testerClient() {
        titre("1.(a) Classe Client : constructeurs, toString, placerApres");

        Client c1 = new Client(1, "dupont", "0699999999");
        Client c2 = new Client(2, "martin", "0188888888", "martin@mail.fr");
        Client c3 = new Client(3, "Dupont", "0611111111");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        verifier("constructeur sans email : pas d'email", !c1.aUnEmail());
        verifier("constructeur avec email : email renseigné", "martin@mail.fr".equals(c2.getEmail()));
        verifier("martin placé après dupont", c2.placerApres(c1));
        verifier("dupont non placé après martin", !c1.placerApres(c2));
        verifier("même nom (majuscule ignorée) : départage par téléphone", c1.placerApres(c3));
        verifier("un client n'est pas placé après lui-même", !c1.placerApres(c1));
    }

    // =====================================================================
    //  1.(b) et 4.(a) Hiérarchie de prestations et calcul des prix
    // =====================================================================
    private static void testerPrestations() {
        titre("1.(b) / 4.(a) Prestations : lavage, sechage, prelavage, nettoyage");

        char[] categories = {'A', 'B', 'C'};
        for (char cat : categories) {
            Prestation[] prestations = {
                new PrestationExpress(cat, false),
                new PrestationExpress(cat, true),
                new PrestationSale(cat),
                new PrestationTresSale(cat, 1),
                new PrestationTresSale(cat, 3)
            };
            System.out.println("--- Catégorie " + cat + " (" + Prestation.libelleCategorie(cat) + ") ---");
            for (Prestation p : prestations) {     // variable générique : liaison dynamique
                System.out.println(p);
                System.out.println("    détail : " + p.detailPrix());
            }
        }

        // Prix par phase (grille tarifaire du sujet)
        verifier("lavage A = 20 €", egal(new PrestationSale('A').lavage(), 20.0));
        verifier("lavage B = 30 € (+50 %)", egal(new PrestationSale('B').lavage(), 30.0));
        verifier("lavage C = 35 € (+75 %)", egal(new PrestationSale('C').lavage(), 35.0));
        verifier("séchage A = 10 €", egal(new PrestationSale('A').sechage(), 10.0));
        verifier("séchage B = 10,50 € (+5 %)", egal(new PrestationSale('B').sechage(), 10.5));
        verifier("séchage C = 11 € (+10 %)", egal(new PrestationSale('C').sechage(), 11.0));
        verifier("prélavage A = 5 €", egal(new PrestationSale('A').prelavage(), 5.0));
        verifier("prélavage B = 7,50 € (+50 %)", egal(new PrestationSale('B').prelavage(), 7.5));
        verifier("prélavage C = 8,75 € (+75 %)", egal(new PrestationSale('C').prelavage(), 8.75));
        verifier("pas de prélavage en express", egal(new PrestationExpress('A', true).prelavage(), 0.0));
        verifier("intérieur B = 30 €", egal(new PrestationSale('B').interieur(), 30.0));
        verifier("intérieur C = 40 €", egal(new PrestationSale('C').interieur(), 40.0));
        verifier("express sans intérieur : intérieur non facturé",
                egal(new PrestationExpress('C', false).interieur(), 0.0));

        // Prix totaux (exemples du sujet : A express + intérieur = 60, B sale = 78, A très sale type 3 = 75)
        verifier("express A + intérieur = 60 €", egal(new PrestationExpress('A', true).nettoyage(), 60.0));
        verifier("express A sans intérieur = 30 €", egal(new PrestationExpress('A', false).nettoyage(), 30.0));
        verifier("sale B = 78 €", egal(new PrestationSale('B').nettoyage(), 78.0));
        verifier("sale C = 94,75 €", egal(new PrestationSale('C').nettoyage(), 94.75));
        verifier("très sale A, transpiration (surcoût 5 €) = 75 €",
                egal(new PrestationTresSale('A', 3).nettoyage(), 75.0));
        verifier("très sale C, graisse (surcoût 6 €) = 106,75 €",
                egal(new PrestationTresSale('C', 4).nettoyage(), 106.75));
        verifier("catégorie en minuscule acceptée", new PrestationSale('b').getCategorie() == 'B');

        // Valeurs invalides
        boolean exception = false;
        try {
            new PrestationSale('D');
        } catch (IllegalArgumentException e) {
            exception = true;
            System.out.println("Catégorie 'D' refusée : " + e.getMessage());
        }
        verifier("catégorie D refusée", exception);
        exception = false;
        try {
            new PrestationTresSale('A', 9);
        } catch (IllegalArgumentException e) {
            exception = true;
            System.out.println("Salissure 9 refusée : " + e.getMessage());
        }
        verifier("type de salissure 9 refusé", exception);
    }

    // =====================================================================
    //  1.(c) Classe RendezVous
    // =====================================================================
    private static void testerRendezVous() {
        titre("1.(c) Classe RendezVous");

        Client client = new Client(7, "martin", "0188888888");
        RendezVous rdv = new RendezVous(client, new PrestationTresSale('B', 2));
        System.out.println(rdv);
        System.out.println("    prestation : " + rdv.getPrestation());
        verifier("le prix du rendez-vous est celui de la prestation",
                egal(rdv.getPrix(), rdv.getPrestation().nettoyage()));
    }

    // =====================================================================
    //  2. et 3. Classe Etablissement : gestion des clients
    // =====================================================================
    private static Etablissement testerGestionClients() {
        titre("2. / 3. Etablissement : constructeur, affichage, gestion des clients");

        Etablissement station = new Etablissement("Station Lavage EFREI", 10);
        station.afficher();

        Client petit = station.ajouter("petit", "0677777777", "george.petit@free.fr");
        Client dupont = station.ajouter("dupont", "0699999999");
        Client martin = station.ajouter("martin", "0188888888");
        Client bernard = station.ajouter("Bernard", "0655555555", "bernard@efrei.net");
        Client dupont2 = station.ajouter("Dupont", "0611111111");
        System.out.println();
        station.afficher();

        verifier("5 clients enregistrés", station.getNbClients() == 5);
        verifier("numérotation automatique continue (1 à 5)",
                petit.getNumero() == 1 && dupont.getNumero() == 2 && martin.getNumero() == 3
                && bernard.getNumero() == 4 && dupont2.getNumero() == 5);
        verifier("tableau trié : Bernard en 1er", station.getClient(0) == bernard);
        verifier("tableau trié : Dupont 0611... avant dupont 0699...",
                station.getClient(1) == dupont2 && station.getClient(2) == dupont);
        verifier("tableau trié : petit en dernier", station.getClient(4) == petit);
        verifier("ajouter (nom, téléphone, email) conserve l'email",
                "george.petit@free.fr".equals(petit.getEmail()));

        verifier("rechercher(\"martin\", \"0188888888\") trouve martin",
                station.rechercher("martin", "0188888888") == martin);
        verifier("rechercher sans tenir compte des majuscules",
                station.rechercher("MARTIN", "0188888888") == martin);
        verifier("rechercher un téléphone inconnu retourne null",
                station.rechercher("martin", "0000000000") == null);
        verifier("rechercher un nom inconnu retourne null",
                station.rechercher("durand", "0188888888") == null);
        verifier("pas de doublon : ajouter un client existant le retourne",
                station.ajouter("dupont", "0699999999") == dupont && station.getNbClients() == 5);

        // Capacité limitée du tableau de clients
        Etablissement petiteStation = new Etablissement("Mini station", 2);
        petiteStation.ajouter("zoe", "0600000001");
        petiteStation.ajouter("adam", "0600000002");
        verifier("tableau plein : ajouter retourne null", petiteStation.ajouter("leo", "0600000003") == null);
        verifier("tableau plein : tri conservé (adam n°2 avant zoe n°1)",
                petiteStation.getClient(0).getNumero() == 2 && petiteStation.getClient(1).getNumero() == 1);
        return station;
    }

    // =====================================================================
    //  4.(c) Etablissement : ajout de rendez-vous dans le planning
    // =====================================================================
    private static void testerPlanning(Etablissement station) {
        titre("4.(c) Etablissement : ajout des rendez-vous (express, sale, très sale)");

        LocalDate jourOuvert = premierJourOuvert(station);
        LocalDate lundi = premierLundi(station);
        Client dupont = station.rechercher("dupont", "0699999999");
        Client martin = station.rechercher("martin", "0188888888");
        Client petit = station.rechercher("petit", "0677777777");

        LocalDateTime creneau1 = LocalDateTime.of(jourOuvert, LocalTime.of(10, 0));
        LocalDateTime creneau2 = LocalDateTime.of(jourOuvert, LocalTime.of(10, 30));
        LocalDate jourSuivant = jourOuvert.plusDays(1);
        if (!station.estOuvert(jourSuivant)) {
            jourSuivant = jourSuivant.plusDays(1);
        }
        LocalDateTime creneau3 = LocalDateTime.of(jourSuivant, LocalTime.of(17, 30));

        RendezVous rdv1 = station.ajouter(dupont, creneau1, 'A', true);        // express
        RendezVous rdv2 = station.ajouter(martin, creneau2, 'B');              // sale
        RendezVous rdv3 = station.ajouter(petit, creneau3, 'A', 3);            // très sale
        System.out.println(rdv1);
        System.out.println(rdv2);
        System.out.println(rdv3);

        verifier("rendez-vous express ajouté (60 €)", rdv1 != null && egal(rdv1.getPrix(), 60.0)
                && rdv1.getPrestation() instanceof PrestationExpress);
        verifier("rendez-vous véhicule sale ajouté (78 €)", rdv2 != null && egal(rdv2.getPrix(), 78.0)
                && rdv2.getPrestation() instanceof PrestationSale);
        verifier("rendez-vous véhicule très sale ajouté (75 €)", rdv3 != null && egal(rdv3.getPrix(), 75.0)
                && rdv3.getPrestation() instanceof PrestationTresSale);
        verifier("rendez-vous rangés dans le planning", station.getRendezVous(creneau1) == rdv1
                && station.getRendezVous(creneau3) == rdv3 && station.getNbRendezVous() == 3);

        verifier("créneau déjà pris refusé", station.ajouter(martin, creneau1, 'C') == null);
        verifier("lundi refusé (fermé)",
                station.ajouter(martin, LocalDateTime.of(lundi, LocalTime.of(11, 0)), 'C') == null);
        verifier("18h00 refusé (fermeture)",
                station.ajouter(martin, LocalDateTime.of(jourOuvert, LocalTime.of(18, 0)), 'C') == null);
        verifier("9h30 refusé (avant l'ouverture)",
                station.ajouter(martin, LocalDateTime.of(jourOuvert, LocalTime.of(9, 30)), 'C') == null);
        verifier("10h15 refusé (pas un début de créneau)",
                station.ajouter(martin, LocalDateTime.of(jourOuvert, LocalTime.of(10, 15)), 'C') == null);
        verifier("aujourd'hui refusé (hors des 7 jours suivants)",
                station.ajouter(martin, LocalDateTime.of(station.getPremierJour().minusDays(1),
                        LocalTime.of(11, 0)), 'C') == null);
        verifier("J+8 refusé (hors des 7 jours suivants)",
                station.ajouter(martin, LocalDateTime.of(station.getDernierJour().plusDays(1),
                        LocalTime.of(11, 0)), 'C') == null);
        verifier("catégorie invalide refusée",
                station.ajouter(martin, LocalDateTime.of(jourOuvert, LocalTime.of(12, 0)), 'Z') == null);
        verifier("type de salissure invalide refusé",
                station.ajouter(martin, LocalDateTime.of(jourOuvert, LocalTime.of(12, 0)), 'A', 7) == null);
        verifier("client inconnu de l'établissement refusé",
                station.ajouter(new Client(99, "inconnu", "0600000000"),
                        LocalDateTime.of(jourOuvert, LocalTime.of(12, 0)), 'A') == null);

        // Traitements utilisés par les méthodes rechercher (sans saisie)
        verifier("16 créneaux par jour (10h00 -> 17h30)", Etablissement.NB_CRENEAUX == 16);
        verifier("aucune heure disponible un lundi", station.heuresDisponibles(lundi).length == 0);
        verifier("14 heures disponibles le jour où 2 créneaux sont pris",
                station.heuresDisponibles(jourOuvert).length == 14);
        verifier("6 jours ouverts disponibles à 14h00", station.joursDisponibles(LocalTime.of(14, 0)).length == 6);
        verifier("5 jours disponibles à 10h00 (un créneau pris)",
                station.joursDisponibles(LocalTime.of(10, 0)).length == 5);
        verifier("aucun jour pour 19h00", station.joursDisponibles(LocalTime.of(19, 0)).length == 0);

        System.out.println();
        station.afficher();
    }

    // =====================================================================
    //  4.(b) Recherche interactive d'un créneau puis prise de rendez-vous
    // =====================================================================
    private static void testerRechercheCreneaux(Etablissement station) {
        titre("4.(b) Recherche d'un créneau pour un jour donné (saisie)");
        LocalDate jourOuvert = premierJourOuvert(station);
        Client bernard = station.rechercher("Bernard", "0655555555");

        LocalDateTime creneau = station.rechercher(jourOuvert);
        System.out.println("Créneau retourné : " + creneau);
        if (creneau != null) {
            System.out.println("Ajout : " + station.ajouter(bernard, creneau, 'C', false));
        }

        titre("4.(b) Recherche d'un créneau pour une heure donnée (saisie)");
        creneau = station.rechercher(LocalTime.of(14, 0));
        System.out.println("Créneau retourné : " + creneau);
        if (creneau != null) {
            System.out.println("Ajout : " + station.ajouter(bernard, creneau, 'B', 4));
        }

        titre("4.(b) Cas sans créneau : lundi et heure hors horaires");
        System.out.println("Créneau retourné : " + station.rechercher(premierLundi(station)));
        System.out.println("Créneau retourné : " + station.rechercher(LocalTime.of(8, 0)));
    }

    // =====================================================================
    //  Outils du jeu d'essais
    // =====================================================================

    /**
     * Premier jour du planning où l'établissement est ouvert.
     */
    private static LocalDate premierJourOuvert(Etablissement station) {
        LocalDate jour = station.getPremierJour();
        while (!station.estOuvert(jour)) {
            jour = jour.plusDays(1);
        }
        return jour;
    }

    /**
     * Lundi compris dans les 7 jours du planning (il y en a toujours un).
     */
    private static LocalDate premierLundi(Etablissement station) {
        LocalDate jour = station.getPremierJour();
        while (station.estOuvert(jour)) {
            jour = jour.plusDays(1);
        }
        return jour;
    }

    private static boolean egal(double a, double b) {
        return Math.abs(a - b) < 0.001;
    }

    private static void verifier(String description, boolean resultat) {
        nbTests++;
        if (!resultat) {
            nbEchecs++;
        }
        System.out.println((resultat ? "[OK]    " : "[ECHEC] ") + description);
    }

    private static void titre(String texte) {
        System.out.println();
        System.out.println("=== " + texte + " ===");
    }
}
