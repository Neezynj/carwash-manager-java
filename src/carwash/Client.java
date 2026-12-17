/*
 * Projet  : Station de lavage (carwash-manager-java) - Partie 1
 * Membres : Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY
 * Groupe  : ING1 APP BDML2 - EFREI Paris - 2026/2027
 * Fichier : Client.java
 * Rôle    : Fiche d'un client de l'établissement (numéro, nom, téléphone,
 *           email facultatif) et comparaison lexicographique entre clients.
 * Date    : 17/12/2026
 */
package carwash;

public class Client {

    private int numero;
    private String nom;
    private String telephone;
    private String email;       // null si l'adresse électronique n'est pas renseignée

    /**
     * Crée un client sans adresse électronique.
     */
    public Client(int numero, String nom, String telephone) {
        this(numero, nom, telephone, null);
    }

    /**
     * Crée un client avec son adresse électronique.
     */
    public Client(int numero, String nom, String telephone, String email) {
        this.numero = numero;
        this.nom = nom;
        this.telephone = telephone;
        this.email = email;
    }

    public int getNumero() {
        return this.numero;
    }

    public String getNom() {
        return this.nom;
    }

    public String getTelephone() {
        return this.telephone;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Indique si le client possède une adresse électronique.
     */
    public boolean aUnEmail() {
        return this.email != null && !this.email.isEmpty();
    }

    /**
     * Indique si ce client correspond au nom et au numéro de téléphone donnés
     * (le nom est comparé sans tenir compte des majuscules).
     */
    public boolean correspond(String nom, String telephone) {
        return this.nom.equalsIgnoreCase(nom) && this.telephone.equals(telephone);
    }

    /**
     * Compare deux clients par ordre lexicographique : d'abord sur le nom
     * (sans tenir compte des majuscules), puis sur le numéro de téléphone,
     * puis sur le numéro de client en cas d'égalité parfaite.
     *
     * Paramètre autre : le client auquel on compare l'objet appelant
     * Retourne true si l'objet appelant doit être placé après autre dans le
     *          tableau des clients, false sinon
     */
    public boolean placerApres(Client autre) {
        int comparaison = this.nom.compareToIgnoreCase(autre.nom);
        if (comparaison == 0) {
            comparaison = this.telephone.compareTo(autre.telephone);
        }
        if (comparaison == 0) {
            comparaison = Integer.compare(this.numero, autre.numero);
        }
        return comparaison > 0;
    }

    @Override
    public String toString() {
        String ch = "Client n°" + this.numero + " : " + this.nom + " - tél. " + this.telephone;
        if (aUnEmail()) {
            ch += " - email : " + this.email;
        }
        return ch;
    }
}
