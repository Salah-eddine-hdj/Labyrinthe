package view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import model.Cells;
import model.Labyrinthe;

public class NiveauLibre {

    public static Scene getScene(Stage primaryStage, Scene scene, int largeur, int hauteur, double pourcentMur) {

        VBox vBox = new VBox(20);

        Labyrinthe lab = new Labyrinthe(largeur, hauteur, pourcentMur);
        lab.generate();

        GridPane grid = new GridPane();
        System.out.println(lab);
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                Rectangle rect = new Rectangle(40, 40); // Chaque case du labyrinthe fait du 40px sur 40px

                Cells c = lab.getCell(i, j);
                switch (c.getType()) { // Pour chaque case on affiche se qu'elle est (Joueur, Sortie, Mur)
                    case JOUEUR:
                        rect.setFill(Color.BLUE);
                        break;
                    case SORTIE:
                        rect.setFill(Color.GREEN);
                        break;
                    case CHEMIN:
                        rect.setFill(Color.BEIGE);
                        break;
                    case MUR:
                        rect.setFill(Color.DARKGRAY);
                        break;
                    case VIDE:
                        rect.setFill(Color.LIGHTGRAY);
                        break;
                    default:
                        rect.setFill(Color.LIGHTGRAY);
                        break;
                }
                grid.add(rect, j, i); // On ajoute la case à la matrice
            }
        }

        Button retourBtn = new Button("Retour");

        // Bouton de retour au creation de niveau libre
        retourBtn.setOnAction(e -> primaryStage.setScene(scene));

        vBox.getChildren().addAll(grid, retourBtn);

        return new Scene(vBox, 1920, 1000);
    }
}
