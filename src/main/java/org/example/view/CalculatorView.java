package org.example.view;

// Package ho an'ny vue


// Importation ny layout VBox (empilé verticalement)
import javafx.scene.layout.VBox;
// Importation ny layout GridPane (grille)
import javafx.scene.layout.GridPane;
// Importation ny layout HBox (empilé horizontalement)
import javafx.scene.layout.HBox;
// Importation ny composant TextField (champ texte)
import javafx.scene.control.TextField;
// Importation ny composant Label (étiquette texte)
import javafx.scene.control.Label;
// Importation ny composant Button (bouton)
import javafx.scene.control.Button;
// Importation ny Insets (marge intérieure)
import javafx.geometry.Insets;
// Importation ny Pos (position/alignement)
import javafx.geometry.Pos;
// Importation ny Priority
import javafx.scene.layout.Priority;
// Importation ny ColumnConstraints
import javafx.scene.layout.ColumnConstraints;
import org.example.constant.ButtonLabels;
// Importation ny constantes bouton

// Importation HashMap ho an'ny fitahirizana bouton
import java.util.HashMap;
// Importation Map interface
import java.util.Map;

// Classe vue : mamorona ny interface graphique rehetra
public class CalculatorView {

    // Racine ny vue (container lehibe indrindra)
    private final VBox root;

    // Champ texte mampiseho ny valiny (écran lehibe)
    private final TextField display;

    // Label mampiseho ny tantaran'ny calcul (écran kely)
    private final Label historyLabel;

    // Map mitahiry ny bouton rehetra (clé = label, valeur = bouton)
    private final Map<String, Button> buttons;

    // Constructor : mamorona ny interface graphique
    public CalculatorView() {
        // Mamorona map vaovao ho an'ny bouton
        buttons = new HashMap<>();

        // Mamorona ny label tantara
        historyLabel = createHistoryLabel();

        // Mamorona ny champ texte display
        display = createDisplay();

        // Mamorona ny container ho an'ny écran (history + display)
        VBox displayContainer = createDisplayContainer();

        // Mamorona ny grille bouton scientifique
        GridPane scientificGrid = createScientificGrid();

        // Mamorona ny grille bouton fototra
        GridPane mainGrid = createMainGrid();

        // Mamorona ny racine VBox
        root = new VBox();
        // Manampy classe CSS amin'ny racine
        root.getStyleClass().add("root-container");
        // Mametraka padding (marge intérieure)
        root.setPadding(new Insets(15));
        // Mametraka elanelana eo anelanelan'ny composants
        root.setSpacing(10);

        // Manampy ny container écran ao amin'ny racine
        root.getChildren().add(displayContainer);
        // Manampy ny grille scientifique ao amin'ny racine
        root.getChildren().add(scientificGrid);
        // Manampy ny grille fototra ao amin'ny racine
        root.getChildren().add(mainGrid);
    }

    // Mamorona ny label tantara (historique)
    private Label createHistoryLabel() {
        // Mamorona label vaovao tsy misy soratra
        Label label = new Label("");
        // Manampy classe CSS
        label.getStyleClass().add("history-label");
        // Mametraka habeny maximum
        label.setMaxWidth(Double.MAX_VALUE);
        // Mametraka alignement amin'ny havanana
        label.setAlignment(Pos.CENTER_RIGHT);
        // Mamerina ny label
        return label;
    }

    // Mamorona ny écran display
    private TextField createDisplay() {
        // Mamorona TextField vaovao amin'ny sanda "0"
        TextField field = new TextField("0");
        // Tsy azo ovaina mivantana ny soratra
        field.setEditable(false);
        // Mametraka alignement amin'ny havanana
        field.setAlignment(Pos.CENTER_RIGHT);
        // Manampy classe CSS
        field.getStyleClass().add("display");
        // Mamerina ny TextField
        return field;
    }

    // Mamorona ny container ho an'ny écran
    private VBox createDisplayContainer() {
        // Mamorona VBox vaovao
        VBox container = new VBox();
        // Mametraka elanelana
        container.setSpacing(2);
        // Manampy classe CSS
        container.getStyleClass().add("display-container");
        // Mametraka padding
        container.setPadding(new Insets(10));
        // Manampy history label ao anaty container
        container.getChildren().add(historyLabel);
        // Manampy display ao anaty container
        container.getChildren().add(display);
        // Mamerina ny container
        return container;
    }

