package view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ModeHistoire {

    public static Scene getScene(Stage primaryStage, Scene scene) {

        VBox vbox = new VBox(20);
        vbox.setAlignment(javafx.geometry.Pos.CENTER);

        Button retourBtn = new Button("Retour au menu");
        Button niveau1 = new Button("Niveau 1");

        // Bouton de retour au menu
        retourBtn.setOnAction(e ->
                primaryStage.setScene(scene)
        );

        vbox.getChildren().addAll(niveau1, retourBtn);

        return new Scene(vbox, 1920, 1000);
    }
}
