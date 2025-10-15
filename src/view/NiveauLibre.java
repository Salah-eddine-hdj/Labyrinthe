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
import model.LabyrintheObservateur;

public class NiveauLibre implements LabyrintheObservateur {

    private Labyrinthe lab;
    private GridPane grid;
    private Scene scene;
    private Stage stage;

    public NiveauLibre(Stage primaryStage, Scene previousScene, int largeur, int hauteur, double pourcentMur) {

        VBox vBox = new VBox(20);

        // --- Initialisation de la grille AVANT tout ---
        grid = new GridPane();

        // --- Création du modèle ---
        lab = new Labyrinthe(largeur, hauteur, pourcentMur);

        // S'abonner AVANT la génération
        lab.ajouterObservateur(this);

        // Maintenant que tout est prêt, on génère
        lab.generate();

        // --- Premier affichage (au cas où generate ne notifie pas) ---
        update(lab);

        // --- Bouton de retour ---
        Button retourBtn = new Button("Retour");
        retourBtn.setOnAction(e -> {
            lab.supprimerObservateur(this);
            primaryStage.setScene(previousScene);
        });

        vBox.getChildren().addAll(grid, retourBtn);

        scene = new Scene(vBox, 1920, 1000);
    }

    public Scene getScene() {
        return scene;
    }

    @Override
    public void update(Labyrinthe lab) {
        grid.getChildren().clear();

        int hauteur = lab.getHauteur();
        int largeur = lab.getLargeur();

        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                Rectangle rect = new Rectangle(40, 40);
                Cells c = lab.getCell(i, j);

                switch (c.getType()) {
                    case JOUEUR -> rect.setFill(Color.BLUE);
                    case SORTIE -> rect.setFill(Color.GREEN);
                    case CHEMIN -> rect.setFill(Color.BEIGE);
                    case MUR -> rect.setFill(Color.DARKGRAY);
                    case VIDE -> rect.setFill(Color.LIGHTGRAY);
                    default -> rect.setFill(Color.LIGHTGRAY);
                }

                grid.add(rect, j, i);
            }
        }
    }
}
