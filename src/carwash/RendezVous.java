/*
 * Projet  : Station de lavage (carwash-manager-java) - Partie 1
 * Membres : Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY
 * Groupe  : ING1 APP BDML2 - EFREI Paris - 2026/2027
 * Fichier : RendezVous.java
 * Rôle    : Rendez-vous d'un client : le client concerné, la prestation
 *           choisie et son prix.
 * Date    : 17/12/2026
 */
package carwash;

public class RendezVous {

    private Client client;
    private Prestation prestation;
    private double prix;

    /**
     * Crée un rendez-vous ; le prix est calculé à partir de la prestation.
     */
    public RendezVous(Client client, Prestation prestation) {
        this(client, prestation, prestation.nettoyage());
    }

    /**
     * Crée un rendez-vous avec un prix déjà connu (utile, par exemple, pour
     * recharger un rendez-vous enregistré).
     */
    public RendezVous(Client client, Prestation prestation, double prix) {
        this.client = client;
        this.prestation = prestation;
        this.prix = prix;
    }

    public Client getClient() {
        return this.client;
    }

    public Prestation getPrestation() {
        return this.prestation;
    }

    public double getPrix() {
        return this.prix;
    }

    @Override
    public String toString() {
        return "Rendez-vous de " + this.client.getNom() + " (client n°" + this.client.getNumero() + ") : "
                + this.prestation.getType() + ", catégorie " + this.prestation.getCategorie()
                + String.format(" - prix : %.2f €", this.prix);
    }
}
