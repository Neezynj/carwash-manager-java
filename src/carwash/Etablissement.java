/*
 * Projet  : Station de lavage (carwash-manager-java) - Partie 1
 * Membres : Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY
 * Groupe  : ING1 APP BDML2 - EFREI Paris - 2026/2027
 * Fichier : Etablissement.java
 * Rôle    : Établissement de lavage : nom, clients (tableau 1D trié par
 *           ordre lexicographique) et planning des rendez-vous des 7 jours
 *           suivants (tableau 2D : une ligne par créneau, une colonne par jour).
 * Date    : 17/12/2026
 */
package carwash;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Locale;

import static java.time.temporal.ChronoUnit.DAYS;
import static java.time.temporal.ChronoUnit.MINUTES;

public class Etablissement {

    // ---- Clients ----
    public static final int NB_MAX_CLIENTS = 100;     // capacité par défaut du tableau de clients

    // ---- Planning ----
    public static final int NB_JOURS = 7;                                   // planning des 7 jours suivants
    public static final LocalTime HEURE_OUVERTURE = LocalTime.of(10, 0);
    public static final LocalTime HEURE_FERMETURE = LocalTime.of(18, 0);
    public static final int DUREE_CRENEAU = 30;                             // en minutes
    public static final int NB_CRENEAUX =
            (int) (HEURE_OUVERTURE.until(HEURE_FERMETURE, MINUTES) / DUREE_CRENEAU);   // 16 créneaux
    public static final DayOfWeek JOUR_FERMETURE = DayOfWeek.MONDAY;

    private static final DateTimeFormatter FORMAT_JOUR =
            DateTimeFormatter.ofPattern("EEEE dd/MM/yyyy", Locale.FRENCH);
    private static final DateTimeFormatter FORMAT_JOUR_COURT =
            DateTimeFormatter.ofPattern("EEE dd/MM", Locale.FRENCH);

    private String nom;
    private int nbClients;              // nombre de clients enregistrés
    private Client[] clients;           // clients triés par ordre lexicographique
    private int dernierNumero;          // dernier numéro de client attribué (numérotation continue)
    private LocalDate premierJour;      // premier jour du planning (colonne 0)
    private RendezVous[][] planning;    // planning[créneau][jour], null si le créneau est libre

    /**
     * Crée un établissement avec la capacité de clients par défaut.
     */
    public Etablissement(String nom) {
        this(nom, NB_MAX_CLIENTS);
    }

    /**
     * Crée un établissement pouvant enregistrer au plus capaciteClients
     * clients ; le planning couvre les 7 jours qui suivent aujourd'hui.
     */
    public Etablissement(String nom, int capaciteClients) {
        this(nom, capaciteClients, LocalDate.now().plusDays(1));
    }

    /**
     * Crée un établissement dont le planning commence au jour donné.
     */
    public Etablissement(String nom, int capaciteClients, LocalDate premierJour) {
        this.nom = nom;
        this.clients = new Client[capaciteClients];
        this.nbClients = 0;
        this.dernierNumero = 0;
        this.premierJour = premierJour;
        this.planning = new RendezVous[NB_CRENEAUX][NB_JOURS];
    }

    // =====================================================================
    //  Accesseurs
    // =====================================================================

    public String getNom() {
        return this.nom;
    }

    public int getNbClients() {
        return this.nbClients;
    }

    public int getCapaciteClients() {
        return this.clients.length;
    }

    /**
     * Retourne le i-ème client (ordre lexicographique), ou null si l'indice
     * ne correspond à aucun client.
     */
    public Client getClient(int i) {
        return (i >= 0 && i < this.nbClients) ? this.clients[i] : null;
    }

    public boolean estComplet() {
        return this.nbClients == this.clients.length;
    }

    // =====================================================================
    //  Gestion des clients
    // =====================================================================

    /**
     * Recherche le client correspondant au nom et au numéro de téléphone
     * donnés (nom comparé sans tenir compte des majuscules).
     *
     * Retourne le client trouvé, ou null s'il n'y en a pas
     */
    public Client rechercher(String nom, String telephone) {
        for (int i = 0; i < this.nbClients; i++) {
            if (this.clients[i].correspond(nom, telephone)) {
                return this.clients[i];
            }
        }
        return null;
    }

    /**
     * Ajoute un client à partir de son nom et de son numéro de téléphone.
     *
     * Retourne le client ajouté (ou le client déjà enregistré avec ce nom et
     *          ce téléphone), null si le tableau des clients est plein
     */
    public Client ajouter(String nom, String telephone) {
        return ajouterClient(nom, telephone, null);
    }

