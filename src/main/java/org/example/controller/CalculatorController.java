package org.example.controller;

// Package ho an'ny contrôleur


// Importation ny modèle

// Importation ny vue

// Importation ny constantes

// Importation ny fonctions scientifiques

// Importation ny Button
import javafx.scene.control.Button;
import org.example.model.CalculatorModel;
import org.example.util.ScientificFunctions;
import org.example.view.CalculatorView;
// Importation ny Map
import java.util.Map;

// Classe contrôleur : mampifandray ny modèle sy ny vue
public class CalculatorController {

    // Référence amin'ny modèle
    private final CalculatorModel model;

    // Référence amin'ny vue
    private final CalculatorView view;

    // Soratra ankehitriny eo amin'ny écran
    private String currentInput;

    // Efa nanindry opérateur ve ny mpampiasa
    private boolean operatorPressed;

    // Efa nanao calcul (nanindry =) ve
    private boolean resultDisplayed;

    // Miandry isa faharoa ho an'ny puissance ve
    private boolean waitingForPowerExponent;

    // Constructor : manomboka ny contrôleur
    public CalculatorController(CalculatorModel model, CalculatorView view) {
        // Mitahiry ny référence modèle
        this.model = model;
        // Mitahiry ny référence vue
        this.view = view;
        // Manomboka ny soratra amin'ny "0"
        this.currentInput = "0";
        // Tsy mbola nanindry opérateur
        this.operatorPressed = false;
        // Tsy mbola nisy valiny
        this.resultDisplayed = false;
        // Tsy miandry exponent
        this.waitingForPowerExponent = false;

        // Mametraka ny événements amin'ny bouton rehetra
        initializeEventHandlers();
    }

    // Mametraka événement amin'ny bouton rehetra
    private void initializeEventHandlers() {
        // Maka ny bouton rehetra avy amin'ny vue
        Map<String, Button> buttons = view.getButtons();

        // Mandeha amin'ny bouton tsirairay
        for (Map.Entry<String, Button> entry : buttons.entrySet()) {
            // Maka ny label ny bouton
            String label = entry.getKey();
            // Maka ny bouton
            Button button = entry.getValue();

            // Mametraka événement rehefa tsindrina ny bouton
            button.setOnAction(event -> handleButtonClick(label));
        }
    }

    // Mandray sy manamboatra ny tsindry bouton
    private void handleButtonClick(String label) {
        // Araka ny karazana bouton
        switch (label) {
            // --- BOUTON ISA (0-9) ---
            // Raha isa 0
            case "0":
                // Raha isa 1
            case "1":
                // Raha isa 2
            case "2":
                // Raha isa 3
            case "3":
                // Raha isa 4
            case "4":
                // Raha isa 5
            case "5":
                // Raha isa 6
            case "6":
                // Raha isa 7
            case "7":
                // Raha isa 8
            case "8":
                // Raha isa 9
            case "9":
                // Mandray ny isa notsindrina
                handleDigit(label);
                // Mivoaka
                break;

            // --- BOUTON TEBOKA (.) ---
            case ".":
                // Mandray ny teboka décimal
                handleDot();
                // Mivoaka
                break;

            // --- BOUTON OPÉRATION FOTOTRA ---
            // Raha fanampiana
            case "+":
                // Raha fanalaana
            case "−":
                // Raha fampitomboana
            case "×":
                // Raha fizarana
            case "÷":
                // Mandray ny opération
                handleOperator(label);
                // Mivoaka
                break;

            // --- BOUTON EGALY (=) ---
            case "=":
                // Manao calcul ary mampiseho valiny
                handleEquals();
                // Mivoaka
                break;

            // --- BOUTON CLEAR (C) ---
            case "C":
                // Mamafa ny rehetra
                handleClear();
                // Mivoaka
                break;

            // --- BOUTON BACKSPACE (⌫) ---
            case "⌫":
                // Mamafa tarehintsoratra iray
                handleBackspace();
                // Mivoaka
                break;

            // --- BOUTON POURCENTAGE (%) ---
            case "%":
                // Manao calcul pourcentage
                handlePercent();
                // Mivoaka
                break;

            // --- BOUTON NEGATE (+/−) ---
            case "+/−":
                // Manova ny signe
                handleNegate();
                // Mivoaka
                break;

            // --- BOUTON SCIENTIFIQUE ---
            // Raha sinus
            case "sin":
                // Raha cosinus
            case "cos":
                // Raha tangente
            case "tan":
                // Raha logarithme
            case "log":
                // Raha logarithme naturel
            case "ln":
                // Raha racine carrée
            case "√":
                // Raha carré
            case "x²":
                // Manao calcul scientifique
                handleScientificFunction(label);
                // Mivoaka
                break;

            // --- BOUTON PUISSANCE (xⁿ) ---
            case "xⁿ":
                // Mandray opération puissance
                handleOperator(label);
                // Mivoaka
                break;

            // --- BOUTON PI (π) ---
            case "π":
                // Mametraka ny sandan'ny PI
                handleConstant(ScientificFunctions.getPi());
                // Mivoaka
                break;

            // --- BOUTON E (e) ---
            case "e":
                // Mametraka ny sandan'ny e
                handleConstant(ScientificFunctions.getE());
                // Mivoaka
                break;

            // Raha tsy fantatra ny bouton
            default:
                // Tsy misy atao
                break;
        }
    }

