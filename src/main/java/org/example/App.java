package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.controller.CalculatorController;
import org.example.model.CalculatorModel;
import org.example.view.CalculatorView;

import static javafx.application.Application.launch;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class App extends Application {
    // Méthode start : manomboka ny interface graphique
    @Override
    public void start(Stage primaryStage) {

        // Mamorona ny modèle (logique calcul)
        CalculatorModel model = new CalculatorModel();

        // Mamorona ny vue (interface graphique)
        CalculatorView view = new CalculatorView();

        // Mamorona ny contrôleur (mampifandray modèle sy vue)
        CalculatorController controller = new CalculatorController(model, view);

        // Mamorona scene vaovao amin'ny vue, largeur 380 sy hauteur 650
        Scene scene = new Scene(view.getRoot(), 380, 650);

        // Manampy ny fichier CSS ho an'ny style
        scene.getStylesheets().add(
                // Mitady ny fichier CSS ao anaty resources
                getClass().getResource("/com/exemple/styles/calculator.css").toExternalForm()
        );

        // Mametraka ny titre ny fenêtre
        primaryStage.setTitle("Calculatrice Scientifique");

        // Mametraka ny scene ao anaty fenêtre
        primaryStage.setScene(scene);

        // Tsy mamela manova habe ny fenêtre
        primaryStage.setResizable(false);

        // Mampiseho ny fenêtre
        primaryStage.show();
    }

    // Méthode main : fidirana voalohany ny programme
    public static void main(String[] args) {
        // Mandeha ny application JavaFX
        launch(args);
    }

}