    /**
     * Ajoute un client à partir de son nom, de son numéro de téléphone et de
     * son adresse électronique.
     *
     * Retourne le client ajouté (ou le client déjà enregistré avec ce nom et
     *          ce téléphone), null si le tableau des clients est plein
     */
    public Client ajouter(String nom, String telephone, String email) {
        return ajouterClient(nom, telephone, email);
    }

    /**
     * Traitement commun aux deux méthodes ajouter : numérotation automatique
     * continue puis insertion à sa place dans le tableau trié.
     */
    private Client ajouterClient(String nom, String telephone, String email) {
        Client existant = rechercher(nom, telephone);
        if (existant != null) {
            return existant;                // pas de doublon
        }
        if (estComplet()) {
            return null;
        }
        this.dernierNumero++;
        Client nouveau;
        if (email == null) {
            nouveau = new Client(this.dernierNumero, nom, telephone);
        } else {
            nouveau = new Client(this.dernierNumero, nom, telephone, email);
        }
        inserer(nouveau);
        return nouveau;
    }

    /**
     * Insère un client dans le tableau en conservant l'ordre lexicographique :
     * les clients qui doivent être placés après lui sont décalés d'une case.
     */
    private void inserer(Client c) {
        int i = this.nbClients;
        while (i > 0 && this.clients[i - 1].placerApres(c)) {
            this.clients[i] = this.clients[i - 1];
            i--;
        }
        this.clients[i] = c;
        this.nbClients++;
    }

    // =====================================================================
    //  Planning : jours, heures et créneaux
    // =====================================================================

    public LocalDate getPremierJour() {
        return this.premierJour;
    }

    public LocalDate getDernierJour() {
        return this.premierJour.plusDays(NB_JOURS - 1);
    }

    /**
     * Date correspondant à la colonne j du planning.
     */
    public LocalDate getJour(int j) {
        return this.premierJour.plusDays(j);
    }

    /**
     * Heure de début correspondant à la ligne i du planning.
     */
    public LocalTime getHeure(int i) {
        return HEURE_OUVERTURE.plusMinutes((long) i * DUREE_CRENEAU);
    }

    /**
     * Colonne du planning correspondant à un jour, -1 s'il n'en fait pas partie.
     */
    private int indiceJour(LocalDate jour) {
        if (jour == null) {
            return -1;
        }
        long ecart = this.premierJour.until(jour, DAYS);
        return (ecart >= 0 && ecart < NB_JOURS) ? (int) ecart : -1;
    }

    /**
     * Ligne du planning correspondant à une heure de début de créneau, -1 si
     * l'heure ne correspond à aucun créneau (hors horaires ou non alignée sur
     * une demi-heure).
     */
    private int indiceCreneau(LocalTime heure) {
        if (heure == null || heure.getSecond() != 0 || heure.getNano() != 0) {
            return -1;
        }
        long minutes = HEURE_OUVERTURE.until(heure, MINUTES);
        if (minutes < 0 || minutes % DUREE_CRENEAU != 0) {
            return -1;
        }
        int i = (int) (minutes / DUREE_CRENEAU);
        return (i < NB_CRENEAUX) ? i : -1;
    }

    /**
     * Indique si le jour fait partie des 7 jours du planning.
     */
    public boolean dansPlanning(LocalDate jour) {
        return indiceJour(jour) >= 0;
    }

    /**
     * Indique si l'établissement est ouvert ce jour-là (fermé le lundi,
     * ouvert les jours fériés).
     */
    public boolean estOuvert(LocalDate jour) {
        return jour != null && jour.getDayOfWeek() != JOUR_FERMETURE;
    }

    /**
     * Indique si un créneau (date et heure) est libre et réservable.
     */
    public boolean estDisponible(LocalDateTime creneau) {
        if (creneau == null) {
            return false;
        }
        int j = indiceJour(creneau.toLocalDate());
        int i = indiceCreneau(creneau.toLocalTime());
        return j >= 0 && i >= 0 && estOuvert(creneau.toLocalDate()) && this.planning[i][j] == null;
    }

    /**
     * Rendez-vous pris sur un créneau, null si le créneau est libre ou invalide.
     */
    public RendezVous getRendezVous(LocalDateTime creneau) {
        if (creneau == null) {
            return null;
        }
        int j = indiceJour(creneau.toLocalDate());
        int i = indiceCreneau(creneau.toLocalTime());
        return (i >= 0 && j >= 0) ? this.planning[i][j] : null;
    }

    /**
     * Nombre de rendez-vous enregistrés dans le planning.
     */
    public int getNbRendezVous() {
        int nb = 0;
        for (int i = 0; i < NB_CRENEAUX; i++) {
            for (int j = 0; j < NB_JOURS; j++) {
                if (this.planning[i][j] != null) {
                    nb++;
                }
            }
        }
        return nb;
    }