    // Mandray ny tsindry isa
    private void handleDigit(String digit) {
        // Raha vao avy nampiseho valiny na nanindry opérateur
        if (operatorPressed || resultDisplayed) {
            // Manomboka isa vaovao
            currentInput = digit;
            // Tsy eo amin'ny état opérateur intsony
            operatorPressed = false;
            // Tsy eo amin'ny état valiny intsony
            resultDisplayed = false;
        } else {
            // Raha "0" fotsiny ny eo amin'ny écran
            if (currentInput.equals("0")) {
                // Soloina amin'ny isa vaovao
                currentInput = digit;
            } else {
                // Ampiako amin'ny farany ny isa vaovao
                currentInput = currentInput + digit;
            }
        }

        // Mampiseho ny isa ao amin'ny écran
        view.setDisplayText(currentInput);
    }

    // Mandray ny tsindry teboka
    private void handleDot() {
        // Raha vao avy nampiseho valiny na nanindry opérateur
        if (operatorPressed || resultDisplayed) {
            // Manomboka amin'ny "0."
            currentInput = "0.";
            // Tsy eo amin'ny état opérateur intsony
            operatorPressed = false;
            // Tsy eo amin'ny état valiny intsony
            resultDisplayed = false;
        } else {
            // Raha tsy mbola misy teboka ao
            if (!currentInput.contains(".")) {
                // Manampy teboka amin'ny farany
                currentInput = currentInput + ".";
            }
        }

        // Mampiseho ny isa ao amin'ny écran
        view.setDisplayText(currentInput);
    }

    // Mandray ny tsindry opérateur
    private void handleOperator(String operator) {
        // Maka ny sanda ankehitriny amin'ny écran
        double value = Double.parseDouble(currentInput);

        // Raha efa misy opérateur taloha ary tsy vao avy nanindry opérateur
        if (model.hasOperator() && !operatorPressed && !resultDisplayed) {
            // Mametraka ny isa faharoa
            model.setSecondOperand(value);
            // Manao calcul
            double result = model.calculate();
            // Manova ny valiny ho soratra
            currentInput = formatResult(result);
            // Mampiseho ny valiny ao amin'ny écran
            view.setDisplayText(currentInput);
            // Mametraka ny valiny ho isa voalohany vaovao
            model.setFirstOperand(result);
        } else {
            // Mametraka ny isa voalohany
            model.setFirstOperand(value);
        }

        // Mametraka ny opérateur vaovao
        model.setOperator(operator);
        // Mampiseho ny tantara ao amin'ny label
        view.setHistoryText(currentInput + " " + operator);
        // Efa nanindry opérateur
        operatorPressed = true;
        // Tsy eo amin'ny état valiny
        resultDisplayed = false;
    }

    // Mandray ny tsindry égal
    private void handleEquals() {
        // Raha misy opérateur
        if (model.hasOperator()) {
            // Maka ny sanda ankehitriny
            double value = Double.parseDouble(currentInput);
            // Mametraka ho isa faharoa
            model.setSecondOperand(value);

            // Mampiseho ny tantara feno
            view.setHistoryText(
                    // Isa voalohany + opérateur + isa faharoa + =
                    formatResult(model.getFirstOperand()) + " " +
                            model.getOperator() + " " +
                            formatResult(value) + " ="
            );

            // Manao calcul
            double result = model.calculate();
            // Manova ny valiny ho soratra
            currentInput = formatResult(result);
            // Mampiseho ny valiny ao amin'ny écran
            view.setDisplayText(currentInput);
            // Mamerina ny modèle amin'ny voalohany
            model.reset();
            // Efa nampiseho valiny
            resultDisplayed = true;
        }
    }

