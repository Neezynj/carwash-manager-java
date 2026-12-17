/*
 * Projet  : Station de lavage (carwash-manager-java) - Partie 1
 * Membres : Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY
 * Groupe  : ING1 APP BDML2 - EFREI Paris - 2026/2027
 * Fichier : PrestationTresSale.java
 * Rôle    : Prestation pour véhicule très sale : mêmes phases qu'un véhicule
 *           sale, avec un surcoût sur le prélavage et sur le lavage qui
 *           dépend du type de salissure (produit utilisé pour les taches).
 * Date    : 17/12/2026
 */
package carwash;

public class PrestationTresSale extends PrestationSale {

    // Libellés des types de salissure (indice = type - 1)
    public static final String[] LIBELLES_SALISSURE = {
        "taches de nourriture", "taches de boue", "taches de transpiration", "taches de graisse"
    };

    // Surcoût (en €) appliqué au prélavage ET au lavage, selon le produit
    // nécessaire pour enlever les taches (indice = type - 1)
    public static final double[] SURCOUTS_SALISSURE = {4.0, 3.0, 5.0, 6.0};

    private int typeSalissure;      // 1 : nourriture, 2 : boue, 3 : transpiration, 4 : graisse

    /**
     * Lève une IllegalArgumentException si le type de salissure n'existe pas
     */
    public PrestationTresSale(char categorie, int typeSalissure) {
        super(categorie);
        if (!salissureValide(typeSalissure)) {
            throw new IllegalArgumentException("Type de salissure inconnu : " + typeSalissure);
        }
        this.typeSalissure = typeSalissure;
    }

    /**
     * Indique si le type de salissure donné existe.
     */
    public static boolean salissureValide(int typeSalissure) {
        return typeSalissure >= 1 && typeSalissure <= LIBELLES_SALISSURE.length;
    }

    /**
     * Retourne le libellé d'un type de salissure.
     */
    public static String libelleSalissure(int typeSalissure) {
        return salissureValide(typeSalissure) ? LIBELLES_SALISSURE[typeSalissure - 1] : "inconnue";
    }

    public int getTypeSalissure() {
        return this.typeSalissure;
    }

    /**
     * Surcoût correspondant au produit à utiliser pour ce type de salissure.
     */
    public double surcout() {
        return SURCOUTS_SALISSURE[this.typeSalissure - 1];
    }

    /**
     * Prélavage d'un véhicule sale + surcoût de la salissure.
     */
    @Override
    public double prelavage() {
        return super.prelavage() + surcout();
    }

    /**
     * Lavage d'un véhicule (selon sa catégorie) + surcoût de la salissure.
     */
    @Override
    public double lavage() {
        return super.lavage() + surcout();
    }

    @Override
    public String getType() {
        return "Prestation véhicule très sale";
    }

    @Override
    public String toString() {
        return super.toString() + " - salissure : " + libelleSalissure(this.typeSalissure);
    }
}