    /**
     * Heures encore disponibles pour un jour donné (tableau vide si le jour
     * est hors planning, un lundi ou complet).
     */
    public LocalTime[] heuresDisponibles(LocalDate jour) {
        LocalTime[] heures = new LocalTime[NB_CRENEAUX];
        int nb = 0;
        int j = indiceJour(jour);
        if (j >= 0 && estOuvert(jour)) {
            for (int i = 0; i < NB_CRENEAUX; i++) {
                if (this.planning[i][j] == null) {
                    heures[nb] = getHeure(i);
                    nb++;
                }
            }
        }
        return Arrays.copyOf(heures, nb);
    }

    /**
     * Jours du planning où le créneau de l'heure donnée est encore libre
     * (tableau vide si l'heure ne correspond à aucun créneau).
     */
    public LocalDate[] joursDisponibles(LocalTime heure) {
        LocalDate[] jours = new LocalDate[NB_JOURS];
        int nb = 0;
        int i = indiceCreneau(heure);
        if (i >= 0) {
            for (int j = 0; j < NB_JOURS; j++) {
                if (estOuvert(getJour(j)) && this.planning[i][j] == null) {
                    jours[nb] = getJour(j);
                    nb++;
                }
            }
        }
        return Arrays.copyOf(jours, nb);
    }

    // =====================================================================
    //  Recherche d'un créneau (affichage + choix de l'utilisateur)
    // =====================================================================

    /**
     * Recherche un créneau pour un jour donné : affiche les heures
     * disponibles, fait choisir l'une d'elles et retourne le créneau.
     *
     * Retourne le créneau choisi, ou null si aucun n'est disponible ou si
     *          l'utilisateur annule
     */
    public LocalDateTime rechercher(LocalDate jour) {
        LocalTime[] heures = heuresDisponibles(jour);       // traitement
        afficherHeuresDisponibles(jour, heures);            // affichage
        if (heures.length == 0) {
            return null;
        }
        int choix = Saisie.lireEntier("Votre choix (1-" + heures.length + ", 0 pour annuler) : ",
                0, heures.length);                          // saisie
        return (choix == 0) ? null : LocalDateTime.of(jour, heures[choix - 1]);
    }

    /**
     * Recherche un créneau pour une heure donnée : affiche les jours
     * disponibles, fait choisir l'un d'eux et retourne le créneau.
     *
     * Retourne le créneau choisi, ou null si aucun n'est disponible ou si
     *          l'utilisateur annule
     */
    public LocalDateTime rechercher(LocalTime heure) {
        LocalDate[] jours = joursDisponibles(heure);        // traitement
        afficherJoursDisponibles(heure, jours);             // affichage
        if (jours.length == 0) {
            return null;
        }
        int choix = Saisie.lireEntier("Votre choix (1-" + jours.length + ", 0 pour annuler) : ",
                0, jours.length);                           // saisie
        return (choix == 0) ? null : LocalDateTime.of(jours[choix - 1], heure);
    }

    /**
     * Affiche la liste numérotée des heures disponibles pour un jour.
     */
    public void afficherHeuresDisponibles(LocalDate jour, LocalTime[] heures) {
        if (!dansPlanning(jour)) {
            System.out.println("Le " + jour + " ne fait pas partie du planning ("
                    + this.premierJour.format(FORMAT_JOUR) + " -> " + getDernierJour().format(FORMAT_JOUR) + ").");
        } else if (!estOuvert(jour)) {
            System.out.println("L'établissement est fermé le " + jour.format(FORMAT_JOUR) + ".");
        } else if (heures.length == 0) {
            System.out.println("Aucun créneau disponible le " + jour.format(FORMAT_JOUR) + ".");
        } else {
            System.out.println("Heures disponibles le " + jour.format(FORMAT_JOUR) + " :");
            for (int k = 0; k < heures.length; k++) {
                System.out.println("  " + (k + 1) + ") " + heures[k]);
            }
        }
    }

    /**
     * Affiche la liste numérotée des jours disponibles pour une heure.
     */
    public void afficherJoursDisponibles(LocalTime heure, LocalDate[] jours) {
        if (indiceCreneau(heure) < 0) {
            System.out.println(heure + " ne correspond à aucun créneau (de " + HEURE_OUVERTURE + " à "
                    + getHeure(NB_CRENEAUX - 1) + ", toutes les " + DUREE_CRENEAU + " minutes).");
        } else if (jours.length == 0) {
            System.out.println("Aucun jour disponible à " + heure + " dans les 7 jours suivants.");
        } else {
            System.out.println("Jours disponibles à " + heure + " :");
            for (int k = 0; k < jours.length; k++) {
                System.out.println("  " + (k + 1) + ") " + jours[k].format(FORMAT_JOUR));
            }
        }
    }

