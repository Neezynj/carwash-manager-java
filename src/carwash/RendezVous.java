/*
 * Noms : Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY
 * Groupe : ING1 APP BDML2 - Groupe 4
 * Rôle du programme : Projet Station de lavage (partie 1) - Classe RendezVous : client
 *                    concerné, prestation choisie et son prix.
 * Date : 17/12/2026
 */
package carwash;

public class RendezVous {

    //attributs
    private Client client;
    private Prestation prestation;
    private double prix;

    //constructeurs
    // Crée un rendez-vous ; le prix est calculé à partir de la prestation.
    public RendezVous(Client client, Prestation prestation) {
        this(client, prestation, prestation.nettoyage());
    }

    // Crée un rendez-vous dont le prix est donné.
    public RendezVous(Client client, Prestation prestation, double prix) {
        this.client = client;
        this.prestation = prestation;
        this.prix = prix;
    }

    //accesseurs
    public Client getClient() {
        return this.client;
    }

    public Prestation getPrestation() {
        return this.prestation;
    }

    public double getPrix() {
        return this.prix;
    }

    //autres méthodes
    @Override
    public String toString() {
        return "Rendez-vous de " + this.client.getNom() + " (client n°" + this.client.getNumero() + ") : "
                + this.prestation.getType() + ", catégorie " + this.prestation.getCategorie()
                + String.format(" - prix : %.2f €", this.prix);
    }
}