    // Mamorona ny grille bouton scientifique
    private GridPane createScientificGrid() {
        // Mamorona GridPane vaovao
        GridPane grid = new GridPane();
        // Mametraka elanelana eo anelanelan'ny tsanganana
        grid.setHgap(6);
        // Mametraka elanelana eo anelanelan'ny andalana
        grid.setVgap(6);
        // Manampy classe CSS
        grid.getStyleClass().add("scientific-grid");

        // Tableau ny bouton scientifique amin'ny andalana voalohany
        String[] row1 = {
                // sin, cos, tan, log, ln
                ButtonLabels.SIN, ButtonLabels.COS, ButtonLabels.TAN,
                ButtonLabels.LOG, ButtonLabels.LN
        };

        // Tableau ny bouton scientifique amin'ny andalana faharoa
        String[] row2 = {
                // √, x², xⁿ, π, e
                ButtonLabels.SQRT, ButtonLabels.SQUARE, ButtonLabels.POWER,
                ButtonLabels.PI, ButtonLabels.E
        };

        // Mametraka constraints ho an'ny colonne 5
        for (int i = 0; i < 5; i++) {
            // Mamorona constraint colonne vaovao
            ColumnConstraints col = new ColumnConstraints();
            // Mametraka pourcentage mitovy ho an'ny colonne tsirairay
            col.setPercentWidth(20);
            // Manampy ny constraint ao amin'ny grille
            grid.getColumnConstraints().add(col);
        }

        // Mamorona bouton ho an'ny andalana voalohany
        for (int i = 0; i < row1.length; i++) {
            // Mamorona bouton scientifique amin'ny label
            Button btn = createScientificButton(row1[i]);
            // Mametraka ny bouton ao amin'ny grille (colonne i, andalana 0)
            grid.add(btn, i, 0);
            // Mitahiry ny bouton ao amin'ny map
            buttons.put(row1[i], btn);
        }

        // Mamorona bouton ho an'ny andalana faharoa
        for (int i = 0; i < row2.length; i++) {
            // Mamorona bouton scientifique amin'ny label
            Button btn = createScientificButton(row2[i]);
            // Mametraka ny bouton ao amin'ny grille (colonne i, andalana 1)
            grid.add(btn, i, 1);
            // Mitahiry ny bouton ao amin'ny map
            buttons.put(row2[i], btn);
        }

        // Mamerina ny grille
        return grid;
    }

    // Mamorona ny grille bouton fototra
    private GridPane createMainGrid() {
        // Mamorona GridPane vaovao
        GridPane grid = new GridPane();
        // Mametraka elanelana eo anelanelan'ny tsanganana
        grid.setHgap(8);
        // Mametraka elanelana eo anelanelan'ny andalana
        grid.setVgap(8);
        // Manampy classe CSS
        grid.getStyleClass().add("main-grid");

        // Mametraka constraints ho an'ny colonne 4
        for (int i = 0; i < 4; i++) {
            // Mamorona constraint colonne vaovao
            ColumnConstraints col = new ColumnConstraints();
            // Mametraka pourcentage mitovy ho an'ny colonne tsirairay
            col.setPercentWidth(25);
            // Manampy ny constraint ao amin'ny grille
            grid.getColumnConstraints().add(col);
        }

        // Fandaharam-bouton amin'ny grille (andalana 0 hatramin'ny 4)
        String[][] layout = {
                // Andalana 0 : C, ⌫, %, ÷
                {ButtonLabels.CLEAR, ButtonLabels.BACKSPACE, ButtonLabels.PERCENT, ButtonLabels.DIVIDE},
                // Andalana 1 : 7, 8, 9, ×
                {ButtonLabels.SEVEN, ButtonLabels.EIGHT, ButtonLabels.NINE, ButtonLabels.MULTIPLY},
                // Andalana 2 : 4, 5, 6, −
                {ButtonLabels.FOUR, ButtonLabels.FIVE, ButtonLabels.SIX, ButtonLabels.SUBTRACT},
                // Andalana 3 : 1, 2, 3, +
                {ButtonLabels.ONE, ButtonLabels.TWO, ButtonLabels.THREE, ButtonLabels.ADD},
                // Andalana 4 : +/−, 0, ., =
                {ButtonLabels.NEGATE, ButtonLabels.ZERO, ButtonLabels.DOT, ButtonLabels.EQUALS}
        };

        // Mandeha amin'ny andalana tsirairay
        for (int row = 0; row < layout.length; row++) {
            // Mandeha amin'ny colonne tsirairay
            for (int col = 0; col < layout[row].length; col++) {
                // Maka ny label ny bouton
                String label = layout[row][col];
                // Mamorona bouton araka ny karazany
                Button btn = createStyledButton(label);
                // Mametraka ny bouton ao amin'ny grille
                grid.add(btn, col, row);
                // Mitahiry ny bouton ao amin'ny map
                buttons.put(label, btn);
            }
        }

        // Mamerina ny grille
        return grid;
    }

