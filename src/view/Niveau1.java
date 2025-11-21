package view;

import controller.GameController;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Menu;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import model.Cells;
import model.labyrinthe.Labyrinthe;
import view.LabyrintheObservateur;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Niveau1 implements LabyrintheObservateur {

    private final Labyrinthe labyrinthe;
    private final GameController controller;
    private GridPane grid;
    private Stage stage;
    private Scene menuScene;    

    Image joueurImg = new Image(getClass().getResourceAsStream("/ressources/R2D2.png"));
    Image sortieImg = new Image(getClass().getResourceAsStream("/ressources/yoda.png"));
    Image videImg = new Image(getClass().getResourceAsStream("/ressources/fond.png"));
    Image murImg = new Image(getClass().getResourceAsStream("/ressources/TIE_Fighter.png"));

    // Méthode Statique (appelée par ModeLibre)
    public static Scene getScene(Stage primaryStage, Scene previousScene, Labyrinthe lab, GameController ctrl) {
        Niveau1 niveau1 = new Niveau1(primaryStage, previousScene, lab, ctrl);
        return niveau1.createScene();
    }

    // Constructeur (reçoit le Modèle et le Contrôleur)
    public Niveau1(Stage primaryStage, Scene previousScene, Labyrinthe lab, GameController ctrl) {
        this.stage = primaryStage;
        this.menuScene = previousScene;
        this.labyrinthe = lab;
        this.controller = ctrl;
        this.labyrinthe.ajouterObservateur(this);
    }

    // Méthode pour créer et configurer la scène
    public Scene createScene() {
        VBox vBox = new VBox(20);
        this.grid = new GridPane();

        update(labyrinthe);

        Button retourBtn = new Button("Retour");
        retourBtn.setOnAction(e -> {
            labyrinthe.supprimerObservateur(this);
            stage.setScene(menuScene);
        });

        vBox.getChildren().addAll(grid, retourBtn);

        Scene scene = new Scene(vBox, 1920, 1000);

        scene.setOnKeyPressed(controller::handleKeyPress);

        return scene;
    }

    @Override
    public void update(Labyrinthe lab) {
        grid.getChildren().clear();

        int hauteur = lab.getHauteur();
        int largeur = lab.getLargeur();

        int cellSize = Math.min(800 / hauteur, 800 / largeur);

        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                ImageView img;
                Cells c = lab.getCell(i, j);

                switch (c.getType()) {
                    case JOUEUR -> img = new ImageView(joueurImg);
                    case SORTIE -> img = new ImageView(sortieImg);
                    case MUR -> img = new ImageView(murImg);
                    case VIDE, CHEMIN -> img = new ImageView(videImg);
                    default -> img = new ImageView(videImg);
                }

                img.setFitWidth(cellSize);
                img.setFitHeight(cellSize);
                grid.add(img, j, i);
            }
        }
    }
}
