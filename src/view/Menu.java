package view;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.labyrinthe.Labyrinthe;
import controller.MenuController;
import javafx.scene.text.Font;  

public class Menu extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Création des boutons
        Button modeLibreBtn = new Button("Mode libre");
        modeLibreBtn.getStyleClass().add("premier-bouton");
        Button modeHistoireBtn = new Button("Mode histoire");
        Button optionsBtn = new Button("Options");
        Button quitterBtn = new Button("Quitter");

        //Creation du controller
        MenuController controller = new MenuController(primaryStage);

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
        VBox vbox = new VBox(10); // 20px entre chaque boutons
        vbox.setAlignment(Pos.CENTER);
        vbox.getChildren().addAll(modeLibreBtn, modeHistoireBtn, optionsBtn, quitterBtn);
        vbox.getStyleClass().add("root");

        // Création de la scène
        Scene scene = new Scene(vbox, 1920, 1000); // 1920 par 1080p
        scene.getStylesheets().add(getClass().getResource("/ressources/starwars.css").toExternalForm());

        // Action du bouton ModeLibre
        modeLibreBtn.setOnAction(e ->{
            controller.gererModeLibre();// Redirige vers le mode libre
        });
        // Action du bouton ModeHistoire
        modeHistoireBtn.setOnAction(e ->{
            controller.gererModeHistoire();// Redirige vers le mode histoire
        });
        // Action du bouton Options
        optionsBtn.setOnAction(e ->{
                controller.gererOptions(); // Redirige vers les options
        });
        // Action du bouton quitter
        quitterBtn.setOnAction(e -> {
            controller.gererQuitter(); 
        });
        quitterBtn.getStyleClass().add("quitter-button");
        //#endregion

        // Paramétrage de la fenêtre
        primaryStage.setTitle("Menu Principal");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
