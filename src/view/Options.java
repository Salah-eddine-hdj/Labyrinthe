package view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Options {

    public static Scene getScene(Stage primaryStage, Scene scene) {

        VBox vBox = new VBox(20);
        vBox.setAlignment(javafx.geometry.Pos.CENTER);

        Button retourBtn = new Button("Retour au menu");

        // Bouton de retour au menu
        retourBtn.setOnAction(e ->
                primaryStage.setScene(scene)
        );

        vBox.getChildren().addAll(new Button("Options du jeu"), retourBtn);

        return new Scene(vBox, 1920, 1000);
    }
}
