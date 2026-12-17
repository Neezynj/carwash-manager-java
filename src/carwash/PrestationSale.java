/*
 * Projet  : Station de lavage (carwash-manager-java) - Partie 1
 * Membres : Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY
 * Groupe  : ING1 APP BDML2 - EFREI Paris - 2026/2027
 * Fichier : PrestationSale.java
 * Rôle    : Prestation pour véhicule sale : prélavage + lavage + séchage,
 *           nettoyage de l'intérieur toujours inclus.
 * Date    : 17/12/2026
 */
package carwash;

public class PrestationSale extends Prestation {

    public PrestationSale(char categorie) {
        super(categorie);
    }

    /**
     * Prélavage : 5 € pour A, +50 % pour B, +75 % pour C.
     */
    @Override
    public double prelavage() {
        return tarifPrelavage();
    }

    /**
     * Le nettoyage de l'intérieur est toujours inclus.
     */
    @Override
    public double interieur() {
        return tarifInterieur();
    }

    @Override
    public String getType() {
        return "Prestation véhicule sale";
    }
}