    // =====================================================================
    //  Gestion des rendez-vous
    // =====================================================================

    /**
     * Ajoute un rendez-vous pour une prestation express.
     *
     * Retourne le rendez-vous ajouté, ou null si le client n'est pas un client
     *          de l'établissement, si le créneau n'est pas disponible ou si la
     *          catégorie est invalide
     */
    public RendezVous ajouter(Client client, LocalDateTime creneau, char categorie, boolean interieur) {
        if (!Prestation.categorieValide(categorie)) {
            return null;
        }
        return ajouterRendezVous(client, creneau, new PrestationExpress(categorie, interieur));
    }

    /**
     * Ajoute un rendez-vous pour une prestation véhicule sale.
     *
     * Retourne le rendez-vous ajouté, ou null (cf. méthode précédente)
     */
    public RendezVous ajouter(Client client, LocalDateTime creneau, char categorie) {
        if (!Prestation.categorieValide(categorie)) {
            return null;
        }
        return ajouterRendezVous(client, creneau, new PrestationSale(categorie));
    }

    /**
     * Ajoute un rendez-vous pour une prestation véhicule très sale.
     *
     * Retourne le rendez-vous ajouté, ou null (cf. méthodes précédentes, ou
     *          type de salissure invalide)
     */
    public RendezVous ajouter(Client client, LocalDateTime creneau, char categorie, int typeSalissure) {
        if (!Prestation.categorieValide(categorie) || !PrestationTresSale.salissureValide(typeSalissure)) {
            return null;
        }
        return ajouterRendezVous(client, creneau, new PrestationTresSale(categorie, typeSalissure));
    }

    /**
     * Traitement commun aux trois méthodes ajouter de rendez-vous : vérifie
     * le client et le créneau, puis place le rendez-vous dans le planning.
     */
    private RendezVous ajouterRendezVous(Client client, LocalDateTime creneau, Prestation prestation) {
        if (client == null || rechercher(client.getNom(), client.getTelephone()) != client
                || !estDisponible(creneau)) {
            return null;
        }
        RendezVous rdv = new RendezVous(client, prestation);
        int i = indiceCreneau(creneau.toLocalTime());
        int j = indiceJour(creneau.toLocalDate());
        this.planning[i][j] = rdv;
        return rdv;
    }

    // =====================================================================
    //  Affichage
    // =====================================================================

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== Établissement : ").append(this.nom).append(" =====\n");
        sb.append("Clients (").append(this.nbClients).append(" / ").append(this.clients.length).append(") :\n");
        if (this.nbClients == 0) {
            sb.append("  aucun client\n");
        }
        for (int i = 0; i < this.nbClients; i++) {
            sb.append("  ").append(this.clients[i]).append('\n');
        }
        sb.append(planningEnTexte());
        sb.append("Rendez-vous (").append(getNbRendezVous()).append(") :\n");
        for (int j = 0; j < NB_JOURS; j++) {
            for (int i = 0; i < NB_CRENEAUX; i++) {
                if (this.planning[i][j] != null) {
                    sb.append("  ").append(getJour(j).format(FORMAT_JOUR)).append(" à ").append(getHeure(i))
                            .append(" - ").append(this.planning[i][j]).append('\n');
                }
            }
        }
        return sb.toString();
    }

    /**
     * Planning sous forme de grille : une ligne par créneau, une colonne par
     * jour. "." = libre, numéro = client ayant rendez-vous, "fermé" = lundi.
     */
    public String planningEnTexte() {
        StringBuilder sb = new StringBuilder();
        sb.append("Planning du ").append(this.premierJour.format(FORMAT_JOUR)).append(" au ")
                .append(getDernierJour().format(FORMAT_JOUR)).append(" :\n");
        sb.append(String.format("%-7s", "Heure"));
        for (int j = 0; j < NB_JOURS; j++) {
            sb.append(String.format("%-11s", getJour(j).format(FORMAT_JOUR_COURT)));
        }
        sb.append('\n');
        for (int i = 0; i < NB_CRENEAUX; i++) {
            sb.append(String.format("%-7s", getHeure(i)));
            for (int j = 0; j < NB_JOURS; j++) {
                String cellule;
                if (!estOuvert(getJour(j))) {
                    cellule = "fermé";
                } else if (this.planning[i][j] == null) {
                    cellule = ".";
                } else {
                    cellule = "n°" + this.planning[i][j].getClient().getNumero();
                }
                sb.append(String.format("%-11s", cellule));
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    /**
     * Affiche l'établissement (clients et planning).
     */
    public void afficher() {
        System.out.print(this);
    }
}
