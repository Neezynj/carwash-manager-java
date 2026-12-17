/*
 * Projet  : Station de lavage (carwash-manager-java) - Partie 1
 * Membres : Edwin AKOPIAN, Valentin CHARBONNIER, Bastien CELERIER, Nils JOLY
 * Groupe  : ING1 APP BDML2 - EFREI Paris - 2026/2027
 * Fichier : Saisie.java
 * Rôle    : Regroupe toutes les saisies au clavier (classe Scanner), afin de
 *           ne pas les mélanger avec les traitements des autres classes.
 * Date    : 17/12/2026
 */
package carwash;

import java.util.Scanner;

public class Saisie {

    private static final Scanner SC = new Scanner(System.in);

    /**
     * Lit au clavier un entier compris entre min et max (inclus). La saisie
     * est redemandée tant que la valeur n'est pas correcte. Si l'entrée
     * standard est épuisée, la méthode retourne min.
     */
    public static int lireEntier(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            if (!SC.hasNextLine()) {
                System.out.println();
                return min;
            }
            String ligne = SC.nextLine().trim();
            try {
                int valeur = Integer.parseInt(ligne);
                if (valeur >= min && valeur <= max) {
                    return valeur;
                }
            } catch (NumberFormatException e) {
                // saisie non numérique : on redemande
            }
            System.out.println("Saisie invalide : entrez un entier entre " + min + " et " + max + ".");
        }
    }

    /**
     * Lit au clavier une ligne de texte (chaîne vide si l'entrée est épuisée).
     */
    public static String lireTexte(String message) {
        System.out.print(message);
        return SC.hasNextLine() ? SC.nextLine().trim() : "";
    }
}
