/*
 * Projet  : Station de lavage (carwash-manager-java) - Partie 1
 * Membres : Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY
 * Groupe  : ING1 APP BDML2 - EFREI Paris - 2026/2027
 * Fichier : PrestationExpress.java
 * Rôle    : Prestation express : lavage + séchage, et nettoyage de
 *           l'intérieur seulement si le client le demande.
 * Date    : 17/12/2026
 */
package carwash;

public class PrestationExpress extends Prestation {

    private boolean nettoyageInterieur;     // true si l'intérieur doit être nettoyé

    public PrestationExpress(char categorie, boolean nettoyageInterieur) {
        super(categorie);
        this.nettoyageInterieur = nettoyageInterieur;
    }

    public boolean isNettoyageInterieur() {
        return this.nettoyageInterieur;
    }

    /**
     * Le nettoyage de l'intérieur n'est facturé que s'il a été choisi.
     */
    @Override
    public double interieur() {
        return this.nettoyageInterieur ? tarifInterieur() : 0.0;
    }

    @Override
    public String getType() {
        return "Prestation express";
    }

    @Override
    public String toString() {
        return super.toString() + " - intérieur : " + (this.nettoyageInterieur ? "oui" : "non");
    }
}
