package org.example.util;

// Package ho an'ny utilitaire


// Classe mirakitra ny fonction scientifique rehetra
public final class ScientificFunctions {

    // Constructor private : tsy azo mamorona instance
    private ScientificFunctions() {
        // Tsy misy atao
    }

    // Manao calcul sinus (en degrés)
    public static double sin(double degrees) {
        // Manova degrés ho radians aloha dia manao sinus
        return Math.sin(Math.toRadians(degrees));
    }

    // Manao calcul cosinus (en degrés)
    public static double cos(double degrees) {
        // Manova degrés ho radians aloha dia manao cosinus
        return Math.cos(Math.toRadians(degrees));
    }

    // Manao calcul tangente (en degrés)
    public static double tan(double degrees) {
        // Manova degrés ho radians aloha dia manao tangente
        return Math.tan(Math.toRadians(degrees));
    }

    // Manao calcul logarithme base 10
    public static double log10(double value) {
        // Mampiasa Math.log10 ho an'ny logarithme base 10
        return Math.log10(value);
    }

    // Manao calcul logarithme naturel (ln)
    public static double ln(double value) {
        // Mampiasa Math.log ho an'ny logarithme naturel
        return Math.log(value);
    }

    // Manao calcul racine carrée
    public static double sqrt(double value) {
        // Mampiasa Math.sqrt ho an'ny racine carrée
        return Math.sqrt(value);
    }

    // Manao calcul carré (x²)
    public static double square(double value) {
        // Mampitombo ny isa amin'ny tenany
        return value * value;
    }

    // Manao calcul puissance (x^n)
    public static double power(double base, double exponent) {
        // Mampiasa Math.pow ho an'ny puissance
        return Math.pow(base, exponent);
    }

    // Mamerina ny sandan'ny PI
    public static double getPi() {
        // Mampiasa Math.PI
        return Math.PI;
    }

    // Mamerina ny sandan'ny e (Euler)
    public static double getE() {
        // Mampiasa Math.E
        return Math.E;
    }

    // Manao calcul pourcentage
    public static double percent(double value) {
        // Zaraina 100 ny isa
        return value / 100.0;
    }

    // Manova signe (positif/négatif)
    public static double negate(double value) {
        // Mampitombo amin'ny -1
        return value * -1;
    }
}