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
import model.labyrinthe.Labyrinthe;
import javafx.scene.control.CheckBox;

public class ModeLibre {

    public static Scene getScene(Stage primaryStage, Scene menuScene) {

        Label hauteurLabel = new Label("Hauteur :");
        TextField hauteurField = new TextField();
        Label largeurLabel = new Label("Largeurs :");
        TextField largeurField = new TextField();
        Label pourcentMurLabel = new Label("Pourcentage de murs (ex: 100%) :");
        TextField pourcentMurField = new TextField();

        HBox hBox = new HBox(10);
        VBox vBox = new VBox(20, hBox);
        hBox.setAlignment(Pos.CENTER);
        vBox.setAlignment(Pos.CENTER);
        CheckBox checkboxVue = new CheckBox("Vue limitée");
        boolean[] vueLimitee = { false };

        checkboxVue.selectedProperty().addListener((obs, oldValue, newValue) -> {
            vueLimitee[0] = newValue; // Vue du joueur à true ou false
        });

        Button validerButton = new Button("Créer le labyrinthe");
        Button retourBtn = new Button("Retour au menu");

        validerButton.setOnAction(e -> {
            try {
                int largeur = Integer.parseInt(largeurField.getText());
                int hauteur = Integer.parseInt(hauteurField.getText());
                double pourcentMur = Double.parseDouble(pourcentMurField.getText().replace("%", "").replace(",", "."));

                if (pourcentMur <= 0 || pourcentMur >= 100) {
                    throw new NumberFormatException("Le pourcentage doit être entre 0 et 100%.");
                }

                Labyrinthe labyrinthe = new Labyrinthe(largeur, hauteur, pourcentMur / 100.0);
                // init le controller avec le labyrinthe
                GameController controller = new GameController(labyrinthe, 0);

                controller.demarerPartie();

                primaryStage.setScene(NiveauLibre.getScene(primaryStage, menuScene, labyrinthe, controller, vueLimitee[0]));

            } catch (NumberFormatException ex) {
                Label erreurLabel = new Label("Veuillez entrer des nombres valides !");
                erreurLabel.setTextFill(Color.RED);

                if (!vBox.getChildren().contains(erreurLabel)) {
                    vBox.getChildren().add(erreurLabel);
                }
            }
        });

        retourBtn.setOnAction(e -> primaryStage.setScene(menuScene));

        hBox.getChildren().addAll(hauteurLabel, hauteurField, largeurLabel, largeurField, pourcentMurLabel,
                pourcentMurField);
        vBox.getChildren().addAll(checkboxVue, validerButton, retourBtn);

        return new Scene(vBox, 1920, 1000);
    }
}