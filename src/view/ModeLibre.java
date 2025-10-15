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

public class ModeLibre {

    public static Scene getScene(Stage primaryStage, Scene menuScene) {

        Label hauteurLabel = new Label("Hauteur :");
        TextField hauteurField = new TextField();
        Label largeurLabel = new Label("Largeur :");
        TextField largeurField = new TextField();

        HBox hBox = new HBox(10);
        VBox vBox = new VBox(20, hBox);
        hBox.setAlignment(Pos.CENTER);
        vBox.setAlignment(Pos.CENTER);

        Button validerButton = new Button("Créer le labyrinthe");
        Button retourBtn = new Button("Retour au menu");

        validerButton.setOnAction(e -> {
            try {
                int largeur = Integer.parseInt(largeurField.getText());
                int hauteur = Integer.parseInt(hauteurField.getText());
                double pourcentMur = 0.3;
                
                // 1. Créer le Modèle
                Labyrinthe labyrinthe = new Labyrinthe(largeur, hauteur, pourcentMur);
                
                // 2. Créer le Contrôleur
                GameController controller = new GameController(labyrinthe);
                
                // 3. Démarrer la génération
                controller.demarerPartie();

                // 4. Passage à la scène de jeu (menuScene est accessible ici)
                primaryStage.setScene(NiveauLibre.getScene(primaryStage, menuScene, labyrinthe, controller)); // <-- UTILISE menuScene

            }
            catch (NumberFormatException ex) {
                Label erreurLabel = new Label("Veuillez entrer des nombres valides !");
                erreurLabel.setTextFill(Color.RED);

                if (!vBox.getChildren().contains(erreurLabel)) {
                    vBox.getChildren().add(erreurLabel);
                }
            }
        });

        retourBtn.setOnAction(e ->
                primaryStage.setScene(menuScene));

        hBox.getChildren().addAll(hauteurLabel, hauteurField, largeurLabel, largeurField);
        vBox.getChildren().addAll(validerButton, retourBtn);

        return new Scene(vBox, 1920, 1000);
    }
}