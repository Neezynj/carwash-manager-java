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

public class Etablissement {

    // ---- Clients ----
    public static final int NB_MAX_CLIENTS = 100;     // capacité par défaut du tableau de clients

    private String nom;
    private int nbClients;              // nombre de clients enregistrés
    private Client[] clients;           // clients triés par ordre lexicographique
    private int dernierNumero;          // dernier numéro de client attribué (numérotation continue)

    /**
     * Crée un établissement avec la capacité de clients par défaut.
     */
    public Etablissement(String nom) {
        this(nom, NB_MAX_CLIENTS);
    }

    /**
     * Crée un établissement pouvant enregistrer au plus capaciteClients clients.
     */
    public Etablissement(String nom, int capaciteClients) {
        this.nom = nom;
        this.clients = new Client[capaciteClients];
        this.nbClients = 0;
        this.dernierNumero = 0;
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
     * @return le client trouvé, ou null s'il n'y en a pas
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
     * @return le client ajouté (ou le client déjà enregistré avec ce nom et
     *         ce téléphone), null si le tableau des clients est plein
     */
    public Client ajouter(String nom, String telephone) {
        return ajouterClient(nom, telephone, null);
    }

    /**
     * Ajoute un client à partir de son nom, de son numéro de téléphone et de
     * son adresse électronique.
     *
     * @return le client ajouté (ou le client déjà enregistré avec ce nom et
     *         ce téléphone), null si le tableau des clients est plein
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
        return sb.toString();
    }

    /**
     * Affiche l'établissement (clients et planning).
     */
    public void afficher() {
        System.out.print(this);
    }
}
