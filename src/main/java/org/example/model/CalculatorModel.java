package org.example.model;

// Package ho an'ny modèle


// Importation ny fonctions scientifiques


import org.example.util.ScientificFunctions;

// Classe modèle : mirakitra ny logique calcul rehetra
public class CalculatorModel {

    // Isa voalohany ao anaty calcul
    private double firstOperand;

    // Isa faharoa ao anaty calcul
    private double secondOperand;

    // Opérateur ankehitriny (+, -, ×, ÷)
    private String currentOperator;

    // Manana opérateur efa napetraka ve sa tsia
    private boolean hasOperator;

    // Constructor : manomboka ny modèle
    public CalculatorModel() {
        // Mamerina ny modèle amin'ny voalohany
        reset();
    }

    // Mamerina ny rehetra amin'ny voalohany
    public void reset() {
        // Mametraka isa voalohany ho 0
        firstOperand = 0;
        // Mametraka isa faharoa ho 0
        secondOperand = 0;
        // Mamafa ny opérateur
        currentOperator = "";
        // Tsy manana opérateur
        hasOperator = false;
    }

    // Mametraka ny isa voalohany
    public void setFirstOperand(double value) {
        // Manova ny isa voalohany
        firstOperand = value;
    }

    // Maka ny isa voalohany
    public double getFirstOperand() {
        // Mamerina ny isa voalohany
        return firstOperand;
    }

    // Mametraka ny isa faharoa
    public void setSecondOperand(double value) {
        // Manova ny isa faharoa
        secondOperand = value;
    }

    // Maka ny isa faharoa
    public double getSecondOperand() {
        // Mamerina ny isa faharoa
        return secondOperand;
    }

    // Mametraka ny opérateur
    public void setOperator(String operator) {
        // Manova ny opérateur ankehitriny
        currentOperator = operator;
        // Misy opérateur izao
        hasOperator = true;
    }

    // Maka ny opérateur ankehitriny
    public String getOperator() {
        // Mamerina ny opérateur
        return currentOperator;
    }

    // Manana opérateur ve sa tsia
    public boolean hasOperator() {
        // Mamerina ny sata
        return hasOperator;
    }

    // Manao calcul araka ny opérateur
    public double calculate() {
        // Variable hisintonana ny valiny
        double result = 0;

        // Araka ny opérateur ankehitriny
        switch (currentOperator) {
            // Raha fanampiana
            case "+":
                // Atambatra ny isa roa
                result = firstOperand + secondOperand;
                // Mivoaka amin'ny switch
                break;

            // Raha fanalaana
            case "−":
                // Alaana ny isa faharoa amin'ny voalohany
                result = firstOperand - secondOperand;
                // Mivoaka amin'ny switch
                break;

            // Raha fampitomboana
            case "×":
                // Ampitomboina ny isa roa
                result = firstOperand * secondOperand;
                // Mivoaka amin'ny switch
                break;

            // Raha fizarana
            case "÷":
                // Jerena raha tsy zero ny mpizara
                if (secondOperand != 0) {
                    // Zaraina ny isa voalohany amin'ny faharoa
                    result = firstOperand / secondOperand;
                } else {
                    // Raha zero ny mpizara, mamerina NaN (tsy isa)
                    result = Double.NaN;
                }
                // Mivoaka amin'ny switch
                break;

            // Raha puissance (xⁿ)
            case "xⁿ":
                // Manao calcul puissance amin'ny ScientificFunctions
                result = ScientificFunctions.power(firstOperand, secondOperand);
                // Mivoaka amin'ny switch
                break;

            // Raha tsy fantatra ny opérateur
            default:
                // Mamerina ny isa voalohany fotsiny
                result = firstOperand;
                // Mivoaka amin'ny switch
                break;
        }

        // Mamerina ny valiny
        return result;
    }

    // Manao calcul fonction scientifique (isa tokana)
    public double calculateScientific(String function, double value) {
        // Variable hisintonana ny valiny
        double result = 0;

        // Araka ny fonction
        switch (function) {
            // Raha sinus
            case "sin":
                // Manao calcul sinus
                result = ScientificFunctions.sin(value);
                // Mivoaka
                break;

            // Raha cosinus
            case "cos":
                // Manao calcul cosinus
                result = ScientificFunctions.cos(value);
                // Mivoaka
                break;

            // Raha tangente
            case "tan":
                // Manao calcul tangente
                result = ScientificFunctions.tan(value);
                // Mivoaka
                break;

            // Raha logarithme base 10
            case "log":
                // Manao calcul logarithme
                result = ScientificFunctions.log10(value);
                // Mivoaka
                break;

            // Raha logarithme naturel
            case "ln":
                // Manao calcul ln
                result = ScientificFunctions.ln(value);
                // Mivoaka
                break;

            // Raha racine carrée
            case "√":
                // Manao calcul racine carrée
                result = ScientificFunctions.sqrt(value);
                // Mivoaka
                break;

            // Raha carré (x²)
            case "x²":
                // Manao calcul carré
                result = ScientificFunctions.square(value);
                // Mivoaka
                break;

            // Raha tsy fantatra
            default:
                // Mamerina ny valeur tsy niova
                result = value;
                // Mivoaka
                break;
        }

        // Mamerina ny valiny
        return result;
    }
}