    // Mamorona bouton amin'ny style araka ny karazany
    private Button createStyledButton(String label) {
        // Mamorona bouton vaovao amin'ny label
        Button btn = new Button(label);
        // Mametraka habeny maximum ho an'ny largeur
        btn.setMaxWidth(Double.MAX_VALUE);
        // Mametraka habeny maximum ho an'ny hauteur
        btn.setMaxHeight(Double.MAX_VALUE);
        // Mametraka hauteur minimum
        btn.setMinHeight(60);

        // Raha bouton isa (0-9) na teboka
        if (isDigit(label) || label.equals(ButtonLabels.DOT) || label.equals(ButtonLabels.NEGATE)) {
            // Manampy classe CSS ho an'ny bouton isa
            btn.getStyleClass().add("number-button");
        }
        // Raha bouton opération (+, -, ×, ÷)
        else if (isBasicOperator(label)) {
            // Manampy classe CSS ho an'ny bouton opération
            btn.getStyleClass().add("operator-button");
        }
        // Raha bouton égal (=)
        else if (label.equals(ButtonLabels.EQUALS)) {
            // Manampy classe CSS ho an'ny bouton égal
            btn.getStyleClass().add("equals-button");
        }
        // Raha bouton contrôle (C, ⌫, %)
        else {
            // Manampy classe CSS ho an'ny bouton contrôle
            btn.getStyleClass().add("control-button");
        }

        // Mamerina ny bouton
        return btn;
    }

    // Mamorona bouton scientifique
    private Button createScientificButton(String label) {
        // Mamorona bouton vaovao amin'ny label
        Button btn = new Button(label);
        // Mametraka habeny maximum ho an'ny largeur
        btn.setMaxWidth(Double.MAX_VALUE);
        // Mametraka habeny maximum ho an'ny hauteur
        btn.setMaxHeight(Double.MAX_VALUE);
        // Mametraka hauteur minimum
        btn.setMinHeight(42);
        // Manampy classe CSS ho an'ny bouton scientifique
        btn.getStyleClass().add("scientific-button");
        // Mamerina ny bouton
        return btn;
    }

    // Manamarina raha isa ny label
    private boolean isDigit(String label) {
        // Mandeha amin'ny isa rehetra
        for (String digit : ButtonLabels.DIGITS) {
            // Raha mitovy amin'ny isa iray
            if (digit.equals(label)) {
                // Isa io
                return true;
            }
        }
        // Tsy isa
        return false;
    }

    // Manamarina raha opération fototra ny label
    private boolean isBasicOperator(String label) {
        // Mandeha amin'ny opération fototra rehetra
        for (String op : ButtonLabels.BASIC_OPERATIONS) {
            // Raha mitovy amin'ny opération iray
            if (op.equals(label)) {
                // Opération io
                return true;
            }
        }
        // Tsy opération
        return false;
    }

    // === GETTER METHODS (Méthode faka) ===

    // Maka ny racine
    public VBox getRoot() {
        // Mamerina ny racine
        return root;
    }

    // Maka ny display
    public TextField getDisplay() {
        // Mamerina ny display
        return display;
    }

    // Maka ny history label
    public Label getHistoryLabel() {
        // Mamerina ny label tantara
        return historyLabel;
    }

    // Maka ny map bouton rehetra
    public Map<String, Button> getButtons() {
        // Mamerina ny map bouton
        return buttons;
    }

    // Maka bouton iray araka ny label
    public Button getButton(String label) {
        // Mitady ao amin'ny map ary mamerina
        return buttons.get(label);
    }

    // Manova ny soratra ao amin'ny display
    public void setDisplayText(String text) {
        // Mametraka ny soratra vaovao
        display.setText(text);
    }

    // Maka ny soratra ao amin'ny display
    public String getDisplayText() {
        // Mamerina ny soratra ankehitriny
        return display.getText();
    }

    // Manova ny soratra ao amin'ny history label
    public void setHistoryText(String text) {
        // Mametraka ny soratra vaovao
        historyLabel.setText(text);
    }
}
