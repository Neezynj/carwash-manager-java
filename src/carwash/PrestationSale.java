/*
 * Noms : Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY
 * Groupe : ING1 APP BDML2 - Groupe 4
 * Rôle du programme : Projet Station de lavage (partie 1) - Classe PrestationSale : prélavage,
 *                    lavage et séchage, nettoyage de l'intérieur toujours inclus.
 * Date : 17/12/2026
 */
package carwash;

public class PrestationSale extends Prestation {

    //constructeurs
    public PrestationSale(char categorie) {
        super(categorie);
    }

    //méthodes redéclarées
    // Prélavage : 5 € pour A, +50 % pour B, +75 % pour C.
    @Override
    public double prelavage() {
        return tarifPrelavage();
    }

    // Le nettoyage de l'intérieur est toujours inclus.
    @Override
    public double interieur() {
        return tarifInterieur();
    }

    @Override
    public String getType() {
        return "Prestation véhicule sale";
    }
}
