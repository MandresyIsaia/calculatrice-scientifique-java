package org.example.constant;

// Package ho an'ny constantes


// Classe mirakitra ny anarana bouton rehetra
public final class ButtonLabels {

    // Constructor private : tsy azo mamorona instance
    private ButtonLabels() {
        // Tsy misy atao ato
    }

    // === BOUTON NOMBRES (Isa) ===

    // Bouton isa 0
    public static final String ZERO = "0";
    // Bouton isa 1
    public static final String ONE = "1";
    // Bouton isa 2
    public static final String TWO = "2";
    // Bouton isa 3
    public static final String THREE = "3";
    // Bouton isa 4
    public static final String FOUR = "4";
    // Bouton isa 5
    public static final String FIVE = "5";
    // Bouton isa 6
    public static final String SIX = "6";
    // Bouton isa 7
    public static final String SEVEN = "7";
    // Bouton isa 8
    public static final String EIGHT = "8";
    // Bouton isa 9
    public static final String NINE = "9";

    // === BOUTON OPÉRATIONS DE BASE (Kajy fototra) ===

    // Bouton fanampiana
    public static final String ADD = "+";
    // Bouton fanalaana
    public static final String SUBTRACT = "−";
    // Bouton fampitomboana
    public static final String MULTIPLY = "×";
    // Bouton fizarana
    public static final String DIVIDE = "÷";
    // Bouton valiny (égal)
    public static final String EQUALS = "=";
    // Bouton teboka (décimal)
    public static final String DOT = ".";

    // === BOUTON SCIENTIFIQUE (Kajy siantifika) ===

    // Bouton sinus
    public static final String SIN = "sin";
    // Bouton cosinus
    public static final String COS = "cos";
    // Bouton tangente
    public static final String TAN = "tan";
    // Bouton logarithme
    public static final String LOG = "log";
    // Bouton logarithme naturel
    public static final String LN = "ln";
    // Bouton racine carrée
    public static final String SQRT = "√";
    // Bouton puissance carré
    public static final String SQUARE = "x²";
    // Bouton puissance
    public static final String POWER = "xⁿ";
    // Bouton PI
    public static final String PI = "π";
    // Bouton exponentielle Euler
    public static final String E = "e";

    // === BOUTON CONTRÔLE (Fanaraha-maso) ===

    // Bouton mamafa daholo (clear all)
    public static final String CLEAR = "C";
    // Bouton mamafa iray monja (backspace)
    public static final String BACKSPACE = "⌫";
    // Bouton manova signe (positif/négatif)
    public static final String NEGATE = "+/−";
    // Bouton pourcentage
    public static final String PERCENT = "%";

    // Tableau ny bouton isa rehetra
    public static final String[] DIGITS = {
            // Isa 0 hatramin'ny 9
            ZERO, ONE, TWO, THREE, FOUR,
            FIVE, SIX, SEVEN, EIGHT, NINE
    };

    // Tableau ny opération fototra rehetra
    public static final String[] BASIC_OPERATIONS = {
            // Fanampiana, fanalaana, fampitomboana, fizarana
            ADD, SUBTRACT, MULTIPLY, DIVIDE
    };

    // Tableau ny fonction scientifique rehetra
    public static final String[] SCIENTIFIC_FUNCTIONS = {
            // sin, cos, tan, log, ln, racine, carré, puissance, pi, e
            SIN, COS, TAN, LOG, LN, SQRT, SQUARE, POWER, PI, E
    };
}