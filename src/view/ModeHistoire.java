package view;

import controller.GameController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.Labyrinthe;
import view.Niveau1;

public class ModeHistoire {

    public static Scene getScene(Stage primaryStage, Scene scene) {

        VBox vbox = new VBox(20);
        vbox.setAlignment(javafx.geometry.Pos.CENTER);

        Button retourBtn = new Button("Retour au menu");
        Button niveau1 = new Button("Niveau 1");

        // Bouton d'acces au niveau 1
        niveau1.setOnAction(e -> {

            // Le labyrinthe du niveau 1 :
            char[][] grille = {
                    {'#','#','#','#','#'},
                    {'#','J','#','.','#'},
                    {'#','.','#','.','#'},
                    {'#','.','.','.','#'},
                    {'#','#','#','#','#'}
            };

            Labyrinthe labyrinthe = new Labyrinthe(grille);
            GameController controller = new GameController(labyrinthe);
            controller.demarerPartie();
            primaryStage.setScene(Niveau1.getScene(primaryStage, scene, labyrinthe, controller));
        });

        // Bouton de retour au menu
        retourBtn.setOnAction(e ->
                primaryStage.setScene(scene)
        );

        vbox.getChildren().addAll(niveau1, retourBtn);

        return new Scene(vbox, 1920, 1000);
    }
}
