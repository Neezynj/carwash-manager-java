/*
 * Noms : Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY
 * Groupe : ING1 APP BDML2 - Groupe 4
 * Rôle du programme : Projet Station de lavage (partie 1) - Classe PrestationExpress : lavage
 *                    et séchage, nettoyage de l'intérieur seulement si le client le demande.
 * Date : 17/12/2026
 */
package carwash;

public class PrestationExpress extends Prestation {

    //nouveaux attributs
    private boolean nettoyageInterieur;     // true si l'intérieur doit être nettoyé

    //constructeurs
    public PrestationExpress(char categorie, boolean nettoyageInterieur) {
        super(categorie);
        this.nettoyageInterieur = nettoyageInterieur;
    }

    //méthodes propres à la classe
    public boolean isNettoyageInterieur() {
        return this.nettoyageInterieur;
    }

    //méthodes redéclarées
    // Le nettoyage de l'intérieur n'est facturé que s'il a été choisi.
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
