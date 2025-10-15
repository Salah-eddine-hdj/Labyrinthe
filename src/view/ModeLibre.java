package view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import view.NiveauLibre;

public class ModeLibre{

    public static Scene getScene(Stage primaryStage, Scene scene) {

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

        // Bouton de validation de création du labyrinthe
        validerButton.setOnAction(e -> {
            try {
                int largeur = Integer.parseInt(largeurField.getText());
                int hauteur = Integer.parseInt(hauteurField.getText());
                double pourcentMur = 0.5;// rajouter le pourcentage de mur

                NiveauLibre niveauLibre = new NiveauLibre(primaryStage, scene, largeur, hauteur, pourcentMur);
                primaryStage.setScene(niveauLibre.getScene());// Redirige vers le niveau libre
            }
            catch (NumberFormatException ex) { // En cas de saisie incorrecte :

                Label erreurLabel = new Label("Veuillez entrer des nombres valides !");
                erreurLabel.setTextFill(Color.RED);

                if (!vBox.getChildren().contains(erreurLabel)) { // Ajoute l'erreur à la VBox
                    vBox.getChildren().add(erreurLabel);
                }
            }
        });

        // Bouton de retour au menu
        retourBtn.setOnAction(e ->
                primaryStage.setScene(scene)
        );

        hBox.getChildren().addAll(hauteurLabel, hauteurField, largeurLabel, largeurField);
        vBox.getChildren().addAll(validerButton, retourBtn);

        return new Scene(vBox, 1920, 1000);
    }
}
