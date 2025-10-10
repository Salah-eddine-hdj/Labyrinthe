
package view;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Labyrinthe;

public class Menu extends Application {

    @Override
    public void start(Stage primaryStage) {

        //#region -------------------- MENU PRINCIPAL --------------------

        // Création des boutons
        Button modeLibreBtn = new Button("Mode libre");
        Button modeHistoireBtn = new Button("Mode histoire");
        Button optionsBtn = new Button("Vue.Options");
        Button quitterBtn = new Button("Quitter");

        // Style des boutons
        modeLibreBtn.setPrefWidth(200); // 200px de largeur
        modeHistoireBtn.setPrefWidth(200);
        optionsBtn.setPrefWidth(200);
        quitterBtn.setPrefWidth(200);

        modeLibreBtn.setPrefHeight(50); // 50px de hauteur
        modeHistoireBtn.setPrefHeight(50);
        optionsBtn.setPrefHeight(50);
        quitterBtn.setPrefHeight(50);

        // Organisation verticale des boutons
        VBox vbox = new VBox(20); // 20px entre chaque boutons
        vbox.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(modeLibreBtn, modeHistoireBtn, optionsBtn, quitterBtn);

        // Création de la scène
        Scene scene = new Scene(vbox, 1920, 1000); // 1920 par 1080p

        // Action du bouton Vue.ModeLibre
        modeLibreBtn.setOnAction(e ->
            primaryStage.setScene(ModeLibre.getScene(primaryStage, scene))// Redirige vers le mode libre
        );
        // Action du bouton Vue.ModeHistoire
        modeHistoireBtn.setOnAction(e ->
            primaryStage.setScene(ModeHistoire.getScene(primaryStage, scene))// Redirige vers le mode histoire
        );
        // Action du bouton Vue.Options
        optionsBtn.setOnAction(e ->
                primaryStage.setScene(Options.getScene(primaryStage, scene))// Redirige vers les options
        );
        // Action du bouton quitter
        quitterBtn.setOnAction(e -> {
            primaryStage.close();
        });
        //#endregion

        // Paramétrage de la fenêtre
        primaryStage.setTitle("Vue.Menu Principal");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
