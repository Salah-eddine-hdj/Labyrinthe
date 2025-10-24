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
    private final static double WALL_DENSITY = 0.2;
    private final static int LARGEUR = 5;
    private final static int HAUTEUR = 5;

    public static Scene getScene(Stage primaryStage, Scene scene) {

        VBox vbox = new VBox(20);
        HBox hBox = new HBox(10);
        Label name = new Label("Nom du joueur :");
        TextField nameField = new TextField();

        vbox.setAlignment(javafx.geometry.Pos.CENTER);

        Button retourBtn = new Button("Retour au menu");
        Button niveau1 = new Button("Niveau 1");
        Button creerBtn = new Button("Créer");
        Button chargerBtn = new Button("Charger");

        // Bouton d'acces au niveau 1
        niveau1.setOnAction(e -> {
            // DEPRECIÉ
            // Le labyrinthe du niveau 1 :
            // char[][] grille = {
            // {'#','#','#','#','#'},
            // {'#','J','#','.','#'},
            // {'#','.','#','.','#'},
            // {'#','.','.','.','#'},
            // {'#','#','#','#','#'}
            // };

            // Labyrinthe labyrinthe = new Labyrinthe(grille);

            int[] entry = { 0, 0 };
            int[] exit = { 3, 3 };
            int[][] walls = {
                    { 0, 2 }, { 1, 2 }, { 2, 2 }, { 4, 0 }, { 4, 1 }, { 4, 2 }, { 4, 3 }, { 4, 4 },
                    { 0, 3 }, { 0, 4 }, { 1, 4 }, { 2, 4 }, { 3, 4 }
            };
            Labyrinthe labyrinthe = new Labyrinthe(HAUTEUR, LARGEUR, WALL_DENSITY, entry, exit);
            GameController controller = new GameController(labyrinthe);
            controller.demarerPartie();
            primaryStage.setScene(Niveau1.getScene(primaryStage, scene, labyrinthe, controller));
        });

        // Bouton de retour au menu
        retourBtn.setOnAction(e -> primaryStage.setScene(scene));
      //  hBox.getChildren().addAll(hauteurLabel, hauteurField, largeurLabel, largeurField, pourcentMurLabel,
        //        pourcentMurField);
       // creerBtn.setOnAction(//e -> nv hbox de la meme maniere que la creation du lab dans le mode libre );
        //chargerBtn.setOnAction(//e -> );

    
        vbox.getChildren().addAll(niveau1, creerBtn, chargerBtn, retourBtn);

        return new Scene(vbox, 1920, 1000);
    }
}
