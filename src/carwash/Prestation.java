/*
 * Projet  : Station de lavage (carwash-manager-java) - Partie 1
 * Membres : Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY
 * Groupe  : ING1 APP BDML2 - EFREI Paris - 2026/2027
 * Fichier : Prestation.java
 * Rôle    : Classe mère de la hiérarchie des prestations. Elle connaît la
 *           catégorie du véhicule et calcule le prix des phases communes à
 *           toutes les prestations (lavage et séchage).
 * Date    : 17/12/2026
 */
package carwash;

public class Prestation {

    // ---- Tarifs de base (véhicule de catégorie A) ----
    public static final double PRIX_LAVAGE_A = 20.0;
    public static final double PRIX_SECHAGE_A = 10.0;
    public static final double PRIX_PRELAVAGE_A = 5.0;
    public static final double PRIX_INTERIEUR_A_B = 30.0;
    public static final double PRIX_INTERIEUR_C = 40.0;

    // ---- Majorations en pourcentage selon la catégorie ----
    public static final int MAJORATION_LAVAGE_B = 50;     // lavage et prélavage
    public static final int MAJORATION_LAVAGE_C = 75;
    public static final int MAJORATION_SECHAGE_B = 5;
    public static final int MAJORATION_SECHAGE_C = 10;

    protected char categorie;   // 'A' : citadine, 'B' : berline, 'C' : monospace ou 4x4

    /**
     * Crée une prestation pour un véhicule de la catégorie donnée.
     *
     * Paramètre categorie : 'A', 'B' ou 'C' (minuscule acceptée)
     * Lève une IllegalArgumentException si la catégorie n'existe pas
     */
    public Prestation(char categorie) {
        char cat = Character.toUpperCase(categorie);
        if (!categorieValide(cat)) {
            throw new IllegalArgumentException("Catégorie de véhicule inconnue : " + categorie);
        }
        this.categorie = cat;
    }

    /**
     * Indique si le caractère donné correspond à une catégorie de véhicule.
     */
    public static boolean categorieValide(char categorie) {
        char cat = Character.toUpperCase(categorie);
        return cat == 'A' || cat == 'B' || cat == 'C';
    }

    /**
     * Retourne le libellé d'une catégorie de véhicule.
     */
    public static String libelleCategorie(char categorie) {
        switch (Character.toUpperCase(categorie)) {
            case 'A':
                return "citadine";
            case 'B':
                return "berline";
            case 'C':
                return "monospace / 4x4";
            default:
                return "inconnue";
        }
    }

    public char getCategorie() {
        return this.categorie;
    }

    /**
     * Applique au prix de base la majoration (en %) correspondant à la
     * catégorie du véhicule.
     */
    protected double majorer(double prixBase, int majorationB, int majorationC) {
        switch (this.categorie) {
            case 'B':
                return prixBase + prixBase * majorationB / 100;
            case 'C':
                return prixBase + prixBase * majorationC / 100;
            default:
                return prixBase;
        }
    }

    /**
     * Prix du lavage : 20 € pour A, +50 % pour B, +75 % pour C.
     */
    public double lavage() {
        return majorer(PRIX_LAVAGE_A, MAJORATION_LAVAGE_B, MAJORATION_LAVAGE_C);
    }

    /**
     * Prix du séchage : 10 € pour A, +5 % pour B, +10 % pour C.
     */
    public double sechage() {
        return majorer(PRIX_SECHAGE_A, MAJORATION_SECHAGE_B, MAJORATION_SECHAGE_C);
    }

    /**
     * Prix du prélavage. Une prestation de base n'en comporte pas : 0 €.
     * Les prestations qui incluent un prélavage redéfinissent cette méthode.
     */
    public double prelavage() {
        return 0.0;
    }

    /**
     * Prix du nettoyage de l'intérieur. Une prestation de base n'en comporte
     * pas : 0 €. Les sous-classes concernées redéfinissent cette méthode.
     */
    public double interieur() {
        return 0.0;
    }

    /**
     * Tarif du nettoyage intérieur selon la catégorie (30 € pour A et B,
     * 40 € pour C), utilisé par les sous-classes.
     */
    protected double tarifInterieur() {
        return (this.categorie == 'C') ? PRIX_INTERIEUR_C : PRIX_INTERIEUR_A_B;
    }

    /**
     * Tarif du prélavage selon la catégorie (5 € pour A, +50 % pour B,
     * +75 % pour C), utilisé par les sous-classes.
     */
    protected double tarifPrelavage() {
        return majorer(PRIX_PRELAVAGE_A, MAJORATION_LAVAGE_B, MAJORATION_LAVAGE_C);
    }

    /**
     * Prix total de la prestation : somme des prix de toutes les phases.
     * Grâce à la liaison dynamique, ce sont les versions redéfinies dans les
     * sous-classes qui sont appelées.
     */
    public double nettoyage() {
        return prelavage() + lavage() + sechage() + interieur();
    }

    /**
     * Nom de la prestation, redéfini dans chaque sous-classe.
     */
    public String getType() {
        return "Prestation de base";
    }

    /**
     * Détail du prix, phase par phase.
     */
    public String detailPrix() {
        String ch = "";
        if (prelavage() > 0) {
            ch += String.format("prélavage %.2f € + ", prelavage());
        }
        ch += String.format("lavage %.2f € + séchage %.2f €", lavage(), sechage());
        if (interieur() > 0) {
            ch += String.format(" + intérieur %.2f €", interieur());
        }
        return ch;
    }

    @Override
    public String toString() {
        return getType() + " - catégorie " + this.categorie + " (" + libelleCategorie(this.categorie) + ")"
                + String.format(" - prix : %.2f €", nettoyage());
    }
}