    // Mandray ny tsindry Clear
    private void handleClear() {
        // Mamerina ny soratra amin'ny "0"
        currentInput = "0";
        // Mamerina ny modèle amin'ny voalohany
        model.reset();
        // Tsy eo amin'ny état opérateur
        operatorPressed = false;
        // Tsy eo amin'ny état valiny
        resultDisplayed = false;
        // Mamafa ny écran
        view.setDisplayText("0");
        // Mamafa ny tantara
        view.setHistoryText("");
    }

    // Mandray ny tsindry Backspace
    private void handleBackspace() {
        // Raha tsy eo amin'ny état valiny
        if (!resultDisplayed) {
            // Raha mihoatra ny 1 ny halavan'ny soratra
            if (currentInput.length() > 1) {
                // Mamafa ny tarehintsoratra farany
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                // Raha tavela "-" fotsiny
                if (currentInput.equals("-")) {
                    // Manova ho "0"
                    currentInput = "0";
                }
            } else {
                // Raha iray sisa, mamerina amin'ny "0"
                currentInput = "0";
            }
            // Mampiseho ny soratra vaovao
            view.setDisplayText(currentInput);
        }
    }

    // Mandray ny tsindry pourcentage
    private void handlePercent() {
        // Maka ny sanda ankehitriny
        double value = Double.parseDouble(currentInput);
        // Manao calcul pourcentage
        double result = ScientificFunctions.percent(value);
        // Manova ny valiny ho soratra
        currentInput = formatResult(result);
        // Mampiseho ny valiny
        view.setDisplayText(currentInput);
        // Efa nampiseho valiny
        resultDisplayed = true;
    }

    // Mandray ny tsindry negate (+/−)
    private void handleNegate() {
        // Raha tsy "0" ny soratra
        if (!currentInput.equals("0")) {
            // Maka ny sanda ankehitriny
            double value = Double.parseDouble(currentInput);
            // Manova ny signe
            double result = ScientificFunctions.negate(value);
            // Manova ny valiny ho soratra
            currentInput = formatResult(result);
            // Mampiseho ny valiny
            view.setDisplayText(currentInput);
        }
    }

    // Mandray ny tsindry fonction scientifique
    private void handleScientificFunction(String function) {
        // Maka ny sanda ankehitriny
        double value = Double.parseDouble(currentInput);
        // Mampiseho ny tantara (ex: sin(45))
        view.setHistoryText(function + "(" + currentInput + ")");
        // Manao calcul scientifique
        double result = model.calculateScientific(function, value);
        // Manova ny valiny ho soratra
        currentInput = formatResult(result);
        // Mampiseho ny valiny
        view.setDisplayText(currentInput);
        // Efa nampiseho valiny
        resultDisplayed = true;
    }

    // Mandray ny tsindry constante (π, e)
    private void handleConstant(double constantValue) {
        // Manova ny sanda constante ho soratra
        currentInput = formatResult(constantValue);
        // Mampiseho ny sanda
        view.setDisplayText(currentInput);
        // Efa nampiseho valiny
        resultDisplayed = true;
    }

    // Manova isa ho soratra tsara
    private String formatResult(double value) {
        // Raha NaN (tsy isa) ny valiny
        if (Double.isNaN(value)) {
            // Mamerina "Erreur"
            return "Erreur";
        }

        // Raha infini ny valiny
        if (Double.isInfinite(value)) {
            // Mamerina "Infini"
            return "Infini";
        }

        // Raha isa rondra (tsy misy décimale)
        if (value == (long) value) {
            // Mamerina tsy misy teboka
            return String.valueOf((long) value);
        }

        // Mamerina ny isa amin'ny endrika décimale (max 10 tarehintsoratra)
        String formatted = String.format("%.10g", value);

        // Raha misy teboka ao
        if (formatted.contains(".")) {
            // Mamafa ny "0" tsy ilaina amin'ny farany
            formatted = formatted.replaceAll("0+$", "");
            // Mamafa ny teboka raha tsy misy décimale intsony
            formatted = formatted.replaceAll("\\.$", "");
        }

        // Mamerina ny soratra efa nohaboasina
        return formatted;
    }